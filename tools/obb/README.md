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
| `media/<table>/<column>/<column>_<id>.<ext>` | the pictures of the content tables (the DB holds `file:///android_asset/media/...`), see below |
| `media/pronunciation_phrase_info/audio/audio_<id>.ogg` | the real recordings of the pronunciation phrases (Opus; one file is extracted when it is first played, `ObbAssets.mediaFile`) |
| `video/` | all app videos (extracted at start, played by `ObbAssets.videoUri`); `video_mouth.mp4` is the one mouth clip of every pronunciation phrase |
| `database/` | prebuilt Room DB + migration SQL (streamed by `BackendDatabase` via `ObbAssets.open`) |

Sources: `obb/content/` at the project root, with the same relative paths the files had as assets.

## Making the content small

* **Pictures** (`tools/media/build_local_media.py [H:/lola_media]`): photos of people become simple flat avatars
  (`tools/media/avatarize.py`: face detection + person segmentation, OpenCV models downloaded to `tools/media/models/`);
  other pictures are re-encoded to WebP; identical results are stored once; the three sizes of a free-speaking picture
  share one file. Results are cached in `tools/media/.cache/`; the source folder is never changed. The report is in
  `tools/media/local_media_report.txt`.
* **Pronunciation recordings** (`python tools/media/build_pronunciation_audio.py`, after `build_local_media.py`): the
  320 kbit/s MP3 / 44.1 kHz WAV files of `H:/lola_media/pronunciation_phrase_info/audio` (389 MB) become mono Opus at
  24 kbit/s (29 MB); the DB `audio` column of those phrases points at them (`tools/database/pronunciation_audio.sql`).
  Phrases without a recording are spoken by the on-device voice.
* **Videos** (`python tools/obb/optimize_videos.py`): the big ones are re-encoded (H.264, CRF 27; same size, frame rate
  and audio).
* **Archive**: deflated entries (models, database and SQL compress by about a third).

## Build

```
gradlew :app:packageObb
```

creates `obb/build/main.<versionCode>.com.lolaspeak.lolaspeak.obb` (a ZIP with deflated entries).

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
