# Reproduction notes

These are the commands and tool identities used to produce `REPORT.md`.
Nothing here executes the APKs or contacts a device.

## Inputs

```bash
cd /home/nerio/code/minervarr/clockSamsungReversed/originalAPK
sha256sum com.sec.android.app.clockpackage-*.apk
```

Expected hashes (from `MANIFEST.md`):

```
adc17dc0042c01cd279e9b81bf69e535c589655fbb626b9b41bbd0daf7e334f4  com.sec.android.app.clockpackage-1221512100.apk
a6f91705d8354eefc847c47563ed7e2a392b00036c119db53f8bfb0c922d1234  com.sec.android.app.clockpackage-1233038100.apk
e10ac5912d7424f253cd59a6c4b0d19b32cb85969a41d2bc82355e395f6824f2  com.sec.android.app.clockpackage-1241010100.apk
5d27dbe24dd99943dd6fdae2ccc803fe37ae00cfa78a5a93897744e3388b7852  com.sec.android.app.clockpackage-1256027100.apk
cba916854df8c8ab262b11e916dccde170e127bcde7c12119cdc61d24d0cb977  com.sec.android.app.clockpackage-1260523100.apk
```

## Tool identities

```
REA                    (MCP server, `rea` namespace)
apktool                3.0.3
JADX                   1.5.6
JDK                    21 (used for JADX CLI; $JAVA_HOME)
```

The local environment used:

```bash
export JAVA_HOME=/home/nerio/code/thirdparty/REA_prjecs/gshock/GSHOCK_DECOMP/work/tools/jdk21
export REA_APKTOOL_COMMAND=/home/nerio/code/thirdparty/REA_prjecs/gshock/GSHOCK_DECOMP/work/tools/apktool
export REA_JADX_MCP_JAR=/home/nerio/code/thirdparty/REA_prjecs/gshock/GSHOCK_DECOMP/work/tools/jadx-headless-mcp-0.7.1-all.jar
JADX=/home/nerio/code/thirdparty/REA_prjecs/gshock/GSHOCK_DECOMP/work/tools/jadx/bin/jadx
```

## 1. Manifest and resource decode

REA equivalent: `decode_android_resources({path, include_strings:false})`.
The returned `normalized_result.manifest` was written to
`analysis/manifests/sdkNN.xml` (one file per SDK).

Direct apktool equivalent:

```bash
mkdir -p /tmp/opencode/clocksamsung/apk33
$REA_APKTOOL_COMMAND d -f -o /tmp/opencode/clocksamsung/apk33 \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk
```

Repeat with `apk34` … `apk37` and the corresponding APK/version code.

The manifests in `analysis/manifests/` are the apktool-decoded
`AndroidManifest.xml` files. The `versionName`, `versionCode`, `minSdkVersion`
and `targetSdkVersion` values used in the report came from apktool's
`apktool.yml` metadata (via the REA decode) and match the manifest
`android:compileSdkVersion` attributes.

## 2. Class/method inspection

REA calls used for the retained evidence:

```javascript
// example: SDK 33 live icon loader
await tools.rea.inspect_android_class({
  path: "/abs/path/com.sec.android.app.clockpackage-1221512100.apk",
  class_name: "com.sec.android.app.clockpackage.LiveIconLoader"
});

await tools.rea.inspect_android_method({
  path: "...-1221512100.apk",
  class_name: "com.sec.android.app.clockpackage.LiveIconLoader",
  method_name: "getLiveIcon",
  overload_index: 0
});

await tools.rea.trace_android_references({
  path: "...-1221512100.apk",
  class_name: "com.sec.android.app.clockpackage.LiveIconLoader"
});
```

The same pattern was used for:

- `com.sec.android.app.clockpackage.common.util.k` (`f`)
- `j6.e` (`h`) on SDK 33
- `com.sec.android.app.clockpackage.common.util.v` (`m`, `x`)
- `com.sec.android.app.clockpackage.alarm.repo.AlarmManagerUtil`
  (`enableNextAlert`) on SDK 37
- `com.sec.android.app.clockpackage.common.util.LiveIconUtil` (`getLiveIcon`)
  on SDK 37
- `com.sec.android.app.clockpackage.LiveIconLoader` (`getLiveIcon`) on SDK 37
- `com.sec.android.app.clockpackage.alarm.receiver.AlarmReceiver` (`onReceive`)
  on SDK 33

## 3. JADX single-class decompilation

The files under `analysis/decompiled/` were produced with:

```bash
$JADX -r \
  --single-class com.sec.android.app.clockpackage.alarm.repo.AlarmManagerUtil \
  --single-class-output analysis/decompiled/AlarmManagerUtil-sdk37.java \
  originalAPK/com.sec.android.app.clockpackage-1260523100.apk
```

