# Restore evidence manifest

Provenance for the screenshots and dumps in this directory.

- Device: Samsung `SM-S918B`, Android 16 (SDK 36), One UI, time zone `Etc/GMT+0`
- ADB target: `192.168.101.7:36595`
- Capture window: 2026-11-06 19:31–19:48 UTC
- `adb`: Android Debug Bridge 1.0.41, platform-tools 37.0.1
- `Pillow`: 13.0.0 (for the icon crop)
- `apksigner`: Android SDK build-tools 36.0.0

## Screenshots

All screenshots were captured with:

```bash
adb -s 192.168.101.7:36595 exec-out screencap -p > <file>
```

| File | Captured (UTC) | Content | SHA-256 |
| --- | --- | --- | --- |
| `screenshots/01-first-launch.png` | 19:31 | First launch of the original app, volume dialog | `1db943e967b26b5274b25096e1a6d8b89f8da158c6119b9b3b6e5fab2e0640da` |
| `screenshots/02-alarm-2017-set.png` | 19:39 | Alarm tab: 06:00 off, 20:17 on | `1ba0ad2075fa06bf90c500cd20347b4760379cbee4664ea588b41836f296f569` |
| `screenshots/03-home-live-icon.png` | 19:35 | Home screen, live Clock icon visible | `37de4f47e97e56f369f79e3705361bfcacd480073f8fdb28cbf9ab8ebca20223` |
| `screenshots/04-live-icon-zoom.png` | 19:35 | Crop of 03; hour ~7:35, minute ~35 | `25ebe5c5304678b386a234056d429fa80b2433a056a6c808b38f7c2f7de1e290` |
| `screenshots/05-final-alarm-list.png` | 19:44 | Final state: only 06:00 off and 20:17 on | `8c0bf75e230ec8a1127ae365d63da9db48afbfdfbc69b46c2330a49f6c884c71` |
| `screenshots/06-world-clock.png` | 19:39 | World clock tab | `df26e040a0829cd2babe8b3c9ba5fce2064419261b6fe69d8dca8febc89d63ec` |
| `screenshots/07-stopwatch.png` | 19:39 | Stopwatch tab, idle | `d8fbcbb3c1316aa7cc814002354efc79e2e3c20b3c1c7a0ceed50c36f4871bb3` |
| `screenshots/08-stopwatch-running.png` | 19:55 | Stopwatch running at 00:03.15 | `59f24d00b3ee6d0d1f1b927adac519d88d71a455cdbf81984fd0143b11459619` |

`04-live-icon-zoom.png` was produced from `03-home-live-icon.png` with:

```python
from PIL import Image
im = Image.open("03-home-live-icon.png")
# bright-icon bbox (135,2080)-(306,2358), padded by 20 px
im.crop((115, 2060, 326, 2378)).resize((640, 640), Image.LANCZOS).save("04-live-icon-zoom.png")
```

The crop bounds were located by scanning for the bright icon region; no other
editing was applied.

## Evidence files

| File | Source command | SHA-256 |
| --- | --- | --- |
| `evidence/apk-hashes.txt` | `sha256sum originalAPK/com.sec.android.app.clockpackage-*.apk` | `79ab253a535fc06d5be7174c4465d4865a570a7c53729e62804dadeb789ebd08` |
| `evidence/installed-apk-hash.txt` | `adb pull` of the installed `base.apk` followed by `sha256sum` on it and the original APK | `ec9e207e985ece041907f6d986a34ef91a2ecfda3b32fec25dca22f1b9948353` |
| `evidence/signature-certificates.txt` | `apksigner verify --print-certs` on the SDK 36 APK and on a pulled `/system/framework/framework-res.apk` | `f8f8fa322d2273248a41b248efa02373834a9b2a5bce512400cc4bf41a05f2e6` |
| `evidence/dumpsys-package-excerpt.txt` | package header, permission grants, signing facts from `adb shell dumpsys package com.sec.android.app.clockpackage` | `29ce3153b188a5e71014394f6d509d7bea9262f1f269f9bdd2f7bccbcb1b780b` |
| `evidence/dumpsys-alarm-excerpt.txt` | next alarm and Samsung Clock `AlarmClockInfo` from `adb shell dumpsys alarm` | `3ad284176999eb85aa85e76f9d424435c2c85dfed038571e681eb719e61b37b2` |
| `evidence/statusbar-alarm-icon.txt` | `adb shell dumpsys activity service com.android.systemui/.SystemUIService \| grep "slot='alarm_clock'.*visibleState=ICON"` | `802ca25ba495d73ccb25d3334a2703c4476d365fded7d0c2630282b149feb7a3` |
| `evidence/logcat-live-icon.txt` | `adb logcat -d -v threadtime \| grep -Ei 'LiveIcon\|LauncherActivityInfo\|AppIconSolution'` | `07b9916cf97b603338a10eee5ec79b6ff02ee4d23da7d1b1621f5df1f9903ff2` |
| `evidence/logcat-alarm-fire.txt` | `adb logcat -d -v threadtime \| grep -Ei 'AlarmPlayer\|AlarmService\|AlarmSecurityReceiver\|AlarmAlert\|AlarmItem\|AlarmAppSearch\|EXPLICIT_ALARM\|SCREEN_DIM_WAKE_LOCK\|ACTION_LOCAL_ALARM_ALERT_STOP\|NotificationService.*clockpackage'` | `c06ea80fbf1a436b41e9d2da8aa4f0295abb08d4fa74686c44ca32f749f95cfd` |
| `evidence/logcat-timer-stopwatch.txt` | `adb logcat -d -v threadtime \| grep -Ei 'TimerService\|TimerAlert\|TimerManager\|SET_TIMER\|DISMISS_TIMER\|Stopwatch\|StopWatch\|TimerDbRepo\|TimerCTS'` | `cfe442ece895ff2cd37b79563f524db576e3bd307a8b6a6eaa32c5af87a80d5b` |
| `evidence/logcat-full.txt.gz` | `adb logcat -d -v threadtime \| gzip -9` | `bef3370ab05e5e1d013e121cf615f2543d81db162981ffc32bca7011f3157477` |
| `evidence/backup-utc_clock.xml` | `adb exec-out run-as com.sec.android.app.clockpackage cat shared_prefs/utc_clock.xml` before uninstall | `9f930f57d3f3d3706beed7fb538d4f70bbc4904482b4738ff1ad15a8ec7dd107` |

The full logcat is included because the live-icon and alarm evidence spans the
19:31–19:48 window and may be useful for a later comparison. It was captured at
19:44, before the 19:53 timer/stopwatch run; `logcat-timer-stopwatch.txt`
covers that later test. The filtered files are the readable excerpts.

## Notes

- `Evidence/signature-certificates.txt` compares the APK signer to the device's
  `android` platform package. The digest match is the basis for the live-icon
  success; the full framework-res APK is not retained (it is a device system
  file and was only used for the certificate comparison).
- Screenshot 01 was taken while the first-run volume dialog was open; the app
  was launched and running at that point.
- Screenshot 03 is on the home screen (app drawer page) with the live Clock
  icon. The icon was updated by One UI Home at 19:35; the logcat file records the
  per-minute call at 19:35 and 19:36.
- The 19:37 and 19:42 test alarms are not present in the final app state; they
  were deleted after verification.
