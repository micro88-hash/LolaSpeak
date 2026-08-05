# Lola Speak — rebuild from APK

Fresh Android Studio project for **com.lolaspeak.lolaspeak** (v12.12.1), rebuilt from the original APK instead of patching a broken JADX dump in place.

## Source APK

Place split APKs here (not committed):

```
original/
  base.apk
  split_config.x86_64.apk    # native libs
  split_config.xxhdpi.apk    # density resources (optional)
```

Known path on this machine:

`d:\KJS\Workspace\DebugApk\lolaspeak_v12.12.1_x64_xxhdpi\`

## Workflow (high level)

1. **Extract metadata** — library versions, AGP/Kotlin pins  
   `python scripts/extract_apk_versions.py original/base.apk`
2. **Decompile** — Apktool for resources/manifest; JADX for app Java/Kotlin only  
3. **Import** — `python scripts/import_decompiled.py --force`
4. **Post-process** — library res removal, `$` drawables, attrs, manifest merger, metadata fixes  
5. **Pin dependencies** — versions from APK metadata in `gradle/libs.versions.toml`  
6. **Iterate compile** — `.\gradlew.bat assembleDebug`

### Restore Kotlin from JADX `@Metadata` Java

Most app code was originally Kotlin. After JADX import, convert it back:

```powershell
python scripts/convert_metadata_to_kotlin.py --scope lolaspeak --mode safe
python scripts/cleanup_kotlin_imports.py
python scripts/validate_kotlin_quality.py
```

**Important:** use `--mode safe` (the default). The old `--mode all` heuristic converter produces invalid Kotlin for services, activities, presenters, etc. (e.g. `private var xi: ,`). Safe mode only converts data classes, enums, interfaces, and `*Kt` extension files; ~700 complex classes stay as Java until manually rewritten or converted in Android Studio.

To undo a bad bulk conversion:

```powershell
python scripts/rollback_kotlin_conversion.py
```

For highest fidelity on complex classes, open the project in Android Studio and run **Code → Convert Java File to Kotlin File** (`Ctrl+Alt+Shift+K`) on remaining rough `.kt` files.

See [docs/DECOMPILE_WORKFLOW.md](docs/DECOMPILE_WORKFLOW.md) for the full step-by-step plan.

## Related folders

| Path | Purpose |
|------|---------|
| `LolaSpeak/` (this repo) | Clean rebuild |
| `LolaSpeakProj/` | Previous fix-in-place attempt (keep for reference) |
| `DebugApk/` | Original APK splits + Apktool/JADX output |

## Requirements

- Android Studio / JDK 17+
- Apktool, JADX
- Python 3 (helper scripts in `scripts/`)
