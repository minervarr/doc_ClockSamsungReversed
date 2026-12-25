# UTC Clock — NativeActivity/JNI reconstruction

> Current test-device state and open decisions:
> [`../analysis/DEVICE_HANDOFF.md`](../analysis/DEVICE_HANDOFF.md).
>
> **Restore status (2026-11-06):** the original Samsung Clock 12.5.60.27
> (SDK 36) is now installed as a user app. Its platform signature makes the
> live launcher icon work; the alarm icon and alarm path were verified. See
> [`../analysis/device/restore/README.md`](../analysis/device/restore/README.md).
> The reconstruction below remains the fallback; a debug-signed build still
> cannot show the live icon.

A small Android alarm clock built from the behaviour described in
`../analysis/REPORT.md`:

- **Digital clock** in the app, driven by `TextClock` and fixed to **UTC**.
- **System alarm** via `AlarmManager.setAlarmClock()`: the alarm is registered
  in the system next-alarm state and wakes the app without a permanently
  running service. On AOSP this also produces the status-bar alarm icon; on
  Samsung One UI the icon is filtered by a hardcoded SystemUI allowlist (see
  `../analysis/device/DEVICE_DEBUG.md`).
- **Live launcher icon**: implements Samsung's observed `LiveIconSupport` /
  `LiveIconLoader` shape, but One UI Home only attaches live icons to
  `com.sec.android.app.clockpackage` and `com.samsung.android.calendar`. For a
  third-party package it is ignored, so the launcher icon is static.
- **Portable live time**: a home-screen `TextClock` widget with UTC, plus an
  **Add live clock widget** button.
- **JNI**: UTC formatting and "next UTC alarm" arithmetic are implemented in
  C++ (`native-lib.cpp`) using `gmtime_r`/`timegm`.

## Why not `NativeActivity`?

`android.app.NativeActivity` is the entry point for a native **EGL/OpenGL**
UI. It cannot host a normal Java/XML screen, so using it would replace the
simplest possible UI with native rendering code. The request explicitly asked
for the simplest Android UI, so this project uses a normal `Activity` + XML
and calls native code only for the UTC arithmetic. If a native GL surface is
required, that is a separate design; tell me and I can add a `NativeActivity`
screen, but it will not use XML.

## Build

Two product flavors are defined:

| Flavor | applicationId | Use |
| --- | --- | --- |
| `standard` | `com.example.utcclock` | normal install; alarm works but One UI hides its status-bar icon |
| `samsungclock` | `com.sec.android.app.clockpackage` | replacement for a removed Samsung Clock; One UI shows the alarm icon |

Build either:

```bash
./gradlew assembleStandardDebug
./gradlew assembleSamsungclockDebug
```

Outputs:

```
app/build/outputs/apk/standard/debug/app-standard-debug.apk
app/build/outputs/apk/samsungclock/debug/app-samsungclock-debug.apk
```

Prerequisites used here:

- JDK 17+
- Android SDK 37 (`compileSdk 37`)
- NDK `30.0.16248370`
- CMake `3.22.1`
- Gradle 9.5.0 + AGP 9.2.0 (the wrapper is included)

```bash
cd reconstruction
export ANDROID_HOME="$HOME/Android/Sdk"
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

The APK is at:

```
app/build/outputs/apk/debug/app-debug.apk
```

`local.properties` currently points at `/home/nerio/Android/Sdk`; change it
for another machine.

## How it works

### UTC time

- `NativeUtc.formatUtc(long)` → `gmtime_r` + `strftime("%H:%M UTC")`.
- `NativeUtc.nextUtcAlarm(hour, minute, now)` → `timegm` on the requested
  UTC fields; if the result is not in the future, add one day and normalize.
- `TextClock` in `activity_main.xml` and `widget_clock.xml` has
  `android:timeZone="UTC"` and 24-hour `HH:mm` formats.
- The `TimePicker` values are interpreted as UTC by
  `NativeUtc.nextUtcAlarm`, not by the device time zone.

### Alarm flow

```
TimePicker (UTC)
      │
      ▼
AlarmScheduler.schedule()
      │  setAlarmClock(AlarmClockInfo(trigger, showIntent), triggerPI)
      ▼
AlarmManager / SystemUI
      │  AOSP: status-bar alarm icon (One UI hides it for third-party packages)
      │  tapping (when shown) opens MainActivity
      │  exact alarm at trigger time
      ▼
AlarmReceiver (manifest receiver)
      │  startForegroundService
      ▼
AlarmService
      │  mediaPlayback foreground service
      │  full-screen notification + direct activity start
      │  plays default alarm ringtone
      ▼
AlarmActivity
      │  showWhenLocked / turnScreenOn / keep screen on
      │  Dismiss → stopService + clear saved alarm
