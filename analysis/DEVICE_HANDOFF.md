# Handoff / decision state — Samsung Clock replacement

Date: 2026-11-06 (device time ~19:00 UTC)
Device: Samsung `SM-S918B`, Android 16 (API 36), One UI.
ADB target used for testing: `192.168.101.7:36595`.

This is the "stop and rethink" snapshot. It records what was proven, what is
currently installed on the phone, and the remaining choices.

> **Update 2026-11-06 19:45 UTC — Option B executed.** The original Samsung
> Clock 12.5.60.27 (SDK 36) is installed as a **user app** in `/data/app`.
> Its platform signature passes One UI's live-icon gate: the live launcher
> icon, the status-bar alarm icon, and the alarm path were verified on the
> device. The 20:17 UTC alarm was recreated. Full evidence:
> [`device/restore/README.md`](device/restore/README.md).

---

## 1. Proven root causes

### Alarm icon

One UI SystemUI only shows `alarm_clock` if the
`AlarmClockInfo.showIntent` creator package is one of:

- `com.sec.android.app.clockpackage`
- `com.google.android.deskclock`

`PhoneStatusBarPolicyExt` filters `AlarmManager.getNextAlarmClocks(-2)` by
`showIntent.getCreatorPackage()` and calls `setIconVisibility("alarm_clock",
...)`. A normal package (`com.example.utcclock`) is hidden even though
`setAlarmClock()` succeeds and the alarm is in `dumpsys alarm`.

Decompiled evidence:

- `analysis/device/PhoneStatusBarPolicyExt.java`
- `analysis/device/DEVICE_DEBUG.md` §2

### Live launcher icon

One UI Home (HoneySpace) has a two-level gate:

1. `LiveIconManager.Type.PACKAGE_CLOCK` /
   `PACKAGE_CALENDAR` only attach a `LiveIconSupplier`.
2. The framework `android.content.om.appicon.LiveIconUtils.supportLiveIcon()`
   additionally requires `ApplicationInfo.isSignedWithPlatformKey()`:

```java
sLiveIconAllowed = ["com.sec.android.app.clockpackage",
                    "com.samsung.android.calendar", ...];

supportLiveIcon(app) = sLiveIconAllowed.contains(app.packageName)
                    && app.isSignedWithPlatformKey();
```

A debug-signed APK cannot pass the signature check. The launcher still runs
its per-minute `LiveIconSupplier` update, but the framework returns the static
launcher icon; our `LiveIconLoader` is never called.

Decompiled evidence:

- `analysis/device/LiveIconManager.java`
- `analysis/device/LiveIconSupplier.java`
- `analysis/device/LiveIconUtils.java`
- `analysis/device/DEVICE_DEBUG.md` §3 and §6

Reconstruction-specific constraint and options (why our app's icon still does
not update on stock One UI Home, and the root/widget/shortcut alternatives):
[`LIVE_ICON_RECONSTRUCTION.md`](LIVE_ICON_RECONSTRUCTION.md).

## 2. What was tested on the phone

A second flavor was built with:

```groovy
applicationId "com.sec.android.app.clockpackage"
```

and a `com.sec.android.app.clockpackage.LiveIconLoader` compatibility shim.
Because the original Samsung Clock package was already removed, it installed
successfully as a normal debug-signed app.

Results:

- **Alarm icon: works.**
  - `showIntent=PendingIntentRecord{... com.sec.android.app.clockpackage
    startActivity}`
  - `StatusBarIconView(slot='alarm_clock' ... visibleState=ICON)`
  - Screenshot: `reconstruction/docs/on-device-alarm-icon.png`
- **Live launcher icon: still static `12:00`.**
  - One UI Home logged `HoneySpace.LiveIconSupplier: time tick - 118, CLOCK`
    and `updateIcon`, but the `LiveIconLoader` shim was never called.
  - Reason: platform-signature gate above.

## 3. Current device state

As of 2026-11-06 19:45 UTC (restored state; §2 retains the earlier
debug-build testing history):

| Item | State |
| --- | --- |
| `com.sec.android.app.clockpackage` | **Installed — original Samsung Clock 12.5.60.27 (SDK 36), platform-signed user app** |
| `com.example.utcclock` (`UTC Clock`) | **Not installed** — no longer present |
| Original Samsung Clock | Restored as a `/data/app` user install; not `priv-app`; no system APK remains |
| Alarm in `Clock` | **20:17 UTC, Fri 6 Nov** (recreated after restore) |
| The old 22:38 alarm | Gone with the uninstalled `com.example.utcclock` package |
| Next system alarm | `com.sec.android.app.clockpackage` at 2026-11-06 20:17 UTC |
| Alarm icon | **Visible** — `alarm_clock ... visibleState=ICON` verified |
| Launcher icon | **Live** — One UI Home calls `LiveIconUtil.getLiveIcon` once per minute; verified at 19:35 |
| Label | `Clock` |

The standard `UTC Clock` package was not uninstalled by this debugging session;
it is simply no longer installed on the device. The debug build and its stored
alarm preference were backed up before the restore; see
[`device/restore/README.md`](device/restore/README.md).

## 4. Options to decide later

> **Option B was selected and executed on 2026-11-06.** The notes below are the
> decision record; results are in [`device/restore/README.md`](device/restore/README.md).

### A. Keep the same-package app

- Native alarm icon: **works**.
- Live launcher icon: **impossible** without platform signature.
- Live time: use the home-screen widget (`Add live clock widget` button).
- Android will treat this app as the Clock package for the icon check; it is
  not privileged and lacks Samsung's hidden APIs.

