# Samsung Clock — live icon and alarm/OS integration

Static reverse engineering of five `com.sec.android.app.clockpackage` APKs for
Android 13 → 17 (SDK 33 → 37).

- Package: `com.sec.android.app.clockpackage`
- Device profile used for download: `SM-S918B`
- Scope: clock/launcher icon, alarm scheduling, status-bar alarm indicator,
  exact-alarm permissions, and the timer/stopwatch OS integration.
- Out of scope: wellbeing/Samsung Health tracking, Bixby content features,
  widget visual design.
- Method: REA (`decode_android_resources`, `search_android_classes`,
  `inspect_android_class`, `inspect_android_method`,
  `trace_android_references`, `inspect_apk_signature`), apktool 3.0.3,
  JADX 1.5.6. No APK was executed and no device/emulator was used.

All code statements below are **static observations** unless explicitly marked
**inference**. Static decompilation cannot prove runtime ordering or the
behaviour of Samsung's launcher/SystemUI, which are not part of these APKs.

---

## TL;DR

1. **The launcher icon is a live-icon contract, not a background service.**
   The manifest declares `LiveIconSupport=true`. One UI Home (and possibly
   SystemUI/recents) loads the app class
   `com.sec.android.app.clockpackage.LiveIconLoader` and calls its static
   `getLiveIcon(...)`. That method composes a fresh `Drawable` from the app's
   own clock-face bitmaps and rotates the hour/minute hands using
   `Calendar.getInstance()`. There is **no app-side timer or service** for the
   icon in the APK.

2. **The status-bar alarm icon comes from `AlarmManager.setAlarmClock()`.**
   The app passes an `AlarmClockInfo(triggerTime, showIntent)` plus the trigger
   `PendingIntent`. Android keeps this as the system's "next alarm clock";
   SystemUI renders the alarm icon and uses `showIntent` when the user taps it.
   This is a public Android API, not a Samsung-private notification trick.

3. **An alarm does not need an always-on service.** The exact alarm wakes the
   app at the trigger time via a manifest-declared `BroadcastReceiver`
   (`AlarmSecurityReceiver`). That receiver starts `AlarmService` as a
   foreground service and the full-screen `AlarmAlertActivity`. The foreground
   service exists only during the alarm, not permanently.

4. **The biggest alarm difference between builds is the exact-alarm
   permission.** SDK 33 uses `SCHEDULE_EXACT_ALARM`, checks
   `canScheduleExactAlarms()`, and opens
   `android.settings.REQUEST_SCHEDULE_EXACT_ALARM` if denied. SDK 34+ adds
   `USE_EXACT_ALARM` (granted at install) and **removes the runtime check from
   the alarm scheduler**.

5. **These are five different app releases, not one binary recompiled five
   times.** Versions go 12.2.15 → 12.6.05; `minSdk == targetSdk == 33…37`.
   A newer APK will not install on an older Android release. An older APK will
   install on a newer release, but then the newer OS applies the older
   `targetSdk` behaviour (notably the Android 14 exact-alarm rule).

---

## 1. Artifacts

| SDK | App version | versionCode | minSdk | targetSdk | APK SHA-256 (prefix) |
| --- | --- | --- | --- | --- | --- |
| 33 | 12.2.15.12 | 1221512100 | 33 | 33 | `adc17dc0042c01cd…` |
| 34 | 12.3.30.38 | 1233038100 | 34 | 34 | `a6f91705d8354eef…` |
| 35 | 12.4.10.10 | 1241010100 | 35 | 35 | `e10ac5912d7424f2…` |
| 36 | 12.5.60.27 | 1256027100 | 36 | 36 | `5d27dbe24dd99943…` |
| 37 | 12.6.05.23 | 1260523100 | 37 | 37 | `cba916854df8c8ab…` |

Full hashes and the download provenance are in
`originalAPK/MANIFEST.md`.

The two inspected builds (SDK 33 and SDK 37) are signed by the same
certificate
(`SHA-256 34df0e7a9f1cf1892e45c056b4973cd81ccf148a4050d11aea4ac5a65f900a42`).
SDK 33 carries v1+v2 signatures; SDK 37 carries v1+v2+v3. This is consistent
with successive releases of the same Samsung app, not unrelated builds.
The app is built as a Samsung system app: it declares signature/privileged
permissions and calls hidden Samsung framework APIs, which an ordinary
third-party install will not be granted.

Decoded manifests retained in `analysis/manifests/sdk33.xml` … `sdk37.xml`.

---

## 2. The time-driven launcher icon ("Live Icon")

### 2.1 The contract

`AndroidManifest.xml` (all five versions) contains:

```xml
<meta-data android:name="LiveIconSupport" android:value="true"/>
```

The APK exposes exactly one entry point for it:

```java
// com.sec.android.app.clockpackage.LiveIconLoader (SDK 33/34)
public class LiveIconLoader {
    public static Drawable getLiveIcon(Context context) {
        return k.f(context);          // SDK 34: common.util.o.q(context)
    }
}
```

SDK 35+ rewrites the same class in Kotlin and adds an overload:

