# OBB (expansion file)

The APK only holds code, resources and short UI sounds (`res/raw/`). All the big content, the database included, lives in
**one OBB file**:

| in the OBB | what |
|---|---|
| `sherpa/` | offline ASR (Moonshine) and TTS (Piper) models |
| `model-en-us/` | Vosk model (live recognition) |
| `pronunciada/` | ZIPA model + tokens (offline pronunciation scoring) |
| `tutor/` | tutor models (MiniLM encoder, T5 grammar) |
| `achievements/`, `first_launch/`, `language_test/` | images |
| `video/` | all app videos (extracted at start, played by `ObbAssets.videoUri`) |
| `database/` | prebuilt Room DB + migration SQL (streamed by `BackendDatabase` via `ObbAssets.open`) |

Sources: `obb/content/` at the project root, with the same relative paths the files had as assets.

## Build

```
gradlew :app:packageObb
```

creates `obb/build/main.<versionCode>.com.lolaspeak.lolaspeak.obb` (a ZIP, entries *stored*, not compressed,
about 300 MB).

## Install (debug / emulator)

```
tools\obb\push_obb.bat [adb serial]
```

copies it to `/sdcard/Android/obb/com.lolaspeak.lolaspeak/`. On a published app Google Play puts it there (upload the
file with the AAB/APK as the "main" expansion file). The app uses the newest `main.*.<package>.obb` it finds, so an
unchanged OBB can stay for the next versions.

## How the app reads it (`services/obb/`)

* `ObbAssets.open(context, path)` reads one file (images). Paths outside the OBB folders come from the APK assets.
* `ObbGlideModelLoader` lets Glide load `file:///android_asset/<obb path>` URIs (the DB content keeps these URIs).
* `ObbAssets.ensureExtracted(context, "sherpa/")` extracts a folder once to `filesDir/<same path>` (ONNX Runtime,
  sherpa-onnx and Vosk need real files); it is repeated only when the OBB file changes. The app starts it in the
  background (`Application.prepareObb`).
* Without the OBB the app starts (the DB is in the APK) but has no speech models and no images; it shows a toast and
  logs `LolaObb`.

Test classes in `androidTest` that use the models need the OBB on the device (run `push_obb.bat` first).