### B. Restore Samsung's platform-signed Clock

- Samsung's APK is platform-signed, so it should pass both allowlists and show
  the live icon; the alarm icon also works.
- It is Samsung Clock, not this app. On this device the time zone is already
  UTC (`Etc/GMT+0`), so its clock displays UTC.
- Restore path (not tested yet):

```bash
adb uninstall com.sec.android.app.clockpackage
adb install -r originalAPK/com.sec.android.app.clockpackage-1256027100.apk
```

Use the SDK 36 APK for Android 16. If the package manager still treats the
original as a removed system app, the install may fail and OTA/root restoration
would be needed. Keep the original APK; do not delete it.

### C. Root / LSPosed hook

- Hook `LiveIconUtils.supportLiveIcon()` or `isSignedWithPlatformKey()` so our
  package passes.
- No `su`, Magisk, LSPosed, or Shizuku is currently visible over ADB.
- This is a system modification, not a normal app solution.

### D. Custom launcher / ROM

- A launcher that implements a generic live-icon contract, or AOSP SystemUI.
- Not stock One UI.

## 5. Static icon question

The launcher icon cannot update on One UI without platform signature. Options:

- keep the current `12:00 UTC` icon as a static clock logo;
- replace it with a neutral clock icon (no specific time) so it does not look
  stale;
- rely on the widget for live time.

Not decided at the time. **Moot after the restore:** the original live launcher
icon is working; see §8.

## 6. Relevant files

```
analysis/device/DEVICE_DEBUG.md          # full device evidence
analysis/device/PhoneStatusBarPolicyExt.java
analysis/device/LiveIconSupplier.java
analysis/device/LiveIconManager.java
analysis/device/LiveIconUtils.java
analysis/device/AlarmCTSHandleActivity37.java

analysis/REPORT.md                       # original APK analysis + §8 follow-up
analysis/device/restore/README.md        # restore outcome, commands, evidence
analysis/device/restore/MANIFEST.md      # screenshot/log provenance and hashes
reconstruction/README.md                 # build, flavors, limitations
reconstruction/app/build/outputs/apk/standard/debug/app-standard-debug.apk
reconstruction/app/build/outputs/apk/samsungclock/debug/app-samsungclock-debug.apk
originalAPK/com.sec.android.app.clockpackage-1256027100.apk   # SDK 36 restore APK
```

## 7. Open questions for the next chat

> **Answered 2026-11-06:** 1 = restore Samsung's platform-signed Clock (B);
> 5 = tested successfully. The live launcher icon and alarm icon both work.
> 2 was handled by recreating the 20:17 UTC alarm in the restored app (the
> debug build's stored epoch was `1793996220000`); 3 and 4 are moot now that
> the live icon works.

1. Keep our same-package app (alarm icon, no live icon), or restore Samsung's
   platform-signed Clock (live icon, Samsung app)?
2. Re-set the 22:38 alarm in the current `Clock` app?
3. Change the static launcher icon to a neutral clock, or keep `12:00`?
4. Is a widget acceptable as the live time surface, or is the launcher icon a
   hard requirement (which forces B/C/D)?
5. If B: test installing the SDK 36 Samsung APK after uninstalling ours, and
   verify the live icon and alarm icon.

---

## 8. Restore executed (2026-11-06 19:31–19:48 UTC)

The SDK 36 APK was installed after uninstalling the debug build:

```bash
adb uninstall com.sec.android.app.clockpackage
adb install -r originalAPK/com.sec.android.app.clockpackage-1256027100.apk
```

Key facts:

- APK signer cert SHA-256 `34df0e7a…a42` equals the device's
  `/system/framework/framework-res.apk` cert (platform key). This is why the
  live icon works: `LiveIconUtils.supportLiveIcon()` requires the package
  allowlist **and** `isSignedWithPlatformKey()`. A debug/re-signed build cannot
  pass the second check.
- Installed package is `versionCode 1256027100`, `versionName 12.5.60.27`,
  `minSdk`/`targetSdk` 36, in `/data/app` with
  `flags=[ HAS_CODE ALLOW_CLEAR_USER_DATA ]` — a user app, not privileged.
- `hiddenApiEnforcementPolicy=0`. `USE_EXACT_ALARM`, `SCHEDULE_EXACT_ALARM`,
  `START_ACTIVITIES_FROM_BACKGROUND`, FGS permissions and
  `POST_NOTIFICATIONS` are granted.
- Live icon: One UI Home calls `LiveIconUtil.getLiveIcon` every minute;
  verified visually at 19:35 and in logcat.
- Alarm icon: `alarm_clock ... visibleState=ICON` while the 20:17 UTC alarm was
  set; `showIntent` creator package is `com.sec.android.app.clockpackage`.
- Test alarm at 19:37 fired (`AlarmService`, `AlarmPlayer`, notification).
  Test alarm at 19:42 started `AlarmAlertActivity` with `ACQUIRE_CAUSES_WAKEUP`
  on a locked/dimmed screen. Both test alarms were deleted.
- Timer and stopwatch run-tested: a 5 s `SET_TIMER` counted down, alerted and
  was dismissed; the stopwatch ran to 3.15 s, then stopped and reset.
- The 20:17 UTC alarm was recreated and is the next alarm. It was not waited
  for after recreation; the two test alarms exercised the same path.

Limitations: the app is not a `priv-app` install; Samsung integrations that
need priv-app-only permissions or companion apps were not tested. No reboot
test. Full details, commands, screenshots and logs:
[`device/restore/README.md`](device/restore/README.md).