```java
// com.sec.android.app.clockpackage.LiveIconLoader (SDK 35+)
public final class LiveIconLoader {
    public static final Drawable getLiveIcon(Context context, int flag, Resources themeRes) {
        return LiveIconUtil.getLiveIcon(context, themeRes);
    }
}
```

Key observation: `trace_android_references` on `LiveIconLoader` returns
**zero incoming references inside the APK**. Nothing in the app calls it. The
only remaining caller is an external system component that knows the contract
from `LiveIconSupport` and the class name/signature. That is almost certainly
One UI Home; the code also queries icon sizes from
`com.sec.android.app.launcher`, `com.sec.android.app.easylauncher`,
`com.android.systemui`, and `com.sec.android.emergencylauncher`, which shows the
same factory is expected to serve several icon surfaces. (Caller identity is an
**inference**; the zero internal references and manifest flag are observed.)

**Correction (device follow-up, §8):** on the tested One UI Home build,
HoneySpace hardcodes live icons to `com.sec.android.app.clockpackage` and
`com.samsung.android.calendar`. The class is not called for a third-party
package. The inference above applies to Samsung's own Clock package (and
possibly older launchers), not to arbitrary apps.

Evidence:
- `inspect_android_class` LiveIconLoader: `ev_aabe7d54fcbe5b1955cf5d6b275ca6f52959578f7560052606803c9a62edbab2`
- `inspect_android_method` `getLiveIcon`: `ev_ba7395e762a40235694242a7f537346c6696b0b223d8bbece7867f241253e71a`
- `trace_android_references` (total 0): `ev_596980df90780010c74883695aa6095059e25a2792afa9bfcfa925e960dcdc20`
- `inspect_android_method` `common.util.k.f`: `ev_bb5c22a330a35dcc73d3e1769c90808931740b56144257b5ff912ff8d4fc1e60`

### 2.2 How the Drawable is composed (SDK 33)

The real implementation is `com.sec.android.app.clockpackage.common.util.k`
(renamed `LiveIconUtil` from SDK 35). The relevant path:

1. Read `Settings.System.current_sec_appicon_theme_package` (Samsung theme
   package override).
2. Resolve its own resources with
   `PackageManager.getResourcesForApplication("com.sec.android.app.clockpackage")`.
3. Load separate mipmap layers by resource name:
   - `clock_adaptive_bg_default` (background)
   - `clock_adaptive_dial_default` (dial/foreground)
   - `clock_color_dial_default` (monochrome layer)
   - `clock_adaptive_hour_default`
   - `clock_adaptive_min_default`
4. Read the current local time with
   `Calendar.getInstance(Locale.getDefault())`.
5. Rotate and draw the hands onto the dial:

```java
Calendar calendar = Calendar.getInstance(Locale.getDefault());
int hour = calendar.get(Calendar.HOUR_OF_DAY);   // 0..23
int minute = calendar.get(Calendar.MINUTE);      // 0..59

drawRotated(canvas, hourHandId,   hour * 30.0f + 0.5f * minute);
drawRotated(canvas, minuteHandId, minute * 6.0f);
```

6. Return the result as an `AdaptiveIconDrawable(background, foreground,
   monochrome)` when the adaptive path is enabled; otherwise return the
   composed bitmap.

The hand angles are the standard clock angles:
`hour = 30° × hour + 0.5° × minute`, `minute = 6° × minute`.
Only hours and minutes are read, so a per-minute redraw is sufficient.

The code chooses a density bucket based on the largest icon size advertised by
the launcher/SystemUI and loads the matching mipmap density. If a Samsung theme
package is active it uses theme resources (`mipmap/clock_bg`,
`clock_hour_hand`, `clock_minute_hand`) at 480 dpi; otherwise it uses the
adaptive layers.

A reconstruction using the SDK 33 xxhdpi layers and the exact angle formula
(10:10) is in `analysis/live-icon-1010.png`. It is a reconstruction, not a
runtime screenshot.

### 2.3 Who updates it, and how often

We found **no scheduler that targets the icon**: there is no call path from
`AlarmManager`, `Handler`, `JobScheduler`, `WorkManager`, or a service to
`LiveIconLoader`. The method is a pure factory. (The APK does use
`AlarmManager`/`Handler` elsewhere, for alarms and timers; those paths do not
touch the icon.) Therefore:

- The redraw trigger belongs to One UI Home/SystemUI, not the Clock app.
- Because the calculation only uses hour+minute, the caller must redraw at
  least once per minute for the icon to look current. The actual caller
  cadence is not observable in these APKs. (Inference.)

This is why the live icon costs the app nothing in background CPU: the app
only supplies a synchronous `Drawable` factory; the launcher owns the "tick".

### 2.4 Evolution across versions

