# Device debug: why the icon is hidden on One UI

> Current device state and open decisions:
> [`../DEVICE_HANDOFF.md`](../DEVICE_HANDOFF.md).

Device: `SM-S918B`, Android 16 (API 36), Samsung One UI.
Connected over wireless ADB as `192.168.101.7:36595`.

This note records the actual One UI code paths, not guesses. The two symptoms
have different causes, and both are Samsung allowlists.

---

## 1. The alarm **is** registered with the OS

While the user's alarm was set, the device showed:

```text
Next alarm clock information:
  user:0 pendingSend:false time:1794004680000 = 2026-11-06 22:38:00.000

RTC_WAKEUP #18: Alarm{... com.example.utcclock}
  tag=*walarm*:com.example.utcclock.ACTION_ALARM
  type=RTC_WAKEUP origWhen=2026-11-06 22:38:00.000
  exactAllowReason=policy_permission
  Alarm clock:
    triggerTime=2026-11-06 22:38:00.000
    showIntent=PendingIntent{... com.example.utcclock startActivity}
  operation=PendingIntent{... com.example.utcclock broadcastIntent}
```

Permissions were granted:

```text
android.permission.USE_EXACT_ALARM: granted=true
android.permission.USE_FULL_SCREEN_INTENT: granted=true
android.permission.POST_NOTIFICATIONS: granted=true
android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK: granted=true
```

So `AlarmManager.setAlarmClock()` **succeeded**. The alarm is in the system's
next-alarm state and will wake the app. This is not a scheduling or permission
bug.

## 2. One UI hides the status-bar icon for non-Samsung alarms

SystemUI had:

```text
30:(alarm_clock) holder=StatusBarIconHolder(type=ICON tag=0 visible=false)
```

`PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1.run()` (decompiled from
`/system_ext/priv-app/SystemUI/SystemUI.apk`) does:

```java
List clocks = ((AlarmManager) alarmManager.get()).getNextAlarmClocks(-2);
boolean show = clocks.stream().anyMatch(info -> {
    PendingIntent showIntent = info.getShowIntent();
    if (showIntent == null) return false;
    String pkg = showIntent.getCreatorPackage();
    if ("com.sec.android.app.clockpackage".equals(pkg)) {
        Intent i = showIntent.getIntent();
        return i == null || !i.getBooleanExtra("dontShowAlarmIcon", false);
    }
    return "com.google.android.deskclock".equals(pkg);
});
setIconVisibility(SLOT_NAME_ALARM_CLOCK, isDoneCurrentUserSetup && show);
```

Our `showIntent` creator package is `com.example.utcclock`, so the predicate is
false and One UI sets `alarm_clock` to `visible=false`.

**This cannot be fixed from our app.** The allowlist is hardcoded in Samsung
SystemUI:

- `com.sec.android.app.clockpackage` (Samsung Clock)
- `com.google.android.deskclock` (Google Clock)

On an AOSP emulator, the same `setAlarmClock()` call made the icon visible
(`alarm_clock visible=true`), which confirms the API usage is correct.

## 3. One UI Home hardcodes the live-icon packages

The launcher on this device is HoneySpace
(`/system/priv-app/TouchWizHome_2017/TouchWizHome_2017.apk`). Its
`LiveIconManager.Type` contains:

```java
public static final String PACKAGE_CALENDAR = "com.samsung.android.calendar";
public static final String PACKAGE_CLOCK = "com.sec.android.app.clockpackage";
```

`LiveIconSupplier.isAttachable(ComponentKey)` is:

```java
return component.getPackageName().equals(PACKAGE_CLOCK)
        || component.getPackageName().equals(PACKAGE_CALENDAR);
```

Only those two packages get a `LiveIconSupplier`. For the Samsung Clock
package, the launcher gets the icon through
`LauncherApps.resolveActivity(...).semGetBadgedIconForIconTray(...)`, not by
calling `com.example.utcclock.LiveIconLoader`. Our package is `NONE`, so the
launcher never asks for a live icon and keeps the static `12:00` mipmap.

The `LiveIconSupport` manifest flag and our `LiveIconLoader` are therefore
**ignored by One UI Home** for a third-party package.

## 4. Options

### A. Keep our own alarm; use a widget for live time

- The alarm works; only the status-bar icon is suppressed.
- The home-screen `TextClock` widget is the portable live clock. The app now
  has an **Add live clock widget** button (`AppWidgetManager.requestPinAppWidget`).
- No persistent service is needed for the alarm.
- This is the recommended option if the app should own its alarms.

### B. Delegate the alarm to Samsung Clock

Samsung Clock exports `AlarmCTSHandleActivity` with
`android.permission="com.android.alarm.permission.SET_ALARM"`. Its
`handleSetAlarm()` accepts:

```text
android.intent.action.SET_ALARM
android.intent.extra.alarm.HOUR
android.intent.extra.alarm.MINUTES
android.intent.extra.alarm.SKIP_UI
android.intent.extra.alarm.MESSAGE
android.intent.extra.alarm.VIBRATE
android.intent.extra.alarm.DAYS
```

When `SKIP_UI=true`, it inserts the alarm into Samsung's provider and calls
`AlarmManagerUtil.enableNextAlert()`, so the `showIntent` creator package is
Samsung Clock and the One UI icon **does** show.

Trade-offs:

