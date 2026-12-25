# Original Samsung Clock restore — SM-S918B

Date: 2026-11-06, 19:31–19:48 UTC
Device: Samsung `SM-S918B`, Android 16 (SDK 36), One UI, time zone `Etc/GMT+0`
ADB target: `192.168.101.7:36595`

## Outcome

`com.sec.android.app.clockpackage` is now the **original Samsung Clock
12.5.60.27** (`versionCode 1256027100`, `minSdk`/`targetSdk` 36), installed
from `originalAPK/com.sec.android.app.clockpackage-1256027100.apk`.

The debug `samsungclock` flavor was uninstalled first. The package name is the
same, and the signatures differ, so the two APKs cannot coexist.

The key result: **the original APK is platform-signed**, so it passes the One UI
live-icon gate even as a user app:

- APK signer cert SHA-256:
  `34df0e7a9f1cf1892e45c056b4973cd81ccf148a4050d11aea4ac5a65f900a42`
- `/system/framework/framework-res.apk` signer cert SHA-256:
  same value, byte-identical certificate
- `LiveIconUtils.supportLiveIcon()` requires:
  1. package in `sLiveIconAllowed` (includes `com.sec.android.app.clockpackage`)
  2. `ApplicationInfo.isSignedWithPlatformKey()`

Both conditions pass. Patching or re-signing the APK would break the second
condition, so the original APK was kept byte-for-byte intact. After install,
`adb pull` of the installed `base.apk` hashed to
`5d27dbe24dd99943dd6fdae2ccc803fe37ae00cfa78a5a93897744e3388b7852`, identical
to the source APK.

## Verified behavior

### Live launcher icon

One UI Home calls the app's loader once per minute. Observed in logcat:

```text
I/LauncherActivityInfo: Trying to load live icon for com.sec.android.app.clockpackage
I/LiveIconUtil: getLiveIcon was called in ClockPackage
I/LiveIconUtil: getLiveIcon res = com.sec.android.app.clockpackage
I/HoneySpace.LiveIconSupplier: time tick - 120, CLOCK, 19:35 - 19:34
I/HoneySpace.LiveIconSupplier: updateIcon - 120, CLOCK, true - 19:35
```

Visual check: at 19:35 the black hour hand pointed to about 7:35 and the purple
minute hand to about 35 minutes. See
`screenshots/03-home-live-icon.png` and `screenshots/04-live-icon-zoom.png`.

The launcher logs `AppIconSolution: Couldn't get theme package resources,
package is null`. That is benign: no Samsung theme package is active, so the
app's default mipmap layers are used.

### Alarm icon

While the 20:17 UTC alarm was set, SystemUI reported:

```text
StatusBarIconView(slot='alarm_clock' ... visibleState=ICON ...)
```

and `dumpsys alarm` showed:

```text
Next alarm clock information:
  time:1793996220000 = 2026-11-06 20:17:00.000
RTC_WAKEUP ... com.sec.android.app.clockpackage
  tag=*walarm*:com.samsung.sec.android.clockpackage.alarm.EXPLICIT_ALARM_ALERT
  Alarm clock:
    triggerTime=2026-11-06 20:17:00.000
    showIntent=PendingIntent{... com.sec.android.app.clockpackage startActivity}
```

This is the same package-name allowlist in One UI's
`PhoneStatusBarPolicyExt` that blocked the debug/standard builds.

### Alarm ringing and locked-screen wake

A temporary alarm at 19:37 UTC fired:

- `AlarmService` started and later stopped
- `AlarmPlayer` started/stopped vibration and voice
- the ongoing alarm notification was posted and removed on dismiss
- the alarm-volume stream was updated by `com.sec.android.app.clockpackage`

A second temporary alarm at 19:42 UTC was used with the screen off. Logs show
`AlarmAlertActivity` was created and `SCREEN_DIM_WAKE_LOCK
'AlarmAlertActivity'` was acquired with `ACQUIRE_CAUSES_WAKEUP`, so the alarm
activity woke the display while the device was locked/dozing. The alarm had
already ended by the time a screenshot was taken 190 s later, so the screenshot
is black; the log is the evidence.