| | SDK 33 | SDK 34 | SDK 35/36/37 |
| --- | --- | --- | --- |
| Entry point | `LiveIconLoader.getLiveIcon(Context)` | same | `LiveIconLoader.getLiveIcon(Context, int, Resources)` |
| Implementation | obfuscated `common.util.k.f` | obfuscated `common.util.o.q` | named `common.util.LiveIconUtil` (Kotlin) |
| Resource resolution | app resources | app resources | app resources or caller-supplied `themeRes` |
| Samsung theme | `current_sec_appicon_theme_package` | same | same + explicit `themeRes` overload |
| Monochrome layer | third adaptive layer (`clock_color_dial_default`) | same | dedicated `getMonoChromeDrawable()`; rotates only the minute hand |
| Color-theme app icon | no | no | checks `StateUtilsBase.isColorThemeEnabled()` / `isColorThemeAppIconEnabled()` and alpha-blends the hour hand |
| Imports | Java | Java | Kotlin (`@Metadata`, `$stable`, synthetic `$default`) |

SDK 37's `LiveIconUtil.getLiveIcon` also supports a caller-provided
`Resources themeRes`; if non-null it resolves `mipmap/clock_bg`,
`clock_hour_hand`, `clock_minute_hand` from
`appIconPackageName` (the Samsung theme package) instead of its own APK. This
lets the launcher pass a theme resource set directly.

SDK 35+ adds a `flag` parameter to the loader signature but the
SDK 36/37 implementation ignores it (`getLiveIcon(Context, Resources)`); the
synthetic `$default` bridge keeps source compatibility for Kotlin callers.

Evidence for SDK 37:
- `inspect_android_method` `LiveIconUtil.getLiveIcon`: `ev_dc1c551171225ad68eade8dff108192c936d6530341d4eb91c991c8033947d55`
- `inspect_android_method` `LiveIconLoader.getLiveIcon`: `ev_da32a5956db98f8b83a44bb9a7069caa1bf3cae69d270b07c8a75a9838619951`

SDK 33/34 and SDK 35+ decompiled copies are retained under
`analysis/decompiled/`.

### 2.5 What is and is not portable

The **drawing math** is ordinary Android code: `Calendar`, `Bitmap`,
`Matrix.setRotate`, `Drawable`. The **contract** is Samsung-specific:
`LiveIconSupport` + a class named `LiveIconLoader` with a static
`getLiveIcon` is read by Samsung's launcher, not by AOSP. A normal app cannot
make a stock Android launcher redraw its icon every minute with this mechanism;
it needs launcher support (or a widget/ongoing notification instead).

---

## 3. Alarm icon in the status bar, and the OS alarm path

### 3.1 The API that produces the icon

The app uses the public `AlarmManager` "alarm clock" API:

```java
AlarmManager am = (AlarmManager) context.getSystemService("alarm");

// Trigger: what the system delivers at alarm time.
PendingIntent trigger = PendingIntent.getBroadcast(context, 0, alarmIntent, flags);

// Show: what the system opens if the user taps the alarm indicator.
PendingIntent show = PendingIntent.getActivity(
        context, 0,
        new Intent("com.samsung.sec.android.clockpackage.alarm.ALARM_VIEWALARM")
            .putExtra("alarmId", alarm.id)
            .setComponent(new ComponentName(context, AlarmHandleActivity.class)),
        flags);

am.setAlarmClock(new AlarmManager.AlarmClockInfo(alarm.alertTime, show), trigger);
```

Android's documented semantics (verified against the `AlarmManager`
reference):

- `AlarmClockInfo` is "an immutable description of a scheduled alarm clock
  event".
- `setAlarmClock` schedules an alarm that "represents an alarm clock, which
  will be used to notify the user when it goes off"; the system "will
  typically also use the information supplied here to tell the user about this
  upcoming alarm if appropriate".
- `getNextAlarmClock()` returns the next alarm scheduled by **any** app using
  `setAlarmClock()`.
- `ACTION_NEXT_ALARM_CLOCK_CHANGED` is sent when that value changes.
- These alarms are allowed to trigger in Doze and are allowed to start a
  foreground service even when the app is in the background.

SystemUI's alarm indicator is driven by this system state: it listens for the
next-alarm-clock change, shows the status-bar alarm icon when
`getNextAlarmClock()` is non-null, and uses the `AlarmClockInfo`'s show
`PendingIntent` for the tap action. The APK does **not** post a persistent
notification to get the icon; the icon is not owned by the app process.

This is the key answer to "why does the alarm icon appear without an always-on
background app": the **system** holds the next-alarm state and draws the icon.

### 3.2 The app's scheduler (SDK 33 vs SDK 37)

SDK 33, obfuscated `j6.e` (JADX name `AlarmManagerUtil`), method `h(Context)`:

```java
if (com.sec.android.app.clockpackage.common.util.v.m(context)) {   // canScheduleExactAlarms
    ...
    PendingIntent trigger = PendingIntent.getBroadcast(context, 0, intent, ClockUtilsBase.c());
    PendingIntent show = trigger;
    if (Feature.W()) {                                             // hard-coded true
        show = PendingIntent.getActivity(context, 0,
                new Intent("...ALARM_VIEWALARM")
                    .putExtra("alarmId", alarm.id)
                    .setComponent(new ComponentName(context, AlarmHandleActivity.class)),
                ClockUtilsBase.i());
    }
    ((AlarmManager) context.getSystemService("alarm"))
        .setAlarmClock(new AlarmManager.AlarmClockInfo(alarm.alertTime, show), trigger);
    ...
}
```

