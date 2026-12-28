# LolaSpeak for Web and PC (Electron) – build guide

This guide explains how to build a **web version** (a static site that also installs as a PWA) and a **PC version**
(an Electron app for Windows, plus macOS and Linux if you want them) of the Android app in this repository.

Both versions keep what makes the Android app work:

- **Fully offline.** There is no server and no account. The device is the user.
- **The same content pack** (`obb/content/`) and **the same database** (`backend_no_tran.db`, schema v21).
- **The same on-device speech stack:** Moonshine ASR, Piper TTS, ZIPA pronunciation scoring, and the tutor engine
  (MiniLM + T5 grammar model).

> Status: this is a build plan plus a reference. Nothing under `web/` or `shared/` exists yet. Steps marked
> **Spike** are risks to prove first, before the main port starts.

---

## 1. Architecture in one picture

```
                    ┌──────────────────────────── web/apps/web (React + TS + Vite) ───────────────────────────┐
                    │  screens (ported from modules/*)  →  interactors (TS)  →  LocalBackend (TS port of       │
                    │                                                           networking/BackendService.kt) │
                    │                                                             │                           │
                    │                       ┌─────────────── Platform interface ──┴───────────────┐           │
                    │                       │ db · content · audio in/out · prefs · backup · notify│           │
                    └───────────────────────┴───────────────┬──────────────────────┬───────────────┴───────────┘
                                                            │                      │
                          WebPlatform (browser) ────────────┘                      └──────── DesktopPlatform (Electron)
                          · content: https /content/…                               · content: lola://app/content/…
                          · db: sqlite-wasm + OPFS                                    · db: same sqlite-wasm + OPFS
                          · backup: download file                                     · backup: save dialog (IPC)

   Web Workers (both):  sqlite · sherpa-onnx WASM (ASR + TTS) · shared.js (tutor engine + ZIPA scorer) on onnxruntime-web
```

**Key decision: one UI and one code path, with two thin platform adapters.** Electron is Chromium, so the PC
build runs exactly the same web bundle. The only differences are where the content comes from, how backups are
saved, and the installer. Do not build a second UI for desktop.

**Reuse Kotlin where it is pure.** The tutor engine and the offline speech helpers have no Android imports. Move
them into a Kotlin Multiplatform module, `shared/`, that compiles to the JVM (for the Android app) and to
JavaScript (for web and PC). Android and web then run the same engine and the same scoring code.

**Port to TypeScript only what is tied to Android:** the UI, Room DAOs and repositories, recording, playback,
FFmpeg, notifications.

---

## 2. What carries over and what gets rewritten

| Android (this repo) | Web / PC | How |
|---|---|---|
| `app/src/main/java/com/lolaspeak/engine/**` (tutor engine, 40 files, pure Kotlin) | `shared/` → `shared.mjs` | **Reuse** via Kotlin/JS (§5) |
| `services/pronunciation/offline/{KaldiFbank,CtcAligner,IpaTarget}.kt`, the core of `OfflinePronunciationScorer.kt` | `shared/` | **Reuse** via Kotlin/JS |
| `services/offlinespeech/{TextNormalizer,LocalGrammarCompare,OfflineHint,WavPcm,AudioLevel}.kt` | `shared/` | **Reuse** via Kotlin/JS |
| `database/dao/*.kt` (196 `@Query`), entities, converters | `web/packages/data` | **Generate** TS from the DAO annotations (§6.3), then hand-fix |
| `networking/BackendService.kt` + `database/entity/*/*Repository.kt` (≈7k lines) | `LocalBackend.ts` | **Port**, keeping the method names so the interactors port 1:1 |
| `BackendDatabase` migrations, `obb/content/database/*.sql` | `migrations.ts` | **Reuse the SQL** and check `PRAGMA user_version` |
| `services/localstorage/LocalStorage.kt` (SharedPreferences) | `app_prefs` table in the DB | Port. Keeping prefs in the DB means a backup includes them |
| `ObbAssets` (zip in `/sdcard/Android/obb`) | unpacked `content/` folder + `manifest.json` | Replace (§7) |
| sherpa-onnx AAR (Moonshine ASR, Piper TTS) | sherpa-onnx **WASM** build | Replace (§8.2, **Spike S2**) |
| onnxruntime-android (ZIPA, MiniLM, T5) | onnxruntime-web (WASM, optional WebGPU) | Replace (§8) |
| Vosk + `model-en-us` (68 MB, used only by StudyBuddy `SimpleRecognizer`) | Moonshine through sherpa WASM | **Drop Vosk** (§8.4) |
| `Recognizer` + `PcmWavRecorder` (16 kHz mono) | `getUserMedia` + AudioWorklet | Port; keep the 0.4 s lead-in padding (§8.1) |
| FFmpegKit (Review mix, `atempo`) | Web Audio `OfflineAudioContext`, `playbackRate` | Replace. Episodes are audio-only since DB v21, so no video muxing is needed |
| ExoPlayer / VideoView | `<audio>` / `<video>` | Replace |
| Glide + `ObbGlideModelLoader` | `<img loading="lazy">` with a content-version query string | Replace |
| Lottie JSON (`asset_json` table, `tools/json_assets/`) | `lottie-web` | **Reuse the JSON** |
| `res/values*/strings.xml` (en 600, ja/ru/zh 502 each) | `i18n/*.json` | **Convert** with a script (§9.3) |
| `res/drawable` (676 xml, 280 webp) | SVG / CSS / webp | Convert vectors, hand-port shapes and selectors, copy the webp |
| 85 activities, 305 layouts, ≈70 modules (VIPER) | React routes and components | **Rewrite** (§9), the largest job |
| Notifications, boot receivers, WorkManager | Electron `Notification` + tray; the web version gets none | Optional |

