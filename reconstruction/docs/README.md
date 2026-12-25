# Screenshot provenance

Captured from a headless Android 17 (API 37) emulator (`utcclock_test`,
`google_apis_ps16k`, x86_64) on 2026-11-06 with:

```bash
adb exec-out screencap -p > docs/<name>.png
```

- `main.png` — app UI; in-app clock is UTC, emulator status-bar clock is local.
- `statusbar-alarm.png` — top 140 px of `alarm-notification.png`, 2× nearest
  resize, showing the system `alarm_clock` icon next to the status-bar clock.
- `alarm-notification.png` — alarm firing while the device is unlocked: the
  foreground notification and the alarm activity are both visible.
- `alarm-fullscreen.png` — alarm firing with the screen off: the full-screen
  notification woke the device and launched the alarm activity.
- `on-device-alarm-icon.png` — real SM-S918B, `com.sec.android.app.clockpackage`
  flavor; the status bar shows the system `alarm_clock` icon while the alarm is
  set. `on-device-alarm-icon-statusbar.png` is the 2× crop.
- The home-screen `Clock` icon still shows `12:00` on the same device: One UI
  Home's live-icon path requires the platform signature
  (`LiveIconUtils.supportLiveIcon`), which a debug-signed build does not have.
  See `../../analysis/device/DEVICE_DEBUG.md`.

The screenshots correspond to the debug build produced from this
`reconstruction/` tree after the verification steps described in
`README.md`.