SDK 37, named `com.sec.android.app.clockpackage.alarm.repo.AlarmManagerUtil`,
method `enableNextAlert(Context)`:

```java
if (alarm != null) {
    ...
    PendingIntent trigger = PendingIntent.getBroadcast(...);
    PendingIntent show = trigger;
    if (Feature.isQosAndAbove()) {
        show = PendingIntent.getActivity(context, 0,
                new Intent(Alarm.ACTION_ALARM_VIEWALARM)
                    .putExtra("alarmId", alarm.id)
                    .setComponent(new ComponentName(context, AlarmHandleActivity.class)),
                flags);
    }
    ((AlarmManager) systemService)
        .setAlarmClock(new AlarmManager.AlarmClockInfo(alarm.mAlarmAlertTime, show), trigger);
    ...
}
```

The SDK 37 scheduler has **no `canScheduleExactAlarms()` guard** around this
call. The permission check was removed between SDK 33 and SDK 34 (see §3.4).

The app schedules more than one `AlarmClockInfo`:

| Purpose | API | Timing |
| --- | --- | --- |
| Next alarm (the one that rings) | `setAlarmClock` | alarm time |
| "Upcoming alarm" notification | `setExactAndAllowWhileIdle` | 5/15/30 min before (preference; default 30); SDK 35+ adds an "off" value |
| Bixby briefing prep | `setAlarmClock` | ~59 s before (with random jitter) |
| Pre-dismissed alarm cleanup | `setAlarmClock` | closest pre-dismissed alert time |
| Bedtime/wake-up schedule notifications | `setAlarmClock` + extra `dontShowAlarmIcon` | computed bedtime/wake time |

Because `getNextAlarmClock()` considers every `setAlarmClock` alarm, the status
bar icon can reflect the earliest of these; the app adds `dontShowAlarmIcon` to
the bedtime/wake-up pending intents, but no code in the APK reads that extra.
It is presumably consumed by Samsung's SystemUI/AlarmManager to suppress the
indicator for those internal reminders. That consumer is **unknown** from this
APK.

### 3.3 What happens at alarm time

1. `AlarmManager` delivers the trigger `PendingIntent` broadcast to
   `com.sec.android.app.clockpackage.alarm.receiver.AlarmSecurityReceiver`.
   This works even if the app process is not running and the device is idle.
2. `AlarmSecurityReceiver.onReceive()` handles
   `com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT` and calls
   `AlarmServiceHelper` / `k6.e.a(...)`.
3. That helper calls `context.startForegroundService(new Intent(context,
   AlarmService.class))`. `setAlarmClock` alarms are allowed to start a
   foreground service from the background.
4. The alarm service path (`AlarmService` / its `alarm.service.a` helper)
   brings up the alarm UI
   (`AlarmAlertActivity`, declared `directBootAware`, `showWhenLocked`,
   `turnScreenOn`) and handles sound/vibration/snooze.
5. The receiver also reschedules the next alarm and the satellite timers.

Relevant manifest declarations:

```xml
<receiver android:name="...AlarmReceiver" android:directBootAware="true">
  <intent-filter>
    <action android:name="android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED"/>
    <action android:name="android.intent.action.TIME_SET"/>
    <action android:name="android.intent.action.TIMEZONE_CHANGED"/>
    <action android:name="android.intent.action.LOCKED_BOOT_COMPLETED"/>
    <action android:name="android.intent.action.BOOT_COMPLETED"/>
    <action android:name="android.intent.action.MY_PACKAGE_REPLACED"/>
    ...
  </intent-filter>
</receiver>

<activity android:name="...AlarmAlertActivity"
          android:directBootAware="true"
          android:showWhenLocked="true"
          android:turnScreenOn="true"/>
```

This is the "no always-on background" part: the app is dormant until the
system alarm wakes it. The foreground service is a consequence of ringing, not
a prerequisite for the icon.

Evidence:
- `AlarmReceiver.onReceive` (all reschedule actions):
  `ev_9824057082dea2486c1a1b3ccca0d6466de1c1d314b1f9940946757581e7262d`
- `AlarmManagerUtil` SDK 33 `h()`:
  `ev_0338736b3658665973858eae4867e87bbbffac86bca1a68a613fe63c34f7a286`
- `AlarmManagerUtil` SDK 37 `enableNextAlert()`:
  `ev_e52b4fc698f087f3cab03c5b6282020a546de3982ed34a2ed9f87eaf980bc3be`
- `AlarmSecurityReceiver` decompiled copy:
  `analysis/decompiled/AlarmSecurityReceiver-sdk33.java`

### 3.4 Exact-alarm permission: the real SDK 33 → 34 difference