---

## 3. Repository layout

Keep everything in this repository. The content pipelines (`tools/`, `obb/content/`) and the shared Kotlin then
stay in one place.

```
LolaSpeak/
├─ app/                      Android app (unchanged, apart from depending on :shared)
├─ shared/                   NEW  Kotlin Multiplatform: tutor engine + pronunciation/speech core
│  └─ src/{commonMain,jvmMain,jsMain}/kotlin/...
├─ obb/content/              content pack source (shared by Android, web and PC)
├─ tools/web/                NEW  build_web_content.py, gen_dao_ts.py, strings_to_json.py, drawables_to_svg.py
└─ web/                      NEW  pnpm workspace
   ├─ package.json, pnpm-workspace.yaml
   ├─ apps/web/              React + Vite UI (the product)
   ├─ apps/desktop/          Electron main + preload + electron-builder config
   └─ packages/
      ├─ platform/           Platform interface + WebPlatform + DesktopPlatform
      ├─ data/               sqlite worker, migrations, generated DAOs, LocalBackend
      ├─ speech/             recorder worklet, sherpa WASM wrapper, TTS cache, mixing
      └─ shared-kt/          the compiled Kotlin/JS output (copied in by Gradle)
```

**About `../web&pc/project`.** That earlier monorepo is built around a NestJS API, MongoDB and user accounts.
The Android app needs none of these, so do not start from it. Do take from it:

- the Electron security setup and the `electron-builder` config in `apps/desktop`;
- `offline-packages/` (the npm store and installers) and `.toolchain/`, for offline installs;
- the React, Vite and TypeScript versions, so both projects stay on the same tooling.

If accounts or cloud sync are wanted later, add them behind `LocalBackend`. The screens will not change.

---

## 4. Prerequisites (offline-friendly)

| Tool | Version | Notes |
|---|---|---|
| JDK | 21 | already used by the Android build |
| Gradle | 9.4.1 (`H:\gradle_server`) | already set up for the Android build |
| Node.js | 22 LTS | same as `web&pc/project` |
| pnpm | the version in `web&pc/project/package.json` | through `corepack` |
| Python | 3.11+ | content scripts (already used by `tools/`) |
| Emscripten SDK | the version that sherpa-onnx's WASM build docs name | only to build sherpa-onnx WASM (§8.2). Install it once and archive it for offline machines |

Start from the versions in `web&pc/project` (Electron 39, electron-builder 26, React 19, Vite 7, TypeScript 5.9).
Pin exact versions (no `^`) in every `package.json` and commit `pnpm-lock.yaml`.

### Installing with no internet

The Android build already runs with no network (`H:\maven-repo`). Do the same here:

1. **npm packages:** on a machine with internet, run `pnpm fetch` in `web/` and copy the pnpm store into
   `offline-packages/` (the same approach as `web&pc/project`). Offline, run
   `pnpm install --offline --frozen-lockfile`.
2. **Electron binary:** the `electron` package downloads its zip during install. Put
   `electron-v<ver>-win32-x64.zip` into the Electron cache folder (`%LOCALAPPDATA%\electron\Cache`, or the folder
   that `electron_config_cache` points to) before you install.
3. **electron-builder:** it downloads the NSIS and winCodeSign tools on its first run. Copy a filled
   `%LOCALAPPDATA%\electron-builder\Cache` from an online machine.
4. **Kotlin/JS:** Gradle downloads Node.js and Yarn for Kotlin/JS by default. Turn that off (§5.2) and add the
   `-js` artifacts to `H:\maven-repo`. Find them with the mirror procedure used for the Android build: a scratch
   Gradle home and an init script that adds online repositories *after* the local one.

---

## 5. Step 1 – the `shared/` Kotlin Multiplatform module

### 5.1 What to move

Move these into `shared/src/commonMain/kotlin/`, keeping their packages:

- all of `com.lolaspeak.engine.*`, except the JVM-only file `onnx/OnnxSession.kt` (its interface stays, see below)
  and `platform/Platform.kt`;
- `services/pronunciation/offline/KaldiFbank.kt`, `CtcAligner.kt`, `IpaTarget.kt`, plus the pure part of
  `OfflinePronunciationScorer.kt`: padding, features, model, alignment and calibration. Keep its two Android
  imports (Context, Log) in an Android wrapper that stays in `app/`;
- `services/offlinespeech/TextNormalizer.kt`, `LocalGrammarCompare.kt`, `OfflineHint.kt`, `WavPcm.kt`,
  `AudioLevel.kt`.

A grep of these files finds about 10 JVM-only calls (`System.*`, ORT thread options). Replace them with
`expect`/`actual` or with plain Kotlin.

