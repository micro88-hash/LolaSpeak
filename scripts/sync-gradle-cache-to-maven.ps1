# Mirror Gradle module cache -> D:\LSH_ROOT\maven-repo (no Gradle / no network).
# Usage: .\scripts\sync-gradle-cache-to-maven.ps1

$ErrorActionPreference = "Stop"

$MavenRepo = "D:\LSH_ROOT\maven-repo"
$CacheRoot = Join-Path $env:USERPROFILE ".gradle\caches\modules-2\files-2.1"

if (-not (Test-Path $CacheRoot)) {
    throw "Gradle module cache not found: $CacheRoot"
}

New-Item -ItemType Directory -Force -Path $MavenRepo | Out-Null
Write-Host "Mirroring $CacheRoot -> $MavenRepo"

$copied = 0
Get-ChildItem $CacheRoot -Directory | ForEach-Object {
    $groupDir = $_
    $group = $groupDir.Name
    $groupPath = $group.Replace('.', '/')

    Get-ChildItem $groupDir.FullName -Directory | ForEach-Object {
        $nameDir = $_
        $name = $nameDir.Name

        Get-ChildItem $nameDir.FullName -Directory | ForEach-Object {
            $versionDir = $_
            $version = $versionDir.Name
            $destDir = Join-Path $MavenRepo "$groupPath\$name\$version"
            New-Item -ItemType Directory -Force -Path $destDir | Out-Null

            Get-ChildItem $versionDir.FullName -Directory | ForEach-Object {
                Get-ChildItem $_.FullName -File | ForEach-Object {
                    $dest = Join-Path $destDir $_.Name
                    if (-not (Test-Path $dest) -or ((Get-Item $dest).Length -ne $_.Length)) {
                        Copy-Item -Force $_.FullName $dest
                        $copied++
                        if ($copied -le 30 -or $_.Name -match "tensorflow|parent") {
                            Write-Host "  + $groupPath/$name/$version/$($_.Name)"
                        }
                    }
                }
            }
        }
    }
}

$total = (Get-ChildItem $MavenRepo -Recurse -File | Measure-Object).Count
Write-Host "Done. newlyCopied=$copied totalFiles=$total"

# AndroidX KMP modules: cache uses metadata "name", Maven needs metadata "url".
$fixup = Join-Path $PSScriptRoot "fixup-maven-module-urls.ps1"
if (Test-Path $fixup) {
    & $fixup
}