Both test alarms were deleted. Only these remain in the app:

| Time | Repeat | State |
| --- | --- | --- |
| 06:00 | Mon–Fri | off (factory default) |
| **20:17** | one-shot, Fri 6 Nov | **on** |

The 20:17 alarm is the current next alarm. It was recreated as requested, but
was not waited for after recreation; the same scheduler path was already
exercised by the two test alarms.

### Timer and stopwatch

Both were run-tested, not just opened:

- `am start -a android.intent.action.SET_TIMER ... --ei
  android.intent.extra.alarm.LENGTH 5 --ez
  android.intent.extra.alarm.SKIP_UI true` created a 5-second timer.
  `TimerService` counted down and `TimerAlertPlayer` alerted; a subsequent
  `DISMISS_TIMER` intent stopped the alert and service.
- The stopwatch ran to `00:03.15`, then stopped and reset (screenshot 08).

### App surfaces

Alarm, World clock, Timer and Stopwatch tabs render (screenshots 05–08). No
`FATAL EXCEPTION`, `SecurityException` or permission denial for the package was
found in logcat.

## Package state

```text
versionCode=1256027100 minSdk=36 targetSdk=36
versionName=12.5.60.27
codePath=/data/app/~~SUE_MIBTCCQne8tmRgvUrA==/.../base.apk
flags=[ HAS_CODE ALLOW_CLEAR_USER_DATA ]
privateFlags=[ ... PARTIALLY_DIRECT_BOOT_AWARE ... ]
hiddenApiEnforcementPolicy=0
apkSigningVersion=3
```

`flags` has no `SYSTEM`/`PRIVILEGED` bit: this is a normal `/data/app` install,
not a `priv-app` restore. The platform signature still grants signature-level
permissions and disables hidden-API enforcement (`hiddenApiEnforcementPolicy=0`).

Granted permissions relevant to alarms:

```text
android.permission.USE_EXACT_ALARM: granted=true
android.permission.SCHEDULE_EXACT_ALARM: granted=true
android.permission.START_ACTIVITIES_FROM_BACKGROUND: granted=true
android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK: granted=true
android.permission.FOREGROUND_SERVICE_SYSTEM_EXEMPTED: granted=true
android.permission.POST_NOTIFICATIONS: granted=true
```

`USE_FULL_SCREEN_INTENT` is not declared by this APK; the alarm uses the
`AlarmService`/`AlarmAlertActivity` (`showWhenLocked`, `turnScreenOn`) path.

## Commands

Run from the repository root.

```bash
S=192.168.101.7:36595

# 1. Back up the installed debug build and its only preference.
APK=$(adb -s $S shell pm path com.sec.android.app.clockpackage | sed 's/^package://')
adb -s $S pull "$APK" /tmp/opencode/clock-re/backup/app-samsungclock-debug-installed.apk
adb -s $S exec-out run-as com.sec.android.app.clockpackage \
  cat shared_prefs/utc_clock.xml > /tmp/opencode/clock-re/backup/utc_clock.xml

# 2. Replace the debug build with the original SDK 36 APK.
adb -s $S uninstall com.sec.android.app.clockpackage
adb -s $S install -r originalAPK/com.sec.android.app.clockpackage-1256027100.apk

# 3. Grant the runtime notification permission and launch.
adb -s $S shell pm grant com.sec.android.app.clockpackage \
  android.permission.POST_NOTIFICATIONS
adb -s $S shell am start -W \
  -n com.sec.android.app.clockpackage/com.sec.android.app.clockpackage.ClockPackage

# 4. Recreate the 20:17 UTC alarm through the app's exported SET_ALARM handler.
adb -s $S shell am start -a android.intent.action.SET_ALARM \
  -n com.sec.android.app.clockpackage/com.sec.android.app.clockpackage.alarm.ui.activity.AlarmCTSHandleActivity \
  --ei android.intent.extra.alarm.HOUR 20 \
  --ei android.intent.extra.alarm.MINUTES 17 \
  --ez android.intent.extra.alarm.SKIP_UI true
```

