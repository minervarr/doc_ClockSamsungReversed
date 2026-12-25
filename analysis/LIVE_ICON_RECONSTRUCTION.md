# Realtime launcher icon for the reconstruction — constraint and options

Date: 2026-11-06
Device: Samsung `SM-S918B`, Android 16 (SDK 36), One UI Home (HoneySpace)
App: `reconstruction/` — UTC Clock

- standard flavor: `com.example.utcclock`
- samsungclock flavor: `com.sec.android.app.clockpackage`

This note records why the app we are developing cannot update its launcher icon
in real time on stock One UI Home, and what the realistic options are. It is a
decision record for a later discussion; nothing here is implemented beyond the
existing `LiveIconLoader` classes.

## Question

Can our app update its **launcher icon** every minute on stock One UI Home,
like Samsung's Clock does?

## Answer

**Not with our debug signature.** The per-minute callback is never invoked for
our package. The drawing/update code is not the blocker; the launcher and
framework gates are.

The official Samsung Clock works because it is **platform-signed**. We proved
that today: the launcher calls `LiveIconUtil.getLiveIcon` every minute for
`com.sec.android.app.clockpackage`, and the icon hands follow the time.

## The two gates

### 1. One UI Home only attaches live icons to two packages

`LiveIconManager.Type` hardcodes:

```java
public static final String PACKAGE_CALENDAR = "com.samsung.android.calendar";
public static final String PACKAGE_CLOCK = "com.sec.android.app.clockpackage";
```

`LiveIconSupplier.attach()` only attaches a `LiveIconSupplier` when
`isAttachable(component)` is true, and the type lookup returns non-null only for
those two package names. Therefore:

- `com.example.utcclock` (standard flavor): the launcher never attaches a live
  icon supplier at all.
- `com.sec.android.app.clockpackage` (samsungclock flavor): the launcher does
  attach the supplier and ticks every minute, but the second gate still applies.

### 2. The framework requires the platform signature

`android.content.om.appicon.LiveIconUtils` (decompiled on the device):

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

Our debug-signed APK fails `isSignedWithPlatformKey()`. Even the
`samsungclock` flavor, which passes the package-name check, fails the signature
check. The launcher's tick runs, but the framework returns the static mipmap;
our `LiveIconLoader` is never called.

The retained decompilation is `analysis/device/LiveIconUtils.java`; the
launcher gate is in `analysis/device/LiveIconSupplier.java` and
`analysis/device/LiveIconManager.java`.

## Evidence

Official Samsung Clock 12.5.60.27 (platform-signed, installed today):

```text
I/LauncherActivityInfo: Trying to load live icon for com.sec.android.app.clockpackage
I/LiveIconUtil: getLiveIcon was called in ClockPackage
I/LiveIconUtil: getLiveIcon res = com.sec.android.app.clockpackage
I/HoneySpace.LiveIconSupplier: time tick - 120, CLOCK, 19:35 - 19:34
I/HoneySpace.LiveIconSupplier: updateIcon - 120, CLOCK, true - 19:35
```

Our earlier same-package debug build (`analysis/DEVICE_HANDOFF.md` §6):

```text
I/HoneySpace.LiveIconSupplier: time tick - 118, CLOCK, 18:59 - ...
I/HoneySpace.LiveIconSupplier: updateIcon - 118, CLOCK, true - 18:59, ...
```

…but the `com.sec.android.app.clockpackage.LiveIconLoader` shim was never
called, and the icon stayed static. The standard package never gets a supplier
at all.

## Options

| Option | Real app icon? | Requires | Status |
| --- | --- | --- | --- |
| Keep official Samsung Clock | Yes | nothing | Installed; live icon verified |
| Sign our APK with the platform key | Yes | Samsung private key | Impossible; key not available |
| Root/LSPosed, samsungclock flavor | Yes | root + uninstall official Clock | Not available; unrooted |
| Root/LSPosed, standard package | Yes | root + hook launcher + framework | Not available; two hooks |
| Custom launcher/ROM | Yes, in that launcher | a custom launcher | Not implemented |
| 1×1 icon-style widget | No (visual substitute) | nothing | Recommended non-root option |
| Pinned dynamic shortcut | No (visual substitute) | nothing | Experimental, launcher-dependent |
| Activity-alias icon swapping | Nominal app icon | per-minute background trigger | Hack; not recommended |
| Theme overlay for official Clock | No (Samsung app icon) | Samsung theme support | Out of scope for our app icon |

