# Fix AndroidX/KMP Gradle Module Metadata filenames in the local Maven repo.
# Gradle caches artifacts under metadata "name" (e.g. lifecycle-viewmodel-release.aar)
# but Maven resolution fetches metadata "url" (e.g. lifecycle-viewmodel-android-2.9.4.aar).
#
# Usage: .\scripts\fixup-maven-module-urls.ps1

$ErrorActionPreference = "Stop"
$MavenRepo = "D:\LSH_ROOT\maven-repo"

if (-not (Test-Path $MavenRepo)) {
    throw "Maven repo not found: $MavenRepo"
}

$fixed = 0
$missing = 0

Get-ChildItem $MavenRepo -Recurse -Filter "*.module" -File | ForEach-Object {
    $moduleFile = $_
    $dir = $moduleFile.Directory.FullName
    $json = Get-Content -Raw $moduleFile.FullName | ConvertFrom-Json
    if (-not $json.variants) { return }

    foreach ($variant in $json.variants) {
        if (-not $variant.files) { continue }
        foreach ($file in $variant.files) {
            $name = [string]$file.name
            $url = [string]$file.url
            if ([string]::IsNullOrWhiteSpace($name) -or [string]::IsNullOrWhiteSpace($url)) { continue }
            if ($name -eq $url) { continue }

            $src = Join-Path $dir $name
            $dest = Join-Path $dir $url
            if (-not (Test-Path $src)) {
                # Sometimes only the Maven URL name exists already, or name is elsewhere.
                if (-not (Test-Path $dest)) {
                    Write-Host "MISSING source for $url (expected $name) in $dir"
                    $missing++
                }
                continue
            }
            if ((Test-Path $dest) -and ((Get-Item $dest).Length -eq (Get-Item $src).Length)) {
                continue
            }
            Copy-Item -Force $src $dest
            Write-Host "  + $url  (from $name)"
            $fixed++
        }
    }
}

Write-Host "Done. createdOrUpdated=$fixed missingSources=$missing"