The device time zone is `Etc/GMT+0`, so the alarm's local 20:17 is 20:17 UTC.
The backed-up debug preference was:

```xml
<long name="alarm_epoch" value="1793996220000" />
```

i.e. the same 2026-11-06 20:17:00 UTC slot. The backup is retained in
`evidence/backup-utc_clock.xml`; the debug APK remains in
`reconstruction/app/build/outputs/apk/samsungclock/debug/app-samsungclock-debug.apk`
(installed copy has the same SHA-256).

## Limitations / open items

- The app is **not privileged** (`/data/app`, no `SYSTEM` flag). Features that
  require `priv-app`-only permissions, Samsung's preload allowlists, or
  Samsung-internal companion apps may degrade. The APK contains no
  `isSystemApp` / `isPrivilegedApp` / `isSignedWithPlatformKey` method
  references in its dex; alarm scheduling, ringing and the live icon were
  verified directly.
- Bixby, Samsung Health, Routines and Spotify countdown were not exercised.
  The world-clock weather tab was opened; its "Use current location" consent
  dialog was accepted during that smoke test, but the OS location app-ops
  remain `ignore`. This only changes the app's weather-consent state.
- The 20:17 alarm was scheduled but not observed ringing after recreation; the
  19:37 and 19:42 test alarms exercised the same trigger path.
- No reboot-persistence test was performed.
- The device's original system Clock APK was already absent from all checked
  system partitions; this is a user-app install, not `pm install-existing` and
  not a `/system/priv-app` restoration.
- Display timeout and stay-on settings changed for testing were reverted
  (`screen_off_timeout` deleted, `stay_on_while_plugged_in=0`).

## Rollback

The debug build can be restored:

```bash
adb -s 192.168.101.7:36595 uninstall com.sec.android.app.clockpackage
adb -s 192.168.101.7:36595 install -r \
  reconstruction/app/build/outputs/apk/samsungclock/debug/app-samsungclock-debug.apk
```

That restores the alarm icon but not the live launcher icon (debug signature).

## Evidence

- `screenshots/01-first-launch.png` — first launch, volume dialog
- `screenshots/02-alarm-2017-set.png` — 20:17 alarm on, "Alarm in 38 minutes"
- `screenshots/03-home-live-icon.png` — home screen with live Clock icon at 19:35
- `screenshots/04-live-icon-zoom.png` — icon crop: hour ~7:35, minute ~35
- `screenshots/05-final-alarm-list.png` — final state: 06:00 off, 20:17 on
- `screenshots/06-world-clock.png` — world clock tab
- `screenshots/07-stopwatch.png` — stopwatch tab, idle
- `screenshots/08-stopwatch-running.png` — stopwatch at 00:03.15
- `evidence/signature-certificates.txt` — APK vs `framework-res.apk` cert match
- `evidence/apk-hashes.txt` — all five APK hashes, match `originalAPK/MANIFEST.md`
- `evidence/installed-apk-hash.txt` — installed `base.apk` is byte-identical to the source APK
- `evidence/dumpsys-package-excerpt.txt` — version, flags, permissions, signing
- `evidence/dumpsys-alarm-excerpt.txt` — next alarm and `showIntent`
- `evidence/statusbar-alarm-icon.txt` — `alarm_clock ... visibleState=ICON`
- `evidence/logcat-live-icon.txt` — per-minute live-icon calls
- `evidence/logcat-alarm-fire.txt` — alarm service/player and wake-lock logs
- `evidence/logcat-timer-stopwatch.txt` — timer countdown/alert/dismiss and stopwatch logs
- `evidence/logcat-full.txt.gz` — full logcat buffer at 19:44 (timer/stopwatch excerpt separate)
- `evidence/backup-utc_clock.xml` — debug build's saved alarm preference

See `MANIFEST.md` for capture times and provenance.