Android 12+ requires `SCHEDULE_EXACT_ALARM` (or an exemption) for
`setExact*`, `setExactAndAllowWhileIdle`, and `setAlarmClock`. Android 14
changed the default: for most newly installed apps targeting 33+, the
`SCHEDULE_EXACT_ALARM` special access is denied by default. Calendar/alarm
apps are expected to declare `USE_EXACT_ALARM` instead; it is a normal
permission granted at install and cannot be revoked.

The APKs match that story exactly:

| | SDK 33 | SDK 34 | SDK 35 | SDK 36 | SDK 37 |
| --- | --- | --- | --- | --- | --- |
| `SCHEDULE_EXACT_ALARM` | yes | yes | yes | yes | yes |
| `USE_EXACT_ALARM` | **no** | **yes** | yes | yes | yes |
| Runtime `canScheduleExactAlarms()` in scheduler | **yes** | **no** | no | no | no |
| `REQUEST_SCHEDULE_EXACT_ALARM` prompt | **yes** | **no** | no | no | no |
| `ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED` receiver | yes | yes | yes | yes | yes |

SDK 33 helper (observed):

```java
public static boolean m(Context context) {
    boolean can = Feature.Z()
            ? ((AlarmManager) context.getSystemService("alarm")).canScheduleExactAlarms()
            : true;
    Log.i("PermissionUtils", "hasPermissionScheduleExactAlarm=" + can);
    return can;
}

public static boolean x(Activity activity) {
    if (m(activity)) return true;
    Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
    intent.setData(Uri.parse("package:" + activity.getApplicationContext().getPackageName()));
    activity.startActivityForResult(intent, 11);
    return false;
}
```

SDK 33 calls `x()` from the main `ClockPackage` activity, the alarm-edit
activity base class (`alarm.activity.e`), and the alarm-widget list activity. So on Android 14 with the
SDK 33 build, you get the "Alarms & reminders" special-access screen; if you
deny it, `h()` skips `setAlarmClock` entirely. With the SDK 34+ build, the app
does not even check — `USE_EXACT_ALARM` is install-granted.

Caveat: this is a Samsung-signed/preinstalled app. Privileged/platform-signed
apps are exempt from the Android 14 exact-alarm restriction. If installed as a
privileged system app on a Samsung device, the permission difference may be
invisible in practice. If you sideload the SDK 33 APK as a normal app on
Android 14, the difference is very visible.

Evidence:
- `PermissionUtils.m`:
  `ev_aac197b7d0bca48017e1a81647d2bf1f823a01c1522bb4580a476959cf41f8c5`
- `PermissionUtils.x`:
  `ev_fc77c6a0cbb928c7b2ae6ae468072585b84abc375781c39e69cbef6915a098ea`

### 3.5 Other direct OS/Samsung integrations in the alarm path

| Mechanism | What it does | Notes |
| --- | --- | --- |
| `AlarmManager.setAlarmClock` | System next-alarm state + status-bar icon + Doze wakeup + FGS start exemption | Public API, reproducible |
| `AlarmManager.setExactAndAllowWhileIdle` | Upcoming-alarm notification and timer expiry | Public API, needs exact-alarm access |
| `AlarmManager.semSetAutoPowerUp(String)` | Samsung hidden API: ask the device to power on before the alarm | Only on Samsung framework; called together with a broadcast to Settings |
| `SemStatusBarManager.disable(int)` | Blocks the status bar while the full-screen alarm activity is showing | Samsung hidden API (`sem_statusbar` service); not the alarm icon itself |
| `Settings.System.current_sec_appicon_theme_package` | Samsung theme package for the live icon | Read-only setting |
| `ACTION_BOOT_COMPLETED`, `LOCKED_BOOT_COMPLETED`, `TIME_SET`, `TIMEZONE_CHANGED`, `MY_PACKAGE_REPLACED` | Reschedule alarms after reboot/time changes/app update | Standard broadcasts; receiver is `directBootAware` |
| `ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED` | Reschedule when exact-alarm access is granted | Registered in all five builds |

`semSetAutoPowerUp` is the most Samsung-specific alarm feature: it lets the
Clock app ask the Samsung framework/Settings to power the phone on shortly
before a wake-up alarm. A normal app cannot call this hidden method.

`dontShowAlarmIcon` is only **written** as an Intent extra on the
bedtime/wake-up `PendingIntent`; no code in the APK reads it. Presumed to be a
Samsung SystemUI/AlarmManager hint. (Unknown.)

### 3.6 What a normal app must do to get the same status-bar icon

1. Declare an exact-alarm permission:
   - `USE_EXACT_ALARM` if the app genuinely is an alarm clock/calendar app and
     is distributed within Google Play's policy; or
   - `SCHEDULE_EXACT_ALARM` + `canScheduleExactAlarms()` +
     `ACTION_REQUEST_SCHEDULE_EXACT_ALARM` otherwise.
2. Build an `AlarmClockInfo(triggerAtMillis, showIntent)` where `showIntent` is
   the activity the user should see when tapping the status-bar icon.
3. Call `AlarmManager.setAlarmClock(info, triggerPendingIntent)`.
4. Use a manifest `BroadcastReceiver` for the trigger; at fire time start the
   alarm UI (and, if needed, a foreground service).
