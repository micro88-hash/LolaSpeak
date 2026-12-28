"""
Makes a self-contained, offline-buildable copy of the project for GitHub: en_final/

    python tools/export_en_final.py [target_dir] [--maven H:/maven-repo] [--gradle H:/gradle_server/gradle-9.4.1-bin.zip]

Target (default): ../en_final next to the project folder. Contents:
  en_final/
    <all project files that git tracks or would track (not ignored), as they are now in the working tree>
    offline/maven-repo/          copy of the local Maven repository (every plugin and library of the build)
    gradle/wrapper/gradle-9.4.1-bin.zip   the Gradle distribution
    released_version/            signed APKs + the OBB content pack
  settings.gradle and gradle-wrapper.properties are rewritten to use the two offline folders by RELATIVE path,
  so the folder builds on any machine with no internet: `gradlew --offline assembleRelease`.

Left out: build outputs, IDE files, local.properties, old DB backups, private working files (see SKIP), and
the duplicate OBB in obb/ (released_version/ has it). The hard-coded passwords of the old online services are
blanked (SANITIZE) because the copy is published.
"""
import os
import re
import shutil
import subprocess
import sys

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), ".."))

SKIP_EXACT = {
    "db/backend_12_21.db", "db/backend_old.db", "db/backend_old.db-shm", "db/backend_old.db-wal",
    "db/backend_2026_12_25.db", "db/backend_2026_12_28.db", "tools/words/word_cefr_levels.csv", "local.properties",
}
SKIP_PREFIX = (".kotlin/", ".idea/", ".gradle/", "build/", "obb/build/", "app/build/", "videocache/build/",
               # private: API collections with a login token, the old online-build kit with google-services.json
               "postman/", ".tools/", "build_offline_repo/")
SKIP_REGEX = [re.compile(p) for p in (r"^db/english_words_cefr.*\.csv$", r"^obb/[^/]+\.obb$", r"\.log$")]

# Old online services: their passwords must not be published. Offline mode never calls them.
SANITIZE = {
    "app/src/main/java/com/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType.kt": ["SERVICE_PASSWORD"],
    "app/src/main/java/com/lolaspeak/lolaspeak/services/intonation/IntonationServiceType.kt": ["SERVICE_PASSWORD"],
    "app/src/main/java/com/lolaspeak/lolaspeak/services/linking/LinkingServiceType.kt": ["SERVICE_PASSWORD"],
    "app/src/main/java/com/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechService.kt": ["LOGIN", "PASSWORD"],
    "app/src/main/java/com/lolaspeak/lolaspeak/services/grammar/GrammarServiceType.kt":
        ["SERVICE_RECOGNIZE_PASSWORD", "SERVICE_COMPARE_PASSWORD"],
    "app/src/main/java/com/lolaspeak/lolaspeak/services/grammardetails/GrammarDetailsServiceType.kt":
        ["SERVICE_GRAMMAR_DETAILS_PASSWORD"],
}

SETTINGS_GRADLE = """// OFFLINE BUILD: every plugin and library comes from offline/maven-repo (a Maven-layout folder in this
// project); Gradle itself is gradle/wrapper/gradle-9.4.1-bin.zip. No internet is needed:
//     gradlew --offline assembleRelease
// To add a library, copy it into offline/maven-repo (group/path/artifact/version/artifact-version.pom|module|jar|aar).
// The path is repeated on purpose: the pluginManagement block cannot see variables of this script.
pluginManagement {
    repositories {
        maven {
            name = 'offlineMaven'
            url = uri(new File(settingsDir, 'offline/maven-repo'))
        }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            name = 'offlineMaven'
            url = uri(new File(settingsDir, 'offline/maven-repo'))
        }
    }
}

rootProject.name = "Lola Speak"
include ':app'
include ':videocache'
"""


def project_files():
    out = subprocess.run(["git", "-C", ROOT, "ls-files", "-z", "-c", "-o", "--exclude-standard"],
                         capture_output=True, check=True).stdout.decode("utf-8")
    for path in sorted(set(p for p in out.split("\0") if p)):
        if path in SKIP_EXACT or path.startswith(SKIP_PREFIX) or any(r.search(path) for r in SKIP_REGEX):
            continue
        if os.path.isfile(os.path.join(ROOT, path)):
            yield path


def copy_tree(src, dst):
    count = 0
    for base, _, files in os.walk(src):
        for name in files:
            s = os.path.join(base, name)
            d = os.path.join(dst, os.path.relpath(s, src))
            os.makedirs(os.path.dirname(d), exist_ok=True)
            if not (os.path.exists(d) and os.path.getsize(d) == os.path.getsize(s)):
                shutil.copy2(s, d)
            count += 1
    return count


def sanitize(target):
    for rel, names in SANITIZE.items():
        path = os.path.join(target, rel)
        text = open(path, encoding="utf-8", newline="").read()
        for name in names:
            text, n = re.subn(r'(const val %s\s*=\s*)"[^"]*"' % name, r'\1""  // removed for publishing (old online service)', text)
            if n != 1:
                raise SystemExit(f"{rel}: {name} not found")
        open(path, "w", encoding="utf-8", newline="").write(text)


def main():
    args = sys.argv[1:]
    maven = "H:/maven-repo"
    gradle_zip = "H:/gradle_server/gradle-9.4.1-bin.zip"
    if "--maven" in args:
        i = args.index("--maven"); maven = args[i + 1]; del args[i:i + 2]
    if "--gradle" in args:
        i = args.index("--gradle"); gradle_zip = args[i + 1]; del args[i:i + 2]
    target = os.path.abspath(args[0] if args else os.path.join(ROOT, "..", "en_final"))
    if os.path.abspath(target).startswith(ROOT + os.sep):
        raise SystemExit("the target must be outside the project")
    os.makedirs(target, exist_ok=True)

    files = list(project_files())
    size = 0
    for rel in files:
        s, d = os.path.join(ROOT, rel), os.path.join(target, rel)
        os.makedirs(os.path.dirname(d), exist_ok=True)
        if not (os.path.exists(d) and os.path.getsize(d) == os.path.getsize(s) and
                os.path.getmtime(d) >= os.path.getmtime(s)):
            shutil.copy2(s, d)
        size += os.path.getsize(s)
    print(f"project: {len(files)} files, {size / 1e6:.0f} MB")

    released = os.path.join(ROOT, "released_version")
    n = copy_tree(released, os.path.join(target, "released_version"))
    print(f"released_version: {n} files")
    n = copy_tree(maven, os.path.join(target, "offline", "maven-repo"))
    print(f"offline/maven-repo: {n} files")
    zip_name = os.path.basename(gradle_zip)
    shutil.copy2(gradle_zip, os.path.join(target, "gradle", "wrapper", zip_name))

    with open(os.path.join(target, "settings.gradle"), "w", encoding="utf-8", newline="\n") as fh:
        fh.write(SETTINGS_GRADLE)
    props = os.path.join(target, "gradle", "wrapper", "gradle-wrapper.properties")
    text = open(props, encoding="utf-8").read()
    # a relative distributionUrl is resolved against this properties file's folder
    text = re.sub(r"^distributionUrl=.*$", "distributionUrl=" + zip_name, text, flags=re.M)
    with open(props, "w", encoding="utf-8", newline="\n") as fh:
        fh.write(text)
    sanitize(target)
    print("done:", target)


if __name__ == "__main__":
    main()