### 5.2 `shared/build.gradle.kts`

```kotlin
plugins {
    kotlin("multiplatform")                 // same version as the app: 2.2.20 (add the plugin to libs.versions.toml)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    jvm()                                   // consumed by the Android app
    js(IR) {
        nodejs()                            // no browser() target: avoids the webpack/karma downloads
        binaries.library()
        useEsModules()
        generateTypeScriptDefinitions()
    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.serialization.json)
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
        }
        jvmMain.dependencies {
            // Same ai.onnxruntime API as onnxruntime-android. compileOnly: the app ships onnxruntime-android.
            compileOnly("com.microsoft.onnxruntime:onnxruntime:1.29.0")   // add the jar to H:\maven-repo
        }
    }
}

// Offline: use the installed Node.js and do not download Node or Yarn.
// (Kotlin 2.2 names; check them against your Kotlin version.)
plugins.withType<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin> {
    the<org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec>().download.set(false)
}
rootProject.plugins.withType<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnPlugin> {
    rootProject.the<org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootEnvSpec>().download.set(false)
}

// Copy the JS library into the web workspace.
tasks.register<Copy>("syncWeb") {
    dependsOn("jsProductionLibraryCompileSync")
    from(layout.buildDirectory.dir("dist/js/productionLibrary"))
    into(rootProject.file("web/packages/shared-kt/dist"))
}
```

Add `include ':shared'` to `settings.gradle` and `implementation project(':shared')` to `app/build.gradle`.

### 5.3 The two platform seams

**ONNX becomes injected and `suspend`.** onnxruntime-web's `session.run()` returns a Promise, and Kotlin/JS cannot
block on one. So `run` becomes `suspend`. The change ripples only through `OnnxSentenceEncoder`, `GrammarModel` and
their callers up to the engine's turn function. `OfflineTutor` on Android already calls the engine from a coroutine.

```kotlin
// commonMain
class Tensor(val shape: LongArray, val longs: LongArray?, val floats: FloatArray?)   // unchanged
interface OnnxSession : AutoCloseable {
    val inputNames: Set<String>
    suspend fun run(inputs: Map<String, Tensor>): Tensor
}
fun interface OnnxFactory { suspend fun open(path: String, threads: Int): OnnxSession }
// jvmMain:  OrtOnnxFactory  = today's JvmOnnxSession code
// jsMain:   the factory is passed in from TypeScript (onnxruntime-web), see 5.4
```

**Files become an in-memory map on JS.** `Platform.readText/readBytes` are synchronous and only read small files
(`vocab.txt`, `gec_spiece.tsv`, caches). Keep them synchronous. On JS, back them with a `Map<String, ByteArray>`
that TypeScript fills before the engine starts.

### 5.4 The JS API to export (`shared/src/jsMain/kotlin/WebApi.kt`)

```kotlin
@OptIn(ExperimentalJsExport::class, DelicateCoroutinesApi::class)
@JsExport
class TutorEngineJs(private val onnx: OnnxFactoryJs) {          // OnnxFactoryJs: external interface implemented in TS
    fun init(contentBundleJson: String, modelsDir: String, threads: Int): Promise<Unit> = GlobalScope.promise { /* EngineHost(...) */ }
    fun start(paramsJson: String): Promise<String> = GlobalScope.promise { /* returns TurnResult JSON with the new SessionState */ }
    fun turn(stateJson: String, learnerText: String): Promise<String> = GlobalScope.promise { /* … */ }
}

@JsExport
class PronunciationScorerJs(private val onnx: OnnxFactoryJs) {
    /** pcm: 16 kHz mono float32, already padded. Returns PronunciationResponse JSON (the server's shape). */
    fun score(pcm: Float32Array, ipaTargetJson: String): Promise<String> = GlobalScope.promise { /* … */ }
}
```

The tutor content comes from the `tutor_*` tables. On Android, `TutorContentLoader` (Room) builds the
`ContentBundle`. On web, port that SQL to TypeScript, merge the custom JSON files (`tutor/custom/*.json`, same
format as `docs/AI_CHAT_CONTENT.md`), and pass the result to `init()` as JSON.

Build it:

```powershell
.\gradlew --offline :shared:jvmTest :shared:syncWeb
.\gradlew --offline :app:assembleDebug        # Android must still build and pass its tests on the shared module
```

---

## 6. Step 2 – the data layer (`web/packages/data`)

### 6.1 SQLite in the browser and in Electron

Use the official **`@sqlite.org/sqlite-wasm`** with the **`opfs-sahpool`** VFS, inside a dedicated Web Worker. It
works the same in browsers and in Electron. It needs no native Node module, so offline installs and
`electron-builder` stay simple.

```ts
// db.worker.ts
import sqlite3InitModule from '@sqlite.org/sqlite-wasm';

const sqlite3 = await sqlite3InitModule();
const pool = await sqlite3.installOpfsSAHPoolVfs({ name: 'lola' });

if (!pool.getFileNames().includes('/backend.db')) {
  // first start: copy the shipped DB, exactly like BackendDatabase does from the OBB
  const bytes = await (await fetch(contentUrl('database/backend_no_tran.db'))).arrayBuffer();
  await pool.importDb('/backend.db', new Uint8Array(bytes));
}
const db = new pool.OpfsSAHPoolDb('/backend.db');
db.exec('PRAGMA foreign_keys = ON');
await runMigrations(db);           // user_version < 21 → apply the same SQL as BackendDatabase.addMigrations
```