5. Reschedule on `BOOT_COMPLETED`, `TIME_SET`, `TIMEZONE_CHANGED`, app update,
   and exact-alarm permission changes.
6. Do **not** keep a permanent foreground service or notification just to show
   the alarm icon. The system owns the icon.

The parts you cannot copy from Samsung Clock without platform support:
- the One UI live launcher icon contract (`LiveIconSupport`);
- `semSetAutoPowerUp`;
- `SemStatusBarManager.disable`;
- privileged/signature permissions and preinstalled status.

---

## 4. Timer and stopwatch (brief, for contrast)

These are the features that *do* use ongoing foreground services:

- **Timer**: `TimerManager` schedules the expiry with
  `AlarmManager.setExactAndAllowWhileIdle(...)` and uses
  `TimerService`/`TimerNotificationService` with `startForeground(...)` while
  the timer is active. The notification is the user-visible countdown.
- **Stopwatch**: `StopwatchNotificationService` runs as a foreground service
  while the stopwatch is running. SDK 36/37 call the typed
  `startForeground(id, notification, 0x400)` where `0x400` is
  `FOREGROUND_SERVICE_TYPE_SYSTEM_EXEMPTED` (1024), matching the new
  `FOREGROUND_SERVICE_SYSTEM_EXEMPTED` permission. The SDK 33 build uses the
  untyped two-argument `startForeground`; other services in later builds use a
  typed helper.
- **Alarm**: no permanent service; exact alarm → receiver → short-lived
  `AlarmService`/activity at trigger time.

That contrast is the practical reason the alarm feels "lighter" than a
third-party alarm app that keeps a service alive: Samsung Clock uses the
system alarm queue for alarms and only uses foreground services for
timer/stopwatch state.

---

## 5. Cross-version differences

### 5.1 Permissions that changed (alarm/background relevant)

