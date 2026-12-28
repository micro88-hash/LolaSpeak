# LolaSpeak – offline English learning app (Android)

LolaSpeak is an English speaking app. It runs **fully offline**:

- the content database
- speech recognition and text-to-speech
- pronunciation scoring
- the AI conversation tutor

all live on the device. No server, account or internet connection is needed.

| feature | how it works offline |
|---|---|
| Journey episodes | the episode **plays as audio**, with the episode picture on screen. You speak your lines (on-device recognition and pronunciation scoring), and Review mixes your voice into the soundtrack |
| AI Speaking | offline tutor engine (`app/src/main/java/com/lolaspeak/engine`, ONNX sentence model and grammar model). You can add your own templates and questions: [docs/AI_CHAT_CONTENT.md](docs/AI_CHAT_CONTENT.md) |
| Reading Chats, Words, Grammar, Pronunciation | local Room database (v21, `backend_no_tran.db`: English only, no translations), real recordings in the content pack, Piper TTS for the rest |
| Speech | sherpa-onnx (Moonshine ASR, Piper TTS), Vosk (Study Buddy), ZIPA (pronunciation) |

## Folder layout

```
app/                     Android app (Kotlin)
videocache/              small library module
obb/content/             source of the content pack (OBB): database, models, pictures, episode audio, tutor
db/                      backend_no_tran.db: the fresh content database the app ships (no translations, no user progress)
tools/                   content pipelines (DB build, media, episode audio, tutor content, OBB)
shared/                  tutor engine and pronunciation scorer (Kotlin Multiplatform, used by Android, web and PC)
web/                     web and PC version: web/README.md
docs/                    guides (AI chat content, web & PC build: docs/WEB_PC_BUILD.md)
released_version/        signed APKs + the OBB, ready to install
offline/maven-repo/      every Gradle plugin and library the build needs   (offline package only)
gradle/wrapper/gradle-9.4.1-bin.zip   the Gradle distribution             (offline package only)
```

## Install the ready-made build

See `released_version/README.txt`. In short: install the APK for your device's ABI, push the OBB to
`/sdcard/Android/obb/com.lolaspeak.lolaspeak/`, then start the app.

## Build with no internet

Requirements: JDK 21 and the Android SDK (platform 36, build-tools). Point to the SDK with `local.properties`
(`sdk.dir=C\:\\Android\\sdk`) or with `ANDROID_HOME`.

```
gradlew --offline assembleRelease        # APKs per ABI  -> app/build/outputs/apk/release/
gradlew --offline packageObb             # content pack  -> obb/build/main.607.com.lolaspeak.lolaspeak.obb
gradlew --offline testDebugUnitTest
```

- Gradle comes from `gradle/wrapper/gradle-9.4.1-bin.zip`, a relative `distributionUrl`.
- All dependencies come from `offline/maven-repo`, set in `settings.gradle`. No network repository is configured.
- To add a library, copy its `.pom`/`.module`/`.jar`/`.aar` into `offline/maven-repo` in Maven layout.

Release APKs are unsigned. Sign them with `zipalign` and `apksigner`, using your own keystore.

## Rebuilding the content

1. `python tools/media/build_local_media.py H:/lola_media` makes the pictures (`obb/content/media`). People in photos
   become simple flat avatars (`tools/media/avatarize.py`; the Journey section collages: `tools/media/collage.py`).
2. `python tools/media/build_pronunciation_audio.py` makes the pronunciation recordings.
3. `python tools/media/build_episode_audio.py H:/lola_media` makes the episode soundtracks (`obb/content/episode`).
4. `gradlew :app:compileDebugKotlin`, then `python tools/database/build_backend_db.py backend_<date>`, which makes the fresh DB
   from the source database `db/backend.db`.
5. `python tools/database/strip_translations.py backend_<date> backend_no_tran` writes `backend_no_tran.db`: every
   translation (non-English text) is emptied; grammar lessons keep their English examples and tables.
6. `BackendDatabase.ASSET_DATABASE` points at `database/backend_no_tran.db`. Run `gradlew packageObb`.

`backend_no_tran.db` is the only database that is published. The source database `db/backend.db` and the older
versions hold translations: they stay on the developer's machine and are not part of this package. To start the app
from the beginning, install the APK and the OBB (the OBB carries this database); it is copied on the first start.

`H:/lola_media` is the original media source. It is not part of this package. All pictures the app shows (after the
avatar step) are also in the `app_image_data` folder of the GitHub repository.

## Notes

- `BuildConfig.OFFLINE_MODE` is `true`. The online SDKs (Firebase, RevenueCat, analytics, ...) were removed.
- The old online service passwords were blanked in the published copy. They are not used offline.