- The shipped DB **must be in rollback-journal mode**, because `opfs-sahpool` does not support WAL.
  `build_web_content.py` runs `PRAGMA journal_mode=DELETE; VACUUM;` on its copy.
- Content and progress live in the same DB, as on Android. A content update must therefore **migrate, never
  replace** the DB. Port each Room migration as SQL and bump `user_version`.
- The web version calls `navigator.storage.persist()` at first start, so the browser does not evict progress.
- **Backup ("Save progress"):** `sqlite3.capi.sqlite3_js_db_export(db)` gives the bytes. The web version downloads
  them as a file. Electron shows a save dialog through IPC. Import works the reverse way with `pool.importDb`.

Alternative for PC only: `better-sqlite3` in the Electron main process gives a plain `backend.db` file on disk.
It is a native module, though, so it must be rebuilt for Electron's ABI, and its prebuilt binaries are downloaded,
which makes offline builds harder. Choose it only if a plain file on disk matters more than one shared code path.

### 6.2 Type converters

Port `DateConverter`, `EnumConverters` and `GrammarConverter` as row mappers. Store enums and JSON columns in
exactly the format Room uses: the DB is shared with Android, so a backup must open on both.

### 6.3 Generating the DAOs (`tools/web/gen_dao_ts.py`, to write)

The 196 `@Query` strings in `database/dao/*.kt` are plain SQLite and can be copied as they are. The script should:

1. read each `@Query("…") [suspend] fun name(args): Type`;
2. turn `:param` into `?` bindings in argument order, and expand `IN (:list)` at runtime;
3. read `@Entity(tableName, primaryKeys)` from `database/entity/**` to generate `@Insert`, `@Update`,
   `@Upsert` and `@Delete` (OnConflictStrategy → `INSERT OR REPLACE` / `OR IGNORE`);
4. write `generated/*.ts`, with the entity data classes as TS interfaces.

Port by hand whatever it cannot parse (`@Transaction`, `@Relation`, `Flow` return types).

### 6.4 `LocalBackend.ts`

This is the port of `networking/BackendService.kt` and the repositories (`SpeakRepository`, `WordsRepository`,
`GrammarRepository`, `StreakRepository`, `AchievementsRepository`, and the rest). **Keep the method names and
the return shapes** (the `networking/model/**` classes become TS types), so the interactors move over almost line
by line. Calls that are `offlineGuard`ed on Android are not ported: their callers already handle the failure.

Behaviours that are easy to miss (they are fixed in the Kotlin code):

- free-speaking progress is keyed by the **topic id**, not the chat id (`getFreeSpeakingProgress(item.id)`);
- `sentenceToWords` is answered locally (`WordsRepository.sentenceToWords`, stem/plural lookup, negative ids for
  unknown words);
- a streak day is any day with saved learning progress (`markStreakDay`);
- the Watch tab and the weekly league stay hidden.

---

## 7. Step 3 – the content pack for web and PC

Write `tools/web/build_web_content.py`. It turns `obb/content/` into `web/content-dist/`, which is uploaded to the
web host and bundled by Electron:

1. Copy `obb/content/**` **except** `model-en-us/` (Vosk, see §8.4).
2. Make the `sherpa/**/*.txt` files LF-only. A CRLF `tokens.txt` makes sherpa call `exit(-1)`, which in WASM kills
   the worker silently. Keep `/web/content-dist/** -text` in `.gitattributes`.
3. Copy the DB and switch it to `journal_mode=DELETE` (§6.1).
4. Write `manifest.json`: `{ "version": "<db version>-<date>", "files": { "<path>": { "size": n, "sha256": "…" } } }`.
   The version string becomes part of every content URL (`?v=`), which is the web version of the Glide-key fix
   (otherwise a new pack shows stale pictures).
5. Optional, if you target Safari or iOS: Safari's Ogg Opus support is limited. Transcode the 3,053 pronunciation
   `.ogg` files to `.m4a` (AAC) or `.webm`, and choose by `canPlayType()`. Chrome, Edge, Firefox and Electron play
   `.ogg` as it is.

**Media URIs in the DB.** Rows hold `file:///android_asset/<path>`. Map them with one function,
`resolveMedia(uri)`, to `contentUrl(path)`. An `http(s)` URL means "no local file" (as in
`OfflineMode.isRemoteImage`): show the placeholder, or use TTS for audio. Never fetch it.

**Size.** About 670 MB without Vosk. The web version downloads lazily: the app shell, then the DB (36 MB), then
each model the first time it is needed, then episode audio streamed with HTTP Range. A "Download for offline use"
screen in Settings fetches everything, using the sizes in `manifest.json`.

---

## 8. Step 4 – speech and media (`web/packages/speech`)

Run every model in a **Web Worker**, never on the UI thread. Multithreaded WASM needs `SharedArrayBuffer`, which
requires the page to be **cross-origin isolated** (COOP/COEP headers, §10 and §11). Load models lazily and dispose
of them when you leave a screen: the models add up to about 240 MB.