| Permission/change | 33 | 34 | 35 | 36 | 37 |
| --- | --- | --- | --- | --- | --- |
| `USE_EXACT_ALARM` | — | + | + | + | + |
| `FOREGROUND_SERVICE_MEDIA_PLAYBACK` | — | + | + | + | + |
| `FOREGROUND_SERVICE_SYSTEM_EXEMPTED` | — | — | — | + | + |
| `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | — | + | + | + | + |
| `POST_NOTIFICATIONS` | + | + | + | + | + |
| `READ_MEDIA_AUDIO` | + | + | + | + | + |
| `READ_MEDIA_IMAGES`/`VIDEO`/`VISUAL_USER_SELECTED` | — | + | + | + | + |
| `WRITE_EXTERNAL_STORAGE`/`READ_EXTERNAL_STORAGE` | + | + | + | — | — |
| `QUERY_ALL_PACKAGES` | + | — | — | — | — |
| `READ_PHONE_STATE` | + | — | — | — | — |
| `CONTROL_KEYGUARD` | — | + | + | + | + |
| `DEVICE_POWER` | — | — | + | + | + |
| `SUBSTITUTE_NOTIFICATION_APP_NAME` | — | — | + | + | + |
| `ACCESS_SYSTEM_KEY_DISPATCHING` | — | — | — | — | + |

Full permission lists are in the decoded manifests. The exact numbers:
77 permissions in SDK 33, 83 in 34, 84 in 35, 94 in 36, 95 in 37.

### 5.2 Behaviour/code differences

| Area | SDK 33 | SDK 34 | SDK 35/36/37 |
| --- | --- | --- | --- |
| Alarm scheduler | obfuscated Java (`j6.e`) | obfuscated Java (`q9.c`) | named Kotlin `alarm.repo.AlarmManagerUtil` |
| Exact-alarm gate | `canScheduleExactAlarms()` + settings prompt | removed | removed |
| Exact-alarm declaration | `SCHEDULE_EXACT_ALARM` | `SCHEDULE_EXACT_ALARM` + `USE_EXACT_ALARM` | same as 34 |
| Upcoming-alarm notification | preference 5/15/30 min (default 30) | preference 5/15/30 min (default 30) | preference 5/15/30/off |
| Spotify countdown alert | no | yes | yes |
| Glance/widget stack | old widgets | added Glance/WorkManager/widget receivers | more widget variants, `androidx.glance` trampolines |
| UI stack | Java/legacy | mixed | Kotlin/Compose-style refactors |
| Class names | heavily obfuscated | heavily obfuscated | many alarm classes deobfuscated |

### 5.3 What did *not* change

- The live-icon contract and the drawing math.
- The use of `setAlarmClock` for the next alarm and the status-bar indicator.
- The trigger `PendingIntent` → `AlarmSecurityReceiver` → `AlarmService` →
  `AlarmAlertActivity` path.
- `directBootAware` alarm components, `showWhenLocked`/`turnScreenOn` alert
  activity, boot/time-change rescheduling.
- `semSetAutoPowerUp` and the other Samsung hidden APIs.

This is why the UI looks almost identical: the user-facing feature is stable;
the per-OS changes are mostly permissions, background-execution rules, and
new widget/theming APIs.

### 5.4 "Not retrocompatible" in practice

- `minSdk == targetSdk` for each build. The SDK 34 APK cannot be installed on
  Android 13; the SDK 37 APK needs Android 17 (SDK 37).
- The older APK can be installed on a newer OS, but the newer OS applies the
  older `targetSdk` behaviour. The concrete example is the SDK 33 APK on
  Android 14: `SCHEDULE_EXACT_ALARM` is no longer pre-granted to most newly
  installed apps targeting 33+, so the app's `canScheduleExactAlarms()` check
  can fail and it will send you to the special-access screen.
- The SDK 34+ APK declares `USE_EXACT_ALARM`, so it is install-granted and the
  app no longer asks. This is the main user-visible alarm difference between
  the builds, even though the alarm code is otherwise the same.
- If the APK is installed as a privileged Samsung system app, the platform
  exemption can mask the permission difference; sideloading does not get that
  exemption.

---

## 6. Practical conclusions

- **To reproduce the status-bar alarm indicator**: use
  `AlarmManager.setAlarmClock()` with a valid `showIntent`; declare an
  exact-alarm permission; schedule a manifest receiver; handle
  boot/time-change rescheduling. You do not need a permanent service or a
  permanent notification.
- **To reproduce the live clock icon**: you need launcher cooperation. The
  Samsung mechanism is a manifest flag plus an externally-loaded
  `LiveIconLoader.getLiveIcon()` factory; stock Android has no equivalent
  public contract. A widget or a dynamically updated shortcut is the portable
  alternative.
- **To port Samsung Clock between Android versions**: use the build whose
  `minSdk` matches the target device. If you must run an older build on a
  newer OS, expect the newer OS's targetSdk-based permission rules (especially
  exact alarms) to apply.
- **What is genuinely better than a generic alarm app**: the system-owned
  alarm clock state (icon, Doze wakeup, FGS start exemption) and the
  preinstalled/privileged Samsung integrations. The core `setAlarmClock` part
  is available to any app; the live icon and `semSetAutoPowerUp` are not.

---

## 7. Evidence and reproduction

### 7.1 Evidence IDs

| Subject | Evidence ID |
| --- | --- |
| Manifest/resources SDK 33 | `ev_9b5fb0672d0563af86108f8b40f75ee1e319f5df0dc8b0e780e59c54a92b3348` |
| Manifest/resources SDK 34 | `ev_dd8fcaa5d6dfa41a6bbfe38347c3352b39091e135f6ef734aaa0d509ff993c1f` |
| Manifest/resources SDK 35 | `ev_dcdf23e5505328bea1a6159c5887b9c77a3e52b7d6b3373a30551a983071112f` |
| Manifest/resources SDK 36 | `ev_12fa585149865c2bbdc4ccd4ac45b2cc4349b16119f263c215fa4927b91babb9` |
| Manifest/resources SDK 37 | `ev_9ce266a52fa9b75fa43b40d790ef5f869fffd348a106088df2143ce316ea86c1` |
| `LiveIconLoader` class (33) | `ev_aabe7d54fcbe5b1955cf5d6b275ca6f52959578f7560052606803c9a62edbab2` |
| `LiveIconLoader.getLiveIcon` (33) | `ev_ba7395e762a40235694242a7f537346c6696b0b223d8bbece7867f241253e71a` |
| `common.util.k.f` (33) | `ev_bb5c22a330a35dcc73d3e1769c90808931740b56144257b5ff912ff8d4fc1e60` |
| `LiveIconLoader` incoming refs (33) | `ev_596980df90780010c74883695aa6095059e25a2792afa9bfcfa925e960dcdc20` |
| `LiveIconUtil.getLiveIcon` (37) | `ev_dc1c551171225ad68eade8dff108192c936d6530341d4eb91c991c8033947d55` |
| `LiveIconLoader.getLiveIcon` (37) | `ev_da32a5956db98f8b83a44bb9a7069caa1bf3cae69d270b07c8a75a9838619951` |
| `AlarmManagerUtil.h` (33) | `ev_0338736b3658665973858eae4867e87bbbffac86bca1a68a613fe63c34f7a286` |
| `PermissionUtils.m` (33) | `ev_aac197b7d0bca48017e1a81647d2bf1f823a01c1522bb4580a476959cf41f8c5` |
| `PermissionUtils.x` (33) | `ev_fc77c6a0cbb928c7b2ae6ae468072585b84abc375781c39e69cbef6915a098ea` |
| `AlarmManagerUtil.enableNextAlert` (37) | `ev_e52b4fc698f087f3cab03c5b6282020a546de3982ed34a2ed9f87eaf980bc3be` |
| `AlarmReceiver.onReceive` (33) | `ev_9824057082dea2486c1a1b3ccca0d6466de1c1d314b1f9940946757581e7262d` |
| APK signature summary (33) | `ev_4d0e9ef340d8dfb196baa968aa2e5c41f806ab932bf8caaaeb7276073ec0fa52` |
| APK signature summary (37) | `ev_80d0fec156577c150b047cb6d7542e144486fcc5c9521999924849aecd233bc3` |

### 7.2 Retained artifacts

```
analysis/
├── REPORT.md
├── REPRODUCE.md
├── live-icon-1010.png
├── manifests/
│   ├── sdk33.xml … sdk37.xml
└── decompiled/
    ├── LiveIconLoader-sdk33.java
    ├── LiveIconUtil-sdk33.java
    ├── LiveIconLoader-sdk37.java
    ├── LiveIconUtil-sdk37.java
    ├── AlarmManagerUtil-sdk33.java
    ├── AlarmManagerUtil-sdk37.java
    ├── PermissionUtils-sdk33.java
    ├── AlarmReceiver-sdk33.java
    └── AlarmSecurityReceiver-sdk33.java
