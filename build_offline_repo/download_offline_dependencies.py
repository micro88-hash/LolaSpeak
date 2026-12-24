#!/usr/bin/env python3
r"""
Downloads every dependency of the LolaSpeak Android project, so that it can be built later without internet.
Everything it needs is in this folder; the result is saved next to this file:

    build_offline_repo/
        download_offline_dependencies.py   <- run this file (VS Code: "Run Python File"), no arguments
        requirements/                      <- the project's build files (build.gradle files, libs.versions.toml,
                                              local AAR libraries, ...)
        offline_repository/                <- CREATED: the downloaded repository (a Gradle user home)

Gradle itself is NOT downloaded, copied or unpacked: the script runs the Gradle that is already installed on
this PC (see find_gradle: --gradle, GRADLE_HOME, PATH, or a Gradle in ~/.gradle/wrapper/dists). Gradle is only
given a private user home (offline_repository/gradle_home), so that everything it fetches lands in the repository:
    - all libraries, plugins and their POM/module files    (caches/modules-2)   <- app, :videocache, buildscript
    - the tools the Android Gradle Plugin downloads while building (aapt2, R8, lint, ...)
The script (1) resolves every configuration of every project with an embedded Gradle init script, (2) builds
the app (debug + release + androidTest + unit tests) to pull the remaining AGP tooling, (3) checks that the
resolution works with --offline.
Which project it uses: if this folder is inside the full project (../app/src exists) the full project is built
(step 2 included). Otherwise it uses requirements/, which has the build files only: step 2 is then skipped
(libraries and plugins are complete, but AGP's own build tools are not cached).

Use it without internet (the same Gradle must be installed there)
  python offline_repository/use_offline.py :app:assembleDebug   (run it from the project folder)

Not included (not Gradle dependencies): Gradle, the Android SDK / NDK and a JDK; see offline_repository/README.txt.

Options
  --skip-builds   only resolve dependencies
  --gradle PATH   the Gradle to run: gradle.bat / gradle, or a Gradle folder (default: found automatically)
  --output DIR    save the repository to DIR instead of <this folder>/offline_repository
"""
import argparse
import datetime
import os
import re
import shutil
import subprocess
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent                      # build_offline_repo/
REQUIREMENTS = HERE / "requirements"
# the full project when this folder lives in it (then the real builds can run), else the build files only
FULL_PROJECT = HERE.parent if (HERE.parent / "app" / "src" / "main").is_dir() and (HERE.parent / "settings.gradle").is_file() else None
PROJECT_ROOT = FULL_PROJECT or REQUIREMENTS
# Where the offline repository is saved: next to this file (or pass --output "<folder>")
DEFAULT_REPO = HERE / "offline_repository"
REPO = DEFAULT_REPO
GRADLE_HOME = REPO / "gradle_home"
INIT_SCRIPT = REPO / "resolve-all.init.gradle"
IS_WINDOWS = os.name == "nt"
GRADLE_EXE_NAME = "gradle.bat" if IS_WINDOWS else "gradle"
PREFERRED_GRADLE = "9.4.1"   # the version the project was built with; any other Gradle found is the fallback
GRADLE_EXE = None            # set in main()

# Registers `resolveAllDependencies` in every project: resolves every configuration, plugin/buildscript
# classpaths included, so Gradle downloads each POM / module file and artifact into the cache.
INIT_GRADLE = """\
allprojects { p ->
    p.tasks.register('resolveAllDependencies') {
        notCompatibleWithConfigurationCache('resolves configurations at execution time')
        doLast {
            def resolveAll = { String owner, configs ->
                configs.each { c ->
                    if (!c.canBeResolved) return
                    try {
                        c.incoming.artifactView { it.lenient(true) }.files.files
                    } catch (Throwable t) {
                        logger.warn("skipped ${owner}:${c.name}: ${t.message?.readLines()?.first()}")
                    }
                }
            }
            resolveAll(p.path, p.configurations.toList())
            resolveAll("${p.path}(buildscript)", p.buildscript.configurations.toList())
        }
    }
}
"""