### A. Keep the official Samsung Clock

- Already installed; live icon, alarm icon and alarm path verified.
- Not our app: the UI, package and label are Samsung's.
- The 20:17 UTC alarm is currently in this app.

### B. Root / LSPosed

This is the only way to make One UI Home call **our** loader for a real app
icon. Two variants:

1. **samsungclock flavor + one framework hook**
   - Uninstall official Samsung Clock (same package, different signature).
   - Install our `com.sec.android.app.clockpackage` build.
   - Hook `LiveIconUtils.supportLiveIcon()` (or its
     `isSignedWithPlatformKey()` result) so our package passes the framework
     gate. The launcher gate already passes because the package name matches.
   - Our `LiveIconLoader` must keep the expected
     `getLiveIcon(Context, int, Resources)` entry point; it does.
2. **standard `com.example.utcclock` + two hooks**
   - Hook One UI Home's `LiveIconManager`/`LiveIconSupplier` package check so a
     supplier is attached for our package.
   - Hook `LiveIconUtils.supportLiveIcon()` so the framework returns our
     loader instead of the static icon.
   - More invasive and launcher-version-specific.

The device currently has no `su`, Magisk, LSPosed or Shizuku. Rooting a retail
`SM-S918B` is a system modification with Knox/banking/warranty consequences; it
is not an app-level change and must be an explicit decision, not a default.

### C. Custom launcher / ROM

A launcher we control can render a live icon for any package. That gives a real
per-minute icon, but only inside that launcher; it is not stock One UI Home.
A ROM/framework patch could add our package to the allowlist and bypass the
signature check, with the same system-modification caveats as root.

### D. Platform signing

The official APK's certificate is public, but the private key is not on the
device and is not extractable from a production phone. We cannot sign our build
with Samsung's platform key. Re-signing the official APK after patching would
destroy the very signature that makes the live icon work.

### E. Non-root visual substitutes

These do not change the app-drawer icon, but they can put a live clock on the
home screen:

- **1×1 icon-style widget** — recommended. `TextClock` or a small custom
  `RemoteViews` clock updates itself; the user can place it where the app icon
  would be. Our app already has a widget; a 1×1 variant is a small addition.
- **Pinned dynamic shortcut** — a `ShortcutManager` shortcut with an icon
  updated every minute. It is still a shortcut, and One UI Home may or may not
  refresh the icon promptly. Unverified.
- **Activity-alias icon swapping** — ship many pre-rendered icons and toggle an
  enabled alias each minute with `PackageManager.setComponentEnabledSetting`.
  It needs a per-minute background trigger, can be throttled by Doze, and One
  UI Home may cache the old icon or reset the icon position. This is a hack;
  not recommended without a prototype proving it works on this launcher build.

### F. Theme overlay for the official Clock

Samsung's `LiveIconUtil` can load `clock_bg`, `clock_hour_hand` and
`clock_minute_hand` from the Samsung theme package named by
`Settings.System.current_sec_appicon_theme_package`. A theme/overlay could
change how Samsung's live clock icon looks, but the icon still belongs to
Samsung's Clock package, not our app. It does not solve "our app's icon".

## Current device state

As of 2026-11-06 ~19:58 UTC:

- `com.sec.android.app.clockpackage` is the original Samsung Clock 12.5.60.27
  (SDK 36), platform-signed user app. Live icon and alarm icon work; 20:17 UTC
  alarm is set.
- Our reconstruction is **not installed** right now.
- The `standard` flavor (`com.example.utcclock`) can be installed alongside
  Samsung Clock without conflict.
- The `samsungclock` flavor cannot coexist with Samsung Clock (same package,
  different signature).

See `analysis/device/restore/README.md` for the official-app restore evidence,
and `analysis/DEVICE_HANDOFF.md` for the full decision state.

## Decision

Pending. The user will discuss which direction to take: keep the official live
icon, install our standard flavor alongside it, build the 1×1 widget, or pursue
root/LSPosed for the actual app icon.