| Model | Files (in `content/`) | Runtime |
|---|---|---|
| Moonshine tiny ASR | `sherpa/asr/moonshine-tiny-en/*` (43 MB, `.ort`) | sherpa-onnx WASM |
| Piper TTS (arctic) | `sherpa/tts/arctic/*` (28 MB) | sherpa-onnx WASM |
| ZIPA pronunciation | `pronunciada/model.q4.onnx` (52 MB) | onnxruntime-web + `shared` scorer |
| Tutor MiniLM + T5 GEC | `tutor/models/*` (117 MB) | onnxruntime-web + `shared` engine |

Set `ort.env.wasm.wasmPaths` to the bundled files, so onnxruntime-web never fetches from a CDN. Set
`ort.env.wasm.numThreads = Math.min(4, navigator.hardwareConcurrency)`. WebGPU is optional: measure it on the T5
decoder first.

### 8.1 Recording (replaces `Recognizer` + `PcmWavRecorder`)

```ts
const stream = await navigator.mediaDevices.getUserMedia({
  audio: { channelCount: 1, echoCancellation: false, noiseSuppression: false, autoGainControl: false },
});
const ctx = new AudioContext({ sampleRate: 16000 });   // Chromium/Electron resample the mic for you
await ctx.audioWorklet.addModule(new URL('./recorder.worklet.js', import.meta.url));
const node = new AudioWorkletNode(ctx, 'recorder');      // posts Float32Array chunks
ctx.createMediaStreamSource(stream).connect(node);
// stop: concatenate the chunks, then pad: 0.4 s silence before and 0.3 s after
```

- **Keep the lead-in padding** (`OfflinePronunciationScorer.withSilence` 0.4 s / 0.2 s, `SherpaOnnxSpeech.withSilence`
  0.4 s / 0.3 s). Without it, Moonshine and ZIPA lose the first word, the bug that was fixed on Android.
- Firefox cannot connect a mic stream to an AudioContext with a different sample rate. Record at the native rate
  and resample to 16 kHz in the worklet.
- The microphone needs a secure context: HTTPS, or `localhost` in development. Electron grants it in the main
  process (§11).
- Save recordings as real 16 kHz mono WAV (`WavPcm` from `shared`) in OPFS, under
  `recordings/audio-files/local/…`, the same path `UploadService` uses on Android.

### 8.2 ASR and TTS – sherpa-onnx WASM (**Spike S2**)

Build sherpa-onnx for WASM with Emscripten, **at the same version as `app/libs/sherpa-onnx-shared-2.0.4.aar`**,
so that the configs (`OfflineMoonshineModelConfig` with the merged decoder, Piper with `lexicon-en-us.txt`) and
the results match Android. Do not use the Emscripten file packager. Load the model files from `content/` at
runtime and write them into the module's MEMFS (`FS.writeFile`) before you create the recognizer and the TTS.

The spike must prove three things: the version's JS API exposes the Moonshine merged-decoder config; `.ort` models
load (the bundled ORT must have ORT-format support); one recognition of a pronunciation sample from
`H:\lola_media\pronunciation_phrase_info\audio\` matches Android.
**Fallback:** run Moonshine directly on onnxruntime-web (encoder plus a greedy decoder loop over the merged
decoder with its KV cache), and use Piper through ORT with the lexicon tokenizer ported to TS.

TTS output is cached like `files/tts/offline-<md5>.wav`: key = md5 of voice + text, stored in the Cache Storage API.
`OfflineAudio.partnerVoice(name)` (male or female voice per chat partner) ports as it is.

### 8.3 Pronunciation scoring

PCM (padded) → `PronunciationScorerJs.score()` from `shared` (Kaldi fbank → ZIPA on onnxruntime-web → forced CTC
alignment against the phrase IPA → calibration). The result is the server's `PronunciationResponse` shape, so
the five pronunciation screens and `processRecognitionResult` port without special cases. Intonation stays 0
offline, as on Android.

### 8.4 StudyBuddy without Vosk

`SimpleRecognizer` (StudyBuddy) is the only user of Vosk and its 68 MB model. Use Moonshine through the same
sherpa recognizer and compare the text with `TextNormalizer`. If StudyBuddy relies on Vosk's partial results,
show a "listening" animation and recognize when the user stops, which is how the other screens already work.
(`vosk-browser` exists if you must keep Vosk.)

### 8.5 Playback and Review mixing (replaces FFmpegKit)

- Episodes: `<audio src=content/episode/audio_<id>.m4a>` with the cover image. Subtitle timing comes from
  `alignedText`, as in `EpisodeMedia.kt`. Seeking needs HTTP Range (both hosts provide it, §10 and §11).
- Review "mix my voice into the soundtrack" (`ReviewInteractor`, `OnboardingInteractor`): decode the episode
  audio and the learner WAVs with `decodeAudioData`. Place each recording at its segment offset in an
  `OfflineAudioContext` (mono, 48 kHz), then render. Play the `AudioBuffer` directly, or encode it to WAV for
  sharing.
- `atempo` (slow playback) becomes `audio.playbackRate = 0.75; audio.preservesPitch = true`.
- Mouth video (`video/video_mouth.mp4`, H.264) and the onboarding videos play in Chromium and Electron, because
  Electron ships proprietary codecs. Follow the native-speaker player's state, as `PronunciationActivity` does.
  Pause the video when the page is hidden.

---

## 9. Step 5 – the UI (`web/apps/web`)

### 9.1 Stack

React + TypeScript + Vite (the same as `web&pc/project`), React Router, Zustand for app state, TanStack Query on top
of `LocalBackend`, `lottie-web`, and CSS variables for the theme (from `values/colors.xml` and `values-night/`).
No remote fonts, scripts or CSS: everything is bundled.

### 9.2 Mapping the VIPER modules

| Android | React |
|---|---|
| `modules/<x>/activity/*Activity` or `fragment/*Fragment` | `routes/<x>/<X>Page.tsx` (one route per Activity; Fragments become nested components) |
| `presenter/*Presenter` | `use<X>Presenter()` hook: UI state and formatting |
| `interactor/*Interactor` | `<x>Interactor.ts`: calls `LocalBackend` and the speech services, logic copied 1:1 |
| `router/*Router` | `navigate()` / `useNavigate()` |
| `networking/*Networking` | removed (it already falls through to the local DB) |
| `*Configuration.kt` (module wiring) | the route definition plus props |
| `RecyclerView` adapters | plain lists; use virtualized lists for long ones (words, phrase packs) |
| `ViewPager2` (main tabs, pronunciation cards) | tabs route / swipe carousel (`embla-carousel`) |
| `Balloon` tooltips, `InnerNotificationBanner` | small popover and toast components |

Main tabs: **Journey · Speak · Words · Grammar** (the `TabItemState` order; WATCH stays hidden), plus Profile and
Settings.

### 9.3 Resource conversion scripts (`tools/web/`)

- `strings_to_json.py`: `res/values*/strings.xml` → `i18n/{en,ja,ru,zh}.json`. Turn `%s`/`%d`/`%1$s` into `{0}`
  placeholders, `<plurals>` into ICU plural forms, and unescape `\'` and `\n`.