```

The decompiled copies are JADX output, not original source, and class/method
names may be aliases. The manifests are apktool-decoded XML.

### 7.3 Limitations / unknowns

- The original APKs were not executed. The reconstruction was tested on an
  AOSP API 37 emulator, and the user's `SM-S918B` was inspected read-only with
  ADB (`dumpsys`, SystemUI/Home APK decompilation).
- The live-icon caller is inferred from the manifest flag, the public static
  `LiveIconLoader`, and zero internal references. The exact One UI Home code
  path was later found to be package-gated; see §8.
- `dontShowAlarmIcon` is written but its consumer is not in the APK; the
  One UI SystemUI consumer was found in §8.
- The Samsung certificate was fingerprint-matched across builds but not
  verified as the platform key; no signature authenticity claim is made.
- Only the Samsung builds for one device profile (`SM-S918B`) were analyzed.
- Manifest permission counts are from apktool decoding; runtime-granted and
  privileged permissions may differ by device configuration.

---

## 8. Device follow-up (SM-S918B, Android 16 / One UI)

Read-only ADB inspection and decompilation of the device's system APKs
(`/system_ext/priv-app/SystemUI/SystemUI.apk`,
`/system/priv-app/TouchWizHome_2017/TouchWizHome_2017.apk`):

### 8.1 Status-bar alarm icon

`dumpsys alarm` showed the app's alarm correctly registered as the next alarm
clock, with `showIntent=... com.example.utcclock startActivity`. SystemUI
nevertheless held `alarm_clock ... visible=false`.

`PhoneStatusBarPolicyExt$updateAlarmIconRunnable$1` filters the next alarm
clocks by `showIntent.getCreatorPackage()`:

```java
if ("com.sec.android.app.clockpackage".equals(creatorPackage)) {
    Intent i = showIntent.getIntent();
    return i == null || !i.getBooleanExtra("dontShowAlarmIcon", false);
}
return "com.google.android.deskclock".equals(creatorPackage);
```

Only Samsung Clock and Google Clock are allowed to show the icon. A
third-party package cannot change this. On AOSP, the same `setAlarmClock()`
call shows the icon. The alarm still fires; only the indicator is hidden.

### 8.2 Live launcher icon

One UI Home is HoneySpace. Its `LiveIconManager.Type` contains:

```java
PACKAGE_CLOCK = "com.sec.android.app.clockpackage";
PACKAGE_CALENDAR = "com.samsung.android.calendar";
```

`LiveIconSupplier.isAttachable()` returns true only for those two packages.
For those packages the launcher obtains the icon through
`LauncherApps.resolveActivity(...).semGetBadgedIconForIconTray(...)`; it does
not call an arbitrary app's `LiveIconLoader`. The `LiveIconSupport` flag and
the `LiveIconLoader` class are therefore ignored for a third-party package,
and the launcher keeps the static mipmap.

Full evidence and decompiled snippets:
`analysis/device/DEVICE_DEBUG.md`; retained decompiled source in
`analysis/device/`.

### 8.3 Same-package experiment

The original Samsung Clock package was removed from the test device. A debug
build with `applicationId com.sec.android.app.clockpackage` was installed as a
normal app.

- **Alarm icon:** works. The `showIntent` creator package becomes
  `com.sec.android.app.clockpackage`, SystemUI's allowlist passes, and
  `alarm_clock` becomes visible.
- **Live icon:** still static. One UI Home recognizes the package as `CLOCK`
  and updates it every minute, but the framework gate is stricter than the
  launcher's package check:

```java
// android.content.om.appicon.LiveIconUtils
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

The debug signature fails `isSignedWithPlatformKey()`, so
`LauncherActivityInfo.semGetBadgedIconForIconTray()` never calls the app's
`LiveIconLoader`. A third-party-signed APK cannot reproduce the live icon on
One UI even with the Samsung package name. The retained decompilation is
`analysis/device/LiveIconUtils.java`.

**Restore update (2026-11-06):** Installing the *original* platform-signed
Samsung Clock APK (not a rebuild) does pass this gate. The live launcher icon,
status-bar alarm icon, and alarm ringing were verified on the device. The APK
signer certificate is byte-identical to the device's
`/system/framework/framework-res.apk` certificate. See
`analysis/device/restore/README.md`.

Current device state and open decisions:
`analysis/DEVICE_HANDOFF.md`.

