# Samsung Clock APK provenance

Downloaded: 2026-11-06
Package: `com.sec.android.app.clockpackage`
Product: Clock
Device profile: `SM-S918B`
Tool: Galaxy Apps Downloader 1.0.0 (`galaxyapps` Python CLI)
Staging copies: `/tmp/opencode/gad-clock-dl/` (hashes below match both locations)

## Command

```bash
uv run galaxyapps download Clock -m SM-S918B --all-versions -y \
  -o /tmp/opencode/gad-clock-dl --json
```

## Samsung API

Endpoint: `https://vas.samsungapps.com/stub/stubDownload.as`

```text
appId=com.sec.android.app.clockpackage
deviceId=SM-S918B
mcc=425
mnc=01
csc=ILO
pd=0
systemId=1608665720954
callerId=com.sec.android.app.samsungapps
abiType=64
extuk=0191d6627f38685f
```

SDK levels `19`–`37` were scanned; distinct builds were served for SDK `33`–`37`.
Download URLs from Samsung are time-limited and are intentionally not stored here.

## Files

| SDK | Version | Version code | Bytes | SHA-256 |
| --- | --- | --- | --- | --- |
| 33 | 12.2.15.12 | 1221512100 | 29243750 | `adc17dc0042c01cd279e9b81bf69e535c589655fbb626b9b41bbd0daf7e334f4` |
| 34 | 12.3.30.38 | 1233038100 | 33081954 | `a6f91705d8354eefc847c47563ed7e2a392b00036c119db53f8bfb0c922d1234` |
| 35 | 12.4.10.10 | 1241010100 | 37661676 | `e10ac5912d7424f253cd59a6c4b0d19b32cb85969a41d2bc82355e395f6824f2` |
| 36 | 12.5.60.27 | 1256027100 | 60401347 | `5d27dbe24dd99943dd6fdae2ccc803fe37ae00cfa78a5a93897744e3388b7852` |
| 37 | 12.6.05.23 | 1260523100 | 61694089 | `cba916854df8c8ab262b11e916dccde170e127bcde7c12119cdc61d24d0cb977` |

Filenames follow `package-versionCode.apk`. Verify with:

```bash
sha256sum -c <<'EOF'
adc17dc0042c01cd279e9b81bf69e535c589655fbb626b9b41bbd0daf7e334f4  com.sec.android.app.clockpackage-1221512100.apk
a6f91705d8354eefc847c47563ed7e2a392b00036c119db53f8bfb0c922d1234  com.sec.android.app.clockpackage-1233038100.apk
e10ac5912d7424f253cd59a6c4b0d19b32cb85969a41d2bc82355e395f6824f2  com.sec.android.app.clockpackage-1241010100.apk
5d27dbe24dd99943dd6fdae2ccc803fe37ae00cfa78a5a93897744e3388b7852  com.sec.android.app.clockpackage-1256027100.apk
cba916854df8c8ab262b11e916dccde170e127bcde7c12119cdc61d24d0cb977  com.sec.android.app.clockpackage-1260523100.apk
EOF
```