- `drawables_to_svg.py`: `<vector>` XML → SVG (path data copies directly; map `fillColor`, `strokeColor` and
  `?attr` colors to CSS variables). `<shape>`, `<selector>` and `<layer-list>` drawables become CSS; port them by
  hand as each screen is built. Copy the webp files as they are.
- Copy `res/raw/*` (sounds) into `public/sounds/`. Load the Lottie JSON from the `asset_json` table or from
  `tools/json_assets/`.

### 9.4 Port order (milestones)

| Milestone | Contents | Done when |
|---|---|---|
| **M0 Spikes** | S1: `shared` compiles to JS, and the tutor answers one turn in Node. S2: sherpa WASM Moonshine + Piper (§8.2). S3: sqlite-wasm opens the DB in OPFS and runs a Journey query. S4: Electron `lola://` protocol with Range and COOP/COEP, plus mic permission | every spike works in Chrome **and** in Electron |
| **M1 Shell** | Platform adapters, content manifest and downloader, migrations, i18n, theme, tab shell, Profile/Settings, backup/restore | the app starts offline from a cold cache |
| **M2 Core learning** | Journey (sections, units, items, completion), Pronunciation (cards, mouth video, scoring, details), Words (lists, practice, reward) | a fresh DB can complete Journey unit 1 |
| **M3 Speaking** | Episodes (practice + Review mix), Reading Chats (partner TTS, guided speaking hints), AI Speaking (tutor + grammar corrections, custom content) | the three speaking modes match Android on the same DB |
| **M4 The rest** | Grammar (theory, practice, speaking), Speak categories / phrase packs, achievements, streak, leaderboard (local), first launch, onboarding, language test, level check, StudyBuddy | every non-hidden module is ported |
| **M5 Ship** | PWA + hosting config, Electron installer, performance (model warm-up, worker pooling), parity QA | §12 checklist passes |

---

## 10. Step 6 – building and hosting the web version

### `web/apps/web/vite.config.ts`

```ts
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import sirv from 'sirv';

const isolation = {
  'Cross-Origin-Opener-Policy': 'same-origin',
  'Cross-Origin-Embedder-Policy': 'require-corp',
};
const contentDir = process.env.LOLA_CONTENT_DIR ?? '../../content-dist';

export default defineConfig({
  plugins: [
    react(),
    { // dev only: serve the content pack at /content with Range support (never copied into dist)
      name: 'lola-content',
      configureServer(server) { server.middlewares.use('/content', sirv(contentDir, { dev: true })); },
    },
  ],
  server: { headers: isolation },
  preview: { headers: isolation },
  worker: { format: 'es' },
  optimizeDeps: { exclude: ['@sqlite.org/sqlite-wasm', 'onnxruntime-web'] },
});
```

### Commands

```powershell
python tools\web\build_web_content.py          # obb/content -> web/content-dist (+ manifest.json)
.\gradlew --offline :shared:syncWeb            # Kotlin/JS -> web/packages/shared-kt
cd web
pnpm install --offline --frozen-lockfile
pnpm --filter @lola/web dev                    # http://localhost:5173 (mic works on localhost)
pnpm --filter @lola/web build                  # -> web/apps/web/dist
pnpm --filter @lola/web preview                # test the production build with the same headers
```