```

Important details:

- The **trigger** `PendingIntent` is a broadcast, not an activity. Android
  blocks background activity starts from an alarm's activity
  `PendingIntent`; the broadcast → foreground-service path is the reliable
  pattern.
- The **show** `PendingIntent` in `AlarmClockInfo` is `MainActivity`, so
  tapping the status-bar alarm icon (on launchers/SystemUI that show it) opens
  the app rather than the ringing screen.
- `AlarmService` uses `FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK` and plays the
  default alarm tone. It exists only while the alarm rings.
- `AlarmActivity` is launched by the full-screen notification when the device
  is locked/screen-off. When the device is unlocked and the app is visible,
  `AlarmService` also tries a direct `startActivity`; if the platform blocks
  it, the heads-up notification remains usable.
- `BootReceiver` re-schedules the stored epoch after
  `BOOT_COMPLETED`/`TIME_SET`/`TIMEZONE_CHANGED`.
- `AlarmScheduler.cancel()` cancels the system alarm and removes the stored
  epoch; the status-bar icon disappears because the system no longer has a
  next alarm clock.

### Exact-alarm permissions

The manifest declares:

```xml
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
<uses-permission android:name="android.permission.USE_EXACT_ALARM" />
```

- API 31/32: `SCHEDULE_EXACT_ALARM`; the app checks
  `canScheduleExactAlarms()` and opens
  `ACTION_REQUEST_SCHEDULE_EXACT_ALARM` if needed.
- API 33+: `USE_EXACT_ALARM` is install-granted for genuine alarm-clock apps,
  so the check normally returns true. (Publishing with this permission is
  subject to Google Play policy.)
- If exact-alarm access is denied, the app shows a Toast and opens the special
  access screen instead of throwing.

### Live icon (Samsung One UI)

`AndroidManifest.xml`:

```xml
<meta-data android:name="LiveIconSupport" android:value="true" />
```

`LiveIconLoader` provides both signatures observed in the Samsung Clock APK:

```java
public static Drawable getLiveIcon(Context context)
public static Drawable getLiveIcon(Context context, int flag, Resources themeRes)
```

It draws a rounded dark square, `HH:mm` in monospace, and a small `UTC` label,
using **UTC** and the device's app-icon size. There is no timer or service:
the launcher is expected to call the factory when it redraws the icon.

**This is ignored by One UI Home for third-party packages.** The launcher
hardcodes live icons to `com.sec.android.app.clockpackage` and
`com.samsung.android.calendar` (`LiveIconManager.Type.PACKAGE_CLOCK` /
`PACKAGE_CALENDAR`). It never calls this class for `com.example.utcclock`, so
the launcher keeps the static `12:00 UTC` mipmap. AOSP launchers ignore
`LiveIconSupport` entirely. The home-screen widget is the portable live clock.
The device evidence is in `../analysis/device/DEVICE_DEBUG.md`; the constraint
and the root/widget/shortcut options for this app are recorded in
[`../analysis/LIVE_ICON_RECONSTRUCTION.md`](../analysis/LIVE_ICON_RECONSTRUCTION.md).

### Same-package build and the platform-signature wall

The `samsungclock` flavor uses `applicationId com.sec.android.app.clockpackage`
and a `LiveIconLoader` shim in that Java package. On the test SM-S918B (original
Samsung Clock removed):

- **Alarm icon: works.** `showIntent.getCreatorPackage()` becomes
  `com.sec.android.app.clockpackage`, so SystemUI's allowlist passes and
  `alarm_clock` becomes visible.
- **Live launcher icon: still does not work.** One UI Home recognizes the
  package as `CLOCK` and runs its per-minute update, but the framework's
  `LiveIconUtils.supportLiveIcon()` requires
  `ApplicationInfo.isSignedWithPlatformKey()` in addition to the package-name
  allowlist. A debug-signed build fails that check, so the framework never
  calls our `LiveIconLoader`. **The live icon cannot be produced by a
  third-party-signed APK on One UI.**
- A widget remains the working live clock. The static launcher icon is
  `12:00 UTC`.

If you ever want to restore Samsung's own Clock, uninstall this package first
(signatures differ), then install the matching Samsung APK from
`../originalAPK/` (use `-1256027100.apk` for Android 16 / SDK 36). Samsung's
APK is platform-signed and should pass the live-icon check, but it is Samsung
Clock, not this app; it also will not have privileged system permissions when
installed as a normal user app.

### Widget

`ClockWidgetProvider` hosts a `TextClock` with `timeZone="UTC"` and
`updatePeriodMillis="0"`. `TextClock` updates itself, so the widget needs no
per-minute `AlarmManager` wakeup. Tap the widget to open the app.

The **Add live clock widget** button calls
`AppWidgetManager.requestPinAppWidget(...)`. If One UI Home supports widget
pinning, confirm the prompt and the UTC clock appears on the home screen; if
not, the Toast tells you to use the home-screen widget picker.

## Verification

Built and tested on an API 37 emulator:

- App launches; the in-app clock shows UTC while the emulator status bar shows
  local time. See `docs/main.png`.
- `setAlarmClock` is visible in `dumpsys alarm`:
  - `Next alarm clock information: time=...`
  - `Alarm clock: ... showIntent=... startActivity`
  - `operation=... broadcastIntent` (the trigger broadcast)
- SystemUI registers the icon:
  - `alarm_clock holder=... visible=true`
  - `docs/statusbar-alarm.png` shows the alarm icon next to the status-bar
    clock.
- At trigger time the service starts, the ringtone plays, and the alarm
  activity appears:
  - `docs/alarm-notification.png` (unlocked: heads-up + alarm screen)
  - `docs/alarm-fullscreen.png` (screen off: full-screen activity wakes the
    device)
- Dismissing stops `AlarmService`, removes the notification, and clears the
  saved alarm.
- Cancel from the main screen clears the system next-alarm clock.
- Rebooting with a saved future alarm re-schedules it through `BootReceiver`.
- `./gradlew lintDebug` passes.

### Samsung SM-S918B (Android 16 / One UI)

Read-only device inspection:

- `dumpsys alarm` shows the app's alarm clock:
  `triggerTime=2026-11-06 22:38:00`, `showIntent=... com.example.utcclock
  startActivity`, `operation=... broadcastIntent`.
- `USE_EXACT_ALARM`, `POST_NOTIFICATIONS`, `USE_FULL_SCREEN_INTENT` are granted.
- SystemUI nevertheless reports
  `alarm_clock holder=StatusBarIconHolder(type=ICON tag=0 visible=false)`.
- Decompiling the device's SystemUI shows the hardcoded creator-package filter
  in `PhoneStatusBarPolicyExt`; decompiling One UI Home shows the hardcoded
  clock/calendar package allowlist in `LiveIconSupplier`.
- Full details and decompiled snippets: `../analysis/device/DEVICE_DEBUG.md`.

The exact commands and observed dumps are in
`../analysis/REPRODUCE.md` and the screenshots under `docs/`.

## Limitations

- **One UI alarm icon:** On a normal package (`com.example.utcclock`), Samsung
  SystemUI hides `alarm_clock` because the `AlarmClockInfo.showIntent` creator
  package is not allowlisted. On the `samsungclock` flavor
  (`com.sec.android.app.clockpackage`) the icon **does** appear; this was
  verified on SM-S918B. The alarm itself works in both cases.
- **One UI live icon:** One UI Home hardcodes live icons to Samsung Clock and
  Samsung Calendar. Even with the exact `com.sec.android.app.clockpackage`
  package name, the framework's `LiveIconUtils.supportLiveIcon()` additionally
  requires `isSignedWithPlatformKey()`. A debug/third-party signature fails, so
  the launcher icon stays static. Use the widget.
- **Package takeover:** The `samsungclock` flavor is not a normal app install.
  It occupies the Samsung Clock package name, cannot coexist with Samsung
  Clock, and will block a differently-signed Samsung Clock update until it is
  uninstalled. Use it only on a device where Samsung Clock was deliberately
  removed (as in the test device).
- On an unlocked, interactive device Android may show a heads-up
  notification instead of a full-screen alarm; the service still rings and
  the notification is actionable. On a locked/screen-off device the
  full-screen intent launches the activity (verified).
- `USE_FULL_SCREEN_INTENT` and `POST_NOTIFICATIONS` can be restricted by the
  user/OEM. The app requests `POST_NOTIFICATIONS`; full-screen access is
  checked by the platform.
- No repeating alarms, snooze, or multiple alarms. The alarm is one-shot, as
  requested.
- The app is a demo, not a Play-policy-complete alarm product. In particular,
  `USE_EXACT_ALARM` distribution is restricted to genuine alarm/calendar apps.

## File map

```
app/src/main/
├── AndroidManifest.xml
├── cpp/
│   ├── CMakeLists.txt
│   └── native-lib.cpp              # gmtime_r/timegm UTC arithmetic
├── java/com/example/utcclock/
│   ├── MainActivity.java           # TextClock + TimePicker + schedule
│   ├── AlarmScheduler.java         # setAlarmClock / cancel / permission
│   ├── AlarmReceiver.java          # trigger broadcast → foreground service
│   ├── AlarmService.java           # ringtone + full-screen notification
│   ├── AlarmActivity.java          # alarm screen / dismiss
│   ├── BootReceiver.java           # reschedule after boot/time change
│   ├── ClockWidgetProvider.java    # home-screen UTC TextClock
│   ├── LiveIconLoader.java         # Samsung LiveIconSupport factory
│   └── NativeUtc.java              # JNI declarations
└── res/
    ├── layout/                     # main, alarm, widget
    ├── xml/clock_widget_info.xml
    ├── drawable/                   # widget background, notification icon
    ├── values/                     # strings, theme
    └── mipmap-*/                   # generated static digital-clock icons
tools/make_icons.py                 # regenerates the static icons
docs/                               # emulator screenshots
```

The original APKs under `../originalAPK/` are untouched.
