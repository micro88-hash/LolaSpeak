# Batch Java -> Kotlin via Android Studio (J2K)
#
# Prerequisites:
#   1. Close Android Studio completely (only one instance allowed)
#   2. Run from project root
#
# Usage:
#   .\scripts\j2k_batch.ps1
#   .\scripts\j2k_batch.ps1 -Limit 50

param(
    [int]$Limit = 0
)

$ErrorActionPreference = "Stop"
$Project = Split-Path -Parent $PSScriptRoot
$Studio = "C:\Program Files\Android\Android Studio\bin\studio64.exe"
$JavaRoot = Join-Path $Project "app\src\main\java"

if (-not (Test-Path $Studio)) {
    Write-Error "Android Studio not found at $Studio"
}

$studioProc = Get-Process -Name "studio64" -ErrorAction SilentlyContinue
if ($studioProc) {
    Write-Error "Close Android Studio before running J2K batch (studio64.exe is running)."
}

# Collect @Metadata top-level classes (exclude synthetic `$` files)
$files = Get-ChildItem -Path $JavaRoot -Recurse -Filter "*.java" | Where-Object {
    $_.BaseName -notmatch '\$' -and
    (Select-String -Path $_.FullName -Pattern '^@Metadata' -Quiet)
}

if ($Limit -gt 0) {
    $files = $files | Select-Object -First $Limit
}

Write-Host "Found $($files.Count) @Metadata Java files for IDE conversion."
Write-Host ""
Write-Host "Android Studio does not expose a stable headless J2K CLI."
Write-Host "Use one of these options:"
Write-Host "  1. Run: python scripts/convert_metadata_to_kotlin.py"
Write-Host "  2. In Android Studio: select app/src/main/java/com/lolaspeak -> Code -> Convert Java File to Kotlin File (Ctrl+Alt+Shift+K)"
Write-Host ""
Write-Host "Candidate files list: scripts/metadata_java_files.txt"

$listPath = Join-Path $Project "scripts\metadata_java_files.txt"
$files | ForEach-Object { $_.FullName.Replace($Project + "\", "") } | Set-Content -Encoding utf8 $listPath
Write-Host "Wrote $listPath"