### Hosting (any static host: nginx, IIS, S3 + CDN)

- Upload `apps/web/dist/` to `/` and `content-dist/` to `/content/` on **the same origin**.
- Send `Cross-Origin-Opener-Policy: same-origin` and `Cross-Origin-Embedder-Policy: require-corp` on every
  response. Without them there are no WASM threads, and the tutor and ZIPA are several times slower.
- MIME types: `.wasm` → `application/wasm`, `.onnx`/`.ort` → `application/octet-stream`, `.m4a` → `audio/mp4`,
  `.ogg` → `audio/ogg`, `.webmanifest` → `application/manifest+json`.
- HTTP Range on `/content/` (nginx and most CDNs support it by default). Use long cache lifetimes: URLs carry `?v=`.
- HTTPS is required (microphone, service worker, OPFS).
- **PWA:** a service worker (`vite-plugin-pwa` / Workbox) precaches the app shell. Content goes to runtime
  cache-first storage keyed by the manifest version. The "Download for offline use" screen fills it.

---

## 11. Step 7 – building the PC version (Electron)

The renderer loads the same `apps/web/dist`. The main process only adds the `lola://` protocol, the microphone
permission and file dialogs.

### `web/apps/desktop/electron/main.ts` (core)

```ts
import { app, BrowserWindow, protocol, session, ipcMain, dialog } from 'electron';
import { createReadStream, statSync, writeFileSync, readFileSync } from 'node:fs';
import { Readable } from 'node:stream';
import path from 'node:path';

protocol.registerSchemesAsPrivileged([{
  scheme: 'lola',
  privileges: { standard: true, secure: true, supportFetchAPI: true, stream: true, corsEnabled: true },
}]);

const res = (...p: string[]) => app.isPackaged ? path.join(process.resourcesPath, ...p) : path.resolve(__dirname, '../../..', ...p);
const WEB_ROOT = app.isPackaged ? res('web') : res('apps/web/dist');
const CONTENT_ROOT = process.env.LOLA_CONTENT_DIR ?? res(app.isPackaged ? 'content' : 'content-dist');
const HEADERS = { 'Cross-Origin-Opener-Policy': 'same-origin', 'Cross-Origin-Embedder-Policy': 'require-corp' };

function serve(root: string, rel: string, range: string | null): Response {
  const file = path.resolve(root, decodeURIComponent(rel));
  if (!file.startsWith(root + path.sep)) return new Response('Forbidden', { status: 403 });
  let size: number;
  try { size = statSync(file).size; } catch { return new Response('Not found', { status: 404 }); }
  const type = mimeOf(file);                              // small extension -> MIME table
  const m = range ? /bytes=(\d*)-(\d*)/.exec(range) : null;
  if (!m) {
    return new Response(Readable.toWeb(createReadStream(file)) as ReadableStream,
      { headers: { ...HEADERS, 'Content-Type': type, 'Content-Length': String(size), 'Accept-Ranges': 'bytes' } });
  }
  const start = m[1] ? Number(m[1]) : Math.max(0, size - Number(m[2]));
  const end = m[1] && m[2] ? Math.min(Number(m[2]), size - 1) : size - 1;
  return new Response(Readable.toWeb(createReadStream(file, { start, end })) as ReadableStream, {
    status: 206,
    headers: { ...HEADERS, 'Content-Type': type, 'Content-Length': String(end - start + 1),
               'Content-Range': `bytes ${start}-${end}/${size}`, 'Accept-Ranges': 'bytes' },
  });
}

app.whenReady().then(() => {
  // one origin (lola://app) for the UI and the content, so COEP needs no CORP headers
  protocol.handle('lola', (req) => {
    const { pathname } = new URL(req.url);
    const range = req.headers.get('range');
    if (pathname.startsWith('/content/')) return serve(CONTENT_ROOT, pathname.slice('/content/'.length), range);
    const rel = pathname === '/' || !path.extname(pathname) ? 'index.html' : pathname.slice(1);  // SPA fallback
    return serve(WEB_ROOT, rel, range);
  });

  session.defaultSession.setPermissionRequestHandler((_wc, perm, cb) => cb(perm === 'media'));
  session.defaultSession.setPermissionCheckHandler((_wc, perm) => perm === 'media');

  ipcMain.handle('backup:save', async (_e, bytes: Uint8Array) => {
    const r = await dialog.showSaveDialog({ defaultPath: 'lolaspeak-backup.db' });
    if (!r.canceled && r.filePath) writeFileSync(r.filePath, bytes);
    return !r.canceled;
  });
  ipcMain.handle('backup:open', async () => {
    const r = await dialog.showOpenDialog({ filters: [{ name: 'LolaSpeak backup', extensions: ['db'] }] });
    return r.canceled ? null : readFileSync(r.filePaths[0]);
  });

  const win = new BrowserWindow({
    width: 1280, height: 800, minWidth: 380,
    webPreferences: { preload: path.join(__dirname, 'preload.js'), contextIsolation: true, sandbox: true, nodeIntegration: false },
  });
  win.webContents.setWindowOpenHandler(() => ({ action: 'deny' }));
  win.loadURL(process.env.LOLA_DEV_URL ?? 'lola://app/');    // dev: http://localhost:5173
});
```

