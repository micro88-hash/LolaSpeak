# One-time online fill of D:\LSH_ROOT\maven-repo for offline Gradle builds.
# Requires network. After this succeeds, normal builds use only the local Maven repo.
#
# Usage (from repo root):
#   .\scripts\populate-local-maven.ps1

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
Set-Location $Root

$MavenRepo = "D:\LSH_ROOT\maven-repo"
New-Item -ItemType Directory -Force -Path $MavenRepo | Out-Null

if (-not $env:JAVA_HOME) {
    throw "JAVA_HOME is not set. Install a JDK and set JAVA_HOME first."
}
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
Write-Host "Using JAVA_HOME=$env:JAVA_HOME"

Write-Host "Populating local Maven repo at $MavenRepo (including all transitive deps) ..."
Write-Host "Remote repos enabled via -PpopulateLocalMaven for this run only."

# Resolve + download app classpaths (pulls every transitive into the Gradle cache).
& .\gradlew.bat `
  :app:dependencies `
  :videocache:dependencies `
  populateLocalMaven `
  -PpopulateLocalMaven `
  --refresh-dependencies

if ($LASTEXITCODE -ne 0) {
    Write-Host "Gradle populate reported errors; continuing with cache sync..."
}

# Always mirror the full Gradle module cache (parents + transitives + anything assemble pulled in).
& .\scripts\sync-gradle-cache-to-maven.ps1

# Fill jars/aars that have POM/module metadata but were never downloaded into the cache.
& .\scripts\download-missing-maven-artifacts.ps1

$fileCount = (Get-ChildItem $MavenRepo -Recurse -File -ErrorAction SilentlyContinue | Measure-Object).Count
Write-Host "Done. Local Maven file count: $fileCount"
Write-Host "Offline build: .\gradlew.bat assembleDebug --offline"
Write-Host "If a later offline build misses a dep:"
Write-Host "  .\scripts\sync-gradle-cache-to-maven.ps1"
Write-Host "  .\scripts\download-missing-maven-artifacts.ps1"
