## Offline build (local Maven)

This project builds **offline** by resolving Gradle plugins and dependencies only from:

```text
D:\LSH_ROOT\maven-repo
```

Remote repositories (`google()`, `mavenCentral()`, `gradlePluginPortal()`, JitPack) are **disabled** unless you pass `-PpopulateLocalMaven`.

Configured in:

| File | Role |
|------|------|
| `settings.gradle` | Local Maven only; remotes gated by `-PpopulateLocalMaven` |
| `gradle.properties` | Uses system `JAVA_HOME` (no hardcoded JDK path) |
| `build.gradle` | `populateLocalMaven` task (resolves classpaths + mirrors cache) |
| `scripts/*.ps1` | Populate / sync / KMP filename fixup helpers |

---

### Prerequisites

1. **JDK** — set system `JAVA_HOME` (Android Studio JBR is fine).
2. **Android SDK** — `local.properties` must contain `sdk.dir=...` (not part of Maven).
3. **Gradle wrapper** — `gradle-9.4.1` must already be in the Gradle user-home wrapper cache (download once while online).
4. **Local Maven path** — `D:\LSH_ROOT\maven-repo` (create if missing).

---

### 1) One-time populate (needs network)

`D:\LSH_ROOT\maven-repo` must contain **direct deps, transitive deps, parent POMs, plugins, and AGP build tools** (e.g. `aapt2`).

```powershell
.\scripts\populate-local-maven.ps1
```

What it does:

1. Runs Gradle with `-PpopulateLocalMaven` so remotes are temporarily enabled.
2. Resolves app / videocache dependency graphs (pulls artifacts into `~\.gradle\caches`).
3. Mirrors the **entire** Gradle module cache (`caches\modules-2\files-2.1`) into `D:\LSH_ROOT\maven-repo`.
4. Runs KMP/AndroidX URL fixup (see below).

Manual equivalent:

```powershell
.\gradlew.bat :app:dependencies :videocache:dependencies populateLocalMaven -PpopulateLocalMaven
.\scripts\sync-gradle-cache-to-maven.ps1
.\scripts\download-missing-maven-artifacts.ps1
```

---

### 2) Offline assemble

```powershell
.\gradlew.bat assembleDebug --offline
```

Do **not** pass `-PpopulateLocalMaven` for normal offline builds.

---

### 3) Fix “Could not find …” during offline build

AGP often downloads extra artifacts only when a real task runs (`aapt2`, lint jars, more transitives, etc.). Those land in the Gradle cache but are **not** automatically in local Maven until you sync.

#### A) POM/module present but `.jar` / `.aar` missing (common)

Symptom example:

```text
Could not find kotlinx-coroutines-core-jvm-1.6.4.jar
  (org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.6.4)
```

Populate often copied metadata first; binaries may still be absent. Download **all** missing primary artifacts:

```powershell
.\scripts\download-missing-maven-artifacts.ps1
.\gradlew.bat assembleDebug --offline
```

#### B) Artifact already in `~\.gradle\caches`

```powershell
.\scripts\sync-gradle-cache-to-maven.ps1
.\gradlew.bat assembleDebug --offline
```

#### C) Artifact not downloaded yet (needs network once)

```powershell
.\gradlew.bat assembleDebug -PpopulateLocalMaven
.\scripts\sync-gradle-cache-to-maven.ps1
.\scripts\download-missing-maven-artifacts.ps1
.\gradlew.bat assembleDebug --offline
```

#### D) AndroidX / KMP wrong filename

Symptom example:

```text
Could not find lifecycle-viewmodel-release.aar
  (androidx.lifecycle:lifecycle-viewmodel-android:2.9.4)
Searched in: .../lifecycle-viewmodel-android-2.9.4.aar
```

Gradle Module Metadata stores some AARs under cache `name` (`*-release.aar`) but Maven resolution fetches metadata `url` (`artifact-version.aar`).

```powershell
.\scripts\fixup-maven-module-urls.ps1
```

`sync-gradle-cache-to-maven.ps1` already runs this fixup at the end.

---

### Scripts

| Script | When to use |
|--------|-------------|
| `scripts\populate-local-maven.ps1` | First-time / full refresh with network |
| `scripts\sync-gradle-cache-to-maven.ps1` | After any download into Gradle cache; safest gap-filler |
| `scripts\download-missing-maven-artifacts.ps1` | POM/`.module` exists but jar/aar missing — fetch from Google/Maven Central |
| `scripts\fixup-maven-module-urls.ps1` | KMP/AndroidX `name` → `url` filename copies |

Gradle tasks (from repo root):

```powershell
# Online: resolve + mirror (requires -PpopulateLocalMaven)
.\gradlew.bat populateLocalMaven -PpopulateLocalMaven

# Offline-friendly: mirror whatever is already in the Gradle cache
# Prefer the PowerShell sync script if Gradle cannot configure yet
.\scripts\sync-gradle-cache-to-maven.ps1
```

---

### What must be in local Maven

Not only app libraries from `gradle/libs.versions.toml`:

- Gradle **plugin markers** and plugin jars (AGP, Kotlin, KSP, Google Services)
- **Transitive** jars/aars and **parent POMs** (`*-parent`, `netty-parent`, …)
- **JitPack** artifacts used by the app (ffmpeg-kit, slidr, swipe, audiowave, …)
- AGP **build tools** such as `com.android.tools.build:aapt2:8.11.1-…` (platform classifier, e.g. `-windows.jar`)
- Correct Maven filenames for AndroidX KMP modules (via fixup)

---

### Common issues

| Symptom | Fix |
|---------|-----|
| `Could not find …` under `file:/D:/LSH_ROOT/maven-repo/...` | `download-missing-maven-artifacts.ps1` and/or sync cache |
| POM/module present, jar/aar missing | `.\scripts\download-missing-maven-artifacts.ps1` |
| Missing `aapt2` / lint / other AGP tools | Run a real `assemble*` once with `-PpopulateLocalMaven`, then sync + download-missing |
| `*-release.aar` vs `artifact-version.aar` | `.\scripts\fixup-maven-module-urls.ps1` |
| Duplicate `libavutil.so` / ffmpeg natives | Do not keep ffmpeg `.so` files in `app/src/main/jniLibs` when using the ffmpeg-kit AAR |
| `Refusing to run: pass -PpopulateLocalMaven` | Pass `-PpopulateLocalMaven` (property must be on the **project**, not the task) |
| Foojay / toolchain download | Not used; rely on `JAVA_HOME` |
| SDK / `sdk.dir` errors | Create `local.properties`; unrelated to Maven offline |

---

### Notes

- `foojay-resolver` was removed from `settings.gradle` because it needs the network for toolchains.
- `org.gradle.offline=true` is **not** set in `gradle.properties` (it would block populate). Pass `--offline` on assemble instead.
- Prefer keeping `D:\LSH_ROOT\maven-repo` as a durable shared store; the Gradle user cache can be wiped and re-synced from this repo when online populate is possible again.