USE_OFFLINE_PY = '''\
r"""Runs Gradle against the offline repository (no network).  Example:
   python use_offline.py :app:assembleDebug
Builds the project in the current folder if it has a settings.gradle, else @@PROJECT@@."""
import shutil, subprocess, sys
from pathlib import Path
repo = Path(__file__).resolve().parent
root = Path.cwd() if (Path.cwd() / "settings.gradle").exists() else Path(r"@@PROJECT@@")
gradle = Path(r"@@GRADLE@@")
if not gradle.exists():
    gradle = shutil.which("gradle") or sys.exit("Gradle not found: put it on PATH or edit this file")
sys.exit(subprocess.call([str(gradle), "-g", str(repo / "gradle_home"), "--offline", *sys.argv[1:]], cwd=root))
'''

USE_OFFLINE_PS1 = r'''# Runs Gradle against the offline repository (no network). Example:  .\use_offline.ps1 :app:assembleDebug
# Builds the project in the current folder if it has a settings.gradle, else @@PROJECT@@.
$root = if (Test-Path (Join-Path (Get-Location) 'settings.gradle')) { (Get-Location).Path } else { '@@PROJECT@@' }
$gradle = if (Test-Path '@@GRADLE@@') { '@@GRADLE@@' } else { 'gradle' }
Push-Location $root
try { & $gradle -g (Join-Path $PSScriptRoot 'gradle_home') --offline @args } finally { Pop-Location }
'''

README = """\
OFFLINE REPOSITORY (created {date})

gradle_home/   Gradle user home: all libraries and plugins (caches/modules-2) and AGP's build tools.
               Gradle itself is not in it: use the Gradle that is installed on the PC (version {gradle_version}).

Build without internet (from the project folder):
    python "{repo}\\use_offline.py" :app:assembleDebug
  or, in PowerShell:
    & "{repo}\\use_offline.ps1" :app:assembleDebug
  or by hand:
    gradle -g "{repo}\\gradle_home" --offline :app:assembleDebug

Moving it to another PC: copy this folder and the project folder. The helpers build the project in the folder
you run them from. You also need there (they are not Gradle dependencies):
  - Gradle {gradle_version}
  - a JDK 17+ (JAVA_HOME)
  - the Android SDK (local.properties: sdk.dir=...) with platform android-36, build-tools 36.x, NDK if used,
    i.e. copy the sdk folder of this PC (e.g. C:\\Android\\sdk)
  - the OBB for running the app:  obb/build/main.<versionCode>.com.lolaspeak.lolaspeak.obb
"""


def log(msg):
    print(msg, flush=True)


def version_key(path):
    m = re.search(r"gradle-(\d+(?:\.\d+)*)", str(path))
    return tuple(int(x) for x in m.group(1).split(".")) if m else (0,)


def find_gradle(explicit=None):
    """The Gradle executable to run (never downloaded): --gradle, $GRADLE_HOME, PATH, or a Gradle that is already
    unpacked in a Gradle home of this PC (~/.gradle/wrapper/dists/gradle-X-bin/<hash>/gradle-X/bin)."""
    def exe_of(p):
        p = Path(p)
        if p.is_dir():
            p = p / "bin" / GRADLE_EXE_NAME
        return p if p.is_file() else None

    if explicit:
        found = exe_of(explicit)
        if not found:
            sys.exit(f"--gradle {explicit}: no {GRADLE_EXE_NAME} there")
        return found
    if os.environ.get("GRADLE_HOME") and exe_of(os.environ["GRADLE_HOME"]):
        return exe_of(os.environ["GRADLE_HOME"])
    on_path = shutil.which("gradle")
    if on_path:
        return Path(on_path)
    homes = [os.environ.get("GRADLE_USER_HOME"), Path.home() / ".gradle", "C:/.gradle0", "C:/.gradle", "D:/.gradle"]
    found = []
    for h in homes:
        if h:
            found += list((Path(h) / "wrapper" / "dists").glob(f"*/*/gradle-*/bin/{GRADLE_EXE_NAME}"))
    if not found:
        sys.exit("Gradle not found. Install Gradle (or put it on PATH / set GRADLE_HOME) or pass --gradle <path>.")
    # the preferred version first, else the newest
    found.sort(key=lambda f: (f"gradle-{PREFERRED_GRADLE}" in str(f), version_key(f)), reverse=True)
    return found[0]