`preload.ts` exposes only `window.lolaDesktop = { saveBackup(bytes), openBackup(), version }` through
`contextBridge`. `DesktopPlatform` uses `contentUrl = p => 'lola://app/content/' + p`. Everything else is the
web code.

### electron-builder (`web/apps/desktop/package.json` → `build`)

```json
{
  "appId": "com.lolaspeak.desktop",
  "productName": "Lola Speak",
  "asar": true,
  "files": ["dist/**/*", "package.json"],
  "extraResources": [
    { "from": "../web/dist", "to": "web" },
    { "from": "../../content-dist", "to": "content" }
  ],
  "win":   { "target": ["nsis"], "icon": "build/icon.ico" },
  "nsis":  { "oneClick": false, "allowToChangeInstallationDirectory": true },
  "mac":   { "target": ["dmg"], "extendInfo": { "NSMicrophoneUsageDescription": "Lola Speak listens to you speak English." } },
  "linux": { "target": ["AppImage"] }
}
```

- The content stays **outside asar** (`extraResources`), so it is streamed with Range and never unpacked into memory.
- A Windows installer of about 700 MB is fine for NSIS. For a smaller download, ship the installer without
  `content/` and let the app download the pack on first start through the same manifest downloader as the web
  version.
- Build macOS on a Mac. Code signing is optional on Windows (without it, SmartScreen warns users) and required
  for notarized macOS builds.
- Reminders (optional): `Notification` from the main process while the app runs or sits in the tray. The
  Android boot receiver has no equivalent; use "start at login" (`app.setLoginItemSettings`).

### Commands

```powershell
python tools\web\build_web_content.py
.\gradlew --offline :shared:syncWeb
cd web
pnpm install --offline --frozen-lockfile
pnpm --filter @lola/web build
pnpm --filter @lola/desktop dev              # Electron against the Vite dev server
pnpm --filter @lola/desktop build:win        # -> web/apps/desktop/release/Lola Speak Setup <ver>.exe
```

---

## 12. Testing and parity checklist

The goal is the same behaviour as Android on the same DB.

- [ ] `:shared:jvmTest` passes, and the Android unit tests still pass on the shared module (`testDebugUnitTest`).
- [ ] **Scoring parity:** a Node test runs `PronunciationScorerJs` and the JVM scorer on the same native recordings
      (`H:\lola_media\pronunciation_phrase_info\audio\audio_<id>.wav`, read-only). The per-phone scores match to
      2 decimals.
- [ ] **Tutor parity:** the same scripted conversation gives identical replies on JVM and JS (the engine is
      deterministic given its state JSON).
- [ ] **ASR:** "I think…" and "I'm dying!" keep their first word (padding works).
- [ ] A fresh DB completes Journey unit 1, including the AI Speaking item (topic-id progress key).
- [ ] Reading chat: partner lines are spoken, with the right male or female voice; subtitles are rescaled to the
      TTS length.
- [ ] An episode plays and seeks; Review plays the mixed voice.
- [ ] Backup from the web version restores in Electron and on Android (same DB format).
- [ ] With the network off (browser DevTools "Offline"; for Electron, block egress with the Windows firewall),
      after "Download for offline use", every screen works. DevTools Network shows no external requests.
- [ ] `crossOriginIsolated === true` on both platforms (otherwise WASM runs single-threaded).
- [ ] New content pack → new `manifest.version` → no stale pictures or audio.

---

## 13. Pitfalls already learned on Android

| Symptom | Cause | Prevention |
|---|---|---|
| The speech worker dies with no error | CRLF `tokens.txt` → sherpa "Duplicated token" → `exit(-1)` | LF-normalize in `build_web_content.py`; `-text` in `.gitattributes` |
| The first word is red or missing | no silence before speech | 0.4 s lead-in padding (§8.1) |
| Old pictures after a content update | cache keyed only by path | `?v=<manifest.version>` on every content URL |
| An empty reading chat | `chat_phrase_content` rows missing from the DB | check `select count(*) from chat_phrase_content` in the shipped DB |
| The Journey stays on the AI Speaking card | progress looked up by chat id | key by topic id (§6.4) |
| A recycled pronunciation card is silent | player scope cancelled for good on release | create players per card mount; never reuse a disposed one |
| An ORT symbol or version mismatch | sherpa built against a different ORT | build sherpa WASM with its own bundled ORT; do not mix it with onnxruntime-web's |

---

## 14. Build order, end to end

```powershell
# 0. (once, online machine) fill offline-packages, the Electron cache, the electron-builder cache, emsdk, and H:\maven-repo (-js artifacts)
# 1. content (only when it changes; the same pipeline as Android, see README.md "Rebuilding the content")
python tools\web\build_web_content.py
# 2. shared Kotlin
.\gradlew --offline :shared:jvmTest :shared:syncWeb :app:assembleDebug
# 3. web
cd web; pnpm install --offline --frozen-lockfile
pnpm --filter @lola/web build                 # deploy apps/web/dist + content-dist
# 4. PC
pnpm --filter @lola/desktop build:win         # installer in apps/desktop/release/
```