- Samsung Clock owns the alarm and its alarm UI/sound.
- Our app becomes a front-end; our `AlarmService` is not used for that alarm.
- `HOUR`/`MINUTES` are local-time extras; to keep a UTC preference, compute
  the target UTC instant, convert it to the local hour/minute for the target
  date, and send those.
- Samsung Clock must be installed (it is on this device).

### C. AOSP/custom ROM/custom launcher

On AOSP SystemUI the icon is shown for any app using `setAlarmClock()`, and a
custom launcher can implement a generic live-icon contract. Neither is
practical on a stock Samsung device.

## 5. Reproduce the checks

```bash
S=192.168.101.7:36595

adb -s $S shell dumpsys alarm | grep -A8 -B2 'com.example.utcclock'
adb -s $S shell dumpsys alarm | grep -A2 'Next alarm clock information'
adb -s $S shell cmd statusbar get-status-icons
adb -s $S shell dumpsys activity service com.android.systemui/.SystemUIService \
  | grep -A3 -B3 'alarm_clock'

# Pull the two system APKs used for the decompilation:
adb -s $S shell pm path com.sec.android.app.launcher
adb -s $S shell pm path com.android.systemui
# adb pull <path> /tmp/...
```

Decompiled evidence retained in this directory:

- `PhoneStatusBarPolicyExt.java` — SystemUI alarm-icon allowlist.
- `LiveIconSupplier.java` — One UI Home live-icon gate and per-minute update.
- `LiveIconManager.java` — `PACKAGE_CLOCK` / `PACKAGE_CALENDAR` constants.
- `AlarmCTSHandleActivity37.java` — Samsung Clock's `SET_ALARM` / `SKIP_UI`
  handler (from the SDK 37 APK, for the delegation option).

Evidence IDs:

- SystemUI `updateAlarmIconRunnable.run`:
  `ev_9335c954ed99f6cd8c07934e9cdb57ea733b69a2f352a2fc3a9ba6d6c5ce74db`
- SystemUI `PhoneStatusBarPolicy.updateAlarm`:
  `ev_256ba6991253d7e002890c0ec60ebb19204e8fe50c116a38f28cb06e7a795233`
- Launcher `LiveIconSupplier` class:
  `ev_8572cd6d138cc0a3e07ec41de6e4b1f2c0e573629d6f2d4d2b3233474990b021`
- Launcher `LiveIconManager` class:
  `ev_b92f5098049d45ccbf91bb88c0312542ace9a1e1a0777d7c02eed6442f150cf3`
- Launcher `LiveIcon` class search:
  `ev_72cfee48fe32de369f56fe2af9d5008ad40e0ff2fbe210569e82b0f69cd502f7`

The decompiled files are JADX output from the device's system APKs, not
original source. APK artifacts themselves are not retained in the project.

---

## 6. Same-package experiment (2026-11-06)

The user removed the original Samsung Clock package completely
(`pm list packages -u` empty, `pm path` empty, `/system/priv-app` has no Clock
APK). A separate `samsungclock` product flavor was built with:

```groovy
applicationId "com.sec.android.app.clockpackage"
```

plus a compatibility class in that Java package:

```java
package com.sec.android.app.clockpackage;
public final class LiveIconLoader {
    public static Drawable getLiveIcon(Context c) { ... }
    public static Drawable getLiveIcon(Context c, int flag, Resources r) { ... }
}
```

It installed successfully as a normal debug-signed app.

### Result: alarm icon now works

After setting an alarm through this build:

```text
RTC_WAKEUP #11: Alarm{... com.sec.android.app.clockpackage}
  tag=*walarm*:com.example.utcclock.ACTION_ALARM
  Alarm clock:
    triggerTime=2026-11-06 19:58:00.000
    showIntent=PendingIntent{... com.sec.android.app.clockpackage startActivity}
  operation=PendingIntent{... com.sec.android.app.clockpackage broadcastIntent}
```

SystemUI changed to:

```text
StatusBarIconView(slot='alarm_clock' ... visibleState=ICON)
```

So the package name alone is enough for SystemUI's alarm-icon allowlist.

### Result: live icon still does not work

One UI Home recognized the package as `CLOCK`:

```text
I HoneySpace.LiveIconSupplier: time tick - 118, CLOCK, 18:59 - ...
I HoneySpace.LiveIconSupplier: updateIcon - 118, CLOCK, true - 18:59, ...
```

But the icons still displayed `12:00`, and the `LiveIconLoader` shim log was
never called. The framework gate is in `android.content.om.appicon.LiveIconUtils`:

```java
private static final List<String> sLiveIconAllowed = Arrays.asList(
    "com.sec.android.app.clockpackage",
    "com.samsung.android.calendar",
    "com.samsung.android.smartsuggestions...SuggestionUiActivity",
    "com.sec.android.daemonapp");

public static boolean supportLiveIcon(ApplicationInfo ai) {
    return ai != null
        && sLiveIconAllowed.contains(ai.packageName)
        && ai.isSignedWithPlatformKey();
}
```

The debug-signed build fails `isSignedWithPlatformKey()`, so
`LauncherActivityInfo.semGetBadgedIconForIconTray()` never calls the app's
`LiveIconLoader`. **The live launcher icon cannot be reproduced with a
third-party-signed APK on One UI**, even with the exact package name.

The retained decompilation is `analysis/device/LiveIconUtils.java`.