def gradle(args):
    for attempt in range(1, 4):
        log(f"\n> gradle {' '.join(args)}  (attempt {attempt}/3)")
        # -g: the private user home (= the repository). 2 min HTTP timeouts: the defaults (30 s) fail on slow links
        cmd = [str(GRADLE_EXE), "-g", str(GRADLE_HOME),
               "-Dorg.gradle.internal.http.socketTimeout=120000",
               "-Dorg.gradle.internal.http.connectionTimeout=120000",
               *args]
        if subprocess.call(cmd, cwd=PROJECT_ROOT) == 0:
            return
        log("gradle failed (network problem? it is retried; finished downloads are kept)")
    sys.exit(f"gradle failed: {' '.join(args)}")


def main():
    global REPO, GRADLE_HOME, INIT_SCRIPT, GRADLE_EXE
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--skip-builds", action="store_true", help="only resolve dependencies")
    ap.add_argument("--gradle", metavar="PATH", help="gradle.bat / gradle, or a Gradle folder")
    ap.add_argument("--output", metavar="DIR", help="save the repository here (default: %s)" % DEFAULT_REPO)
    opts = ap.parse_args()
    if opts.output:
        REPO = Path(opts.output).expanduser().resolve()
        GRADLE_HOME = REPO / "gradle_home"
        INIT_SCRIPT = REPO / "resolve-all.init.gradle"

    GRADLE_EXE = find_gradle(opts.gradle)
    m = re.search(r"gradle-(\d+(?:\.\d+)*)", str(GRADLE_EXE))
    gradle_version = m.group(1) if m else PREFERRED_GRADLE
    log(f"Offline repository: {REPO}")
    log(f"Project used:       {PROJECT_ROOT}" + ("" if FULL_PROJECT else "  (build files only: AGP build tools are not downloaded)"))
    log(f"Gradle used:        {GRADLE_EXE}  (not downloaded)")
    if not FULL_PROJECT:
        opts.skip_builds = True

    GRADLE_HOME.mkdir(parents=True, exist_ok=True)
    # no BOM, no CRLF surprises: Gradle cannot parse a BOM
    INIT_SCRIPT.write_text(INIT_GRADLE, encoding="utf-8", newline="\n")
    # written first, so that they exist even if the download is interrupted
    fill = lambda t: t.replace("@@PROJECT@@", str(PROJECT_ROOT)).replace("@@GRADLE@@", str(GRADLE_EXE))
    (REPO / "use_offline.py").write_text(fill(USE_OFFLINE_PY), encoding="utf-8")
    (REPO / "use_offline.ps1").write_text(fill(USE_OFFLINE_PS1), encoding="utf-8-sig")
    (REPO / "README.txt").write_text(
        README.format(date=datetime.datetime.now().strftime("%Y-%m-%d %H:%M"), repo=REPO, gradle_version=gradle_version),
        encoding="utf-8")

    common = ["--no-configuration-cache", "--console=plain"]
    # 1. every configuration of every project, plugin classpaths included
    gradle(["-I", str(INIT_SCRIPT), *common, "resolveAllDependencies"])
    # 2. tooling that only the real builds pull in (AGP: aapt2, R8, lint, test tooling, ...)
    if not opts.skip_builds:
        gradle([*common, ":app:assembleDebug", ":app:assembleRelease",
                ":app:assembleDebugAndroidTest", ":app:testDebugUnitTest"])
    # 3. prove it: the same resolution with the network forbidden must succeed
    gradle(["--offline", "-I", str(INIT_SCRIPT), *common, "resolveAllDependencies"])

    size = sum(f.stat().st_size for f in REPO.rglob("*") if f.is_file()) / 1024 / 1024
    log(f"\nDone. {REPO}: {size:,.0f} MB.  Use: python \"{REPO / 'use_offline.py'}\" :app:assembleDebug")


if __name__ == "__main__":
    main()