Other retained classes:

```bash
# SDK 33
$JADX -r --single-class com.sec.android.app.clockpackage.LiveIconLoader \
  --single-class-output analysis/decompiled/LiveIconLoader-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

$JADX -r --single-class com.sec.android.app.clockpackage.common.util.k \
  --single-class-output analysis/decompiled/LiveIconUtil-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

$JADX -r --single-class j6.e \
  --single-class-output analysis/decompiled/AlarmManagerUtil-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

$JADX -r --single-class com.sec.android.app.clockpackage.common.util.v \
  --single-class-output analysis/decompiled/PermissionUtils-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

$JADX -r --single-class com.sec.android.app.clockpackage.alarm.receiver.AlarmReceiver \
  --single-class-output analysis/decompiled/AlarmReceiver-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

$JADX -r --single-class com.sec.android.app.clockpackage.alarm.receiver.AlarmSecurityReceiver \
  --single-class-output analysis/decompiled/AlarmSecurityReceiver-sdk33.java \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

# SDK 37
$JADX -r --single-class com.sec.android.app.clockpackage.LiveIconLoader \
  --single-class-output analysis/decompiled/LiveIconLoader-sdk37.java \
  originalAPK/com.sec.android.app.clockpackage-1260523100.apk

$JADX -r --single-class com.sec.android.app.clockpackage.common.util.LiveIconUtil \
  --single-class-output analysis/decompiled/LiveIconUtil-sdk37.java \
  originalAPK/com.sec.android.app.clockpackage-1260523100.apk
```

These are decompiler output, not original source. Obfuscated class names may be
aliases (for example, `j6.e` is the JADX name of the SDK 33
`AlarmManagerUtil`).

## 4. Searching the whole APK (apktool smali)

apktool full decode is useful for "which class calls X" questions:

```bash
$REA_APKTOOL_COMMAND d -f -o /tmp/opencode/clocksamsung/apk33 \
  originalAPK/com.sec.android.app.clockpackage-1221512100.apk

grep -rl 'setAlarmClock' /tmp/opencode/clocksamsung/apk33/smali*
grep -rl 'canScheduleExactAlarms' /tmp/opencode/clocksamsung/apk33/smali*
grep -rl 'LiveIconLoader' /tmp/opencode/clocksamsung/apk33/smali*
grep -rl 'REQUEST_SCHEDULE_EXACT_ALARM' /tmp/opencode/clocksamsung/apk33/smali*
```

These searches produced the per-version call-site lists in the report.

## 5. Live-icon reconstruction

The figure `analysis/live-icon-1010.png` was composed from the SDK 33
`mipmap-xxhdpi` layers:

```
clock_adaptive_bg_default.png
clock_adaptive_dial_default.png
clock_adaptive_hour_default.png
clock_adaptive_min_default.png
```

using the same angles as the decompiled code:

```python
from PIL import Image

base = "apk33/res/mipmap-xxhdpi/"
bg = Image.open(base + "clock_adaptive_bg_default.png").convert("RGBA")
dial = Image.open(base + "clock_adaptive_dial_default.png").convert("RGBA")
hour = Image.open(base + "clock_adaptive_hour_default.png").convert("RGBA")
minute = Image.open(base + "clock_adaptive_min_default.png").convert("RGBA")

def rot(im, deg):
    return im.rotate(-deg, resample=Image.BICUBIC,
                     center=(im.width / 2, im.height / 2))

h = rot(hour, 10 * 30 + 0.5 * 10)   # 10:10
m = rot(minute, 10 * 6)

out = Image.alpha_composite(bg, Image.alpha_composite(dial, Image.alpha_composite(h, m)))
out.save("analysis/live-icon-1010.png")
```

PIL rotates counter-clockwise for positive angles; Android's
`Matrix.setRotate()` rotates clockwise in screen coordinates, hence the
negative sign in `rot()`.

## 6. Signature inspection

REA equivalent: `inspect_apk_signature({path, detail:"summary"})`.
Observed signer certificate SHA-256 for both SDK 33 and SDK 37:

```
34df0e7a9f1cf1892e45c056b4973cd81ccf148a4050d11aea4ac5a65f900a42
```

SDK 33: v1 + v2. SDK 37: v1 + v2 + v3. This is identity/integrity
inspection only; it does not verify authenticity or prove the platform key.

## 7. Cleanup / retention

The decoded trees under `/tmp/opencode/clocksamsung/` are scratch data and can
be regenerated. The retained analysis artifacts are those listed in
`REPORT.md` §7.2. The original APKs are untouched.
