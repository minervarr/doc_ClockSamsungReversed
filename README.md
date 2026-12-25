> **SPLIT LAYOUT (2026-12-25).** This project was split into three sibling repositories:
> `src-samsung-clock-reversed` (the Gradle/Android reconstruction "UTC Clock"), `doc-samsung-clock-reversed`
> (this one: study, evidence, manual) and `test-samsung-clock-reversed` (smoke checks and the ctest that
> builds the reconstruction). Old path -> new path:
>
> | old (single repo) | new |
> |---|---|
> | `analysis/`, `originalAPK/MANIFEST.md`, `docs/manual/`, `README.md` | `doc-samsung-clock-reversed/` (same relative path) |
> | `reconstruction/README.md`, `reconstruction/docs/` | `doc-samsung-clock-reversed/reconstruction/` (same relative path) |
> | `reconstruction/` (app, gradle, tools, gradlew) | `src-samsung-clock-reversed/reconstruction/` |
>
> The rest of this text keeps the old paths (historical). Where it says "its own README" read
> `reconstruction/README.md` in this repository.

# clockSamsungReversed

A static reverse-engineering study of Samsung's Clock app
(`com.sec.android.app.clockpackage`, five releases for Android 13 to 17) and a
small clean-room reconstruction of its observable behavior.

- `analysis/` - the study: `REPORT.md` (findings), `REPRODUCE.md` (tools and
  commands), `DEVICE_HANDOFF.md` and `LIVE_ICON_RECONSTRUCTION.md` (device
  follow-up and options), decoded manifests, and device notes.
- `reconstruction/` - "UTC Clock", a Gradle/Android project (UTC clock,
  `AlarmManager.setAlarmClock()` alarm, widget, JNI helper) written from the
  behavior described in the report; see its own README.
- `originalAPK/` - provenance (`MANIFEST.md`) of the five downloaded APKs. The
  APK files are ignored by git and are Samsung's property.
- Main findings: the launcher live icon is a contract honored only for two
  hardcoded Samsung packages and needs the platform signature; the status-bar
  alarm icon comes from the public `setAlarmClock()` API but One UI shows it
  only for Samsung and Google clock packages; alarms need no permanent service.
- Manual (APA, LaTeX): `docs/manual/` - method and findings, no vendor code.
- Not built here: the Gradle project needs an Android SDK (`local.properties`).
