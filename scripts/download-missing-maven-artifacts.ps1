# Download missing primary artifacts (jar/aar) referenced by .module / .pom in local Maven.
# Skips sources/javadoc/samples/versionMetadata. Uses Maven Central + Google Maven.
#
# Usage: .\scripts\download-missing-maven-artifacts.ps1

$ErrorActionPreference = "Stop"
$MavenRepo = "D:\LSH_ROOT\maven-repo"
$Repos = @(
    "https://dl.google.com/dl/android/maven2",
    "https://repo1.maven.org/maven2",
    "https://maven.google.com"
)

function ShouldSkipFile([string]$fileName) {
    if ([string]::IsNullOrWhiteSpace($fileName)) { return $true }
    if ($fileName -match '(-sources|-javadoc|-samples|-versionMetadata|/|\.\./)') { return $true }
    if ($fileName -match '\.(json|md5|sha1|sha256|sha512)$') { return $true }
    if ($fileName -notmatch '\.(jar|aar)$') { return $true }
    return $false
}

function Get-RelativeMavenPath([string]$fullDir) {
    $rel = $fullDir.Substring($MavenRepo.Length).TrimStart('\', '/')
    return ($rel -replace '\\', '/')
}

$needed = New-Object 'System.Collections.Generic.HashSet[string]'

Get-ChildItem $MavenRepo -Recurse -Filter "*.module" -File | ForEach-Object {
    $dir = $_.Directory.FullName
    $relDir = Get-RelativeMavenPath $dir
    try {
        $json = Get-Content -Raw $_.FullName | ConvertFrom-Json
    } catch { return }
    foreach ($variant in @($json.variants)) {
        foreach ($file in @($variant.files)) {
            $url = [string]$file.url
            $name = [string]$file.name
            $candidate = if ($url) { $url } else { $name }
            if (ShouldSkipFile $candidate) { continue }
            if ($candidate -match '\.\./') { continue }
            $dest = Join-Path $dir $candidate
            if (-not (Test-Path $dest)) {
                [void]$needed.Add("$relDir|$candidate")
            }
        }
    }
}

# Plain POM modules without .module: expect artifactId-version.jar/aar
Get-ChildItem $MavenRepo -Recurse -Filter "*.pom" -File | ForEach-Object {
    $dir = $_.Directory.FullName
    $moduleFile = Join-Path $dir ($_.BaseName + ".module")
    if (Test-Path $moduleFile) { return }
    $pomText = Get-Content -Raw $_.FullName
    if ($pomText -match '<packaging>\s*(pom|bom)\s*</packaging>') { return }
    $base = $_.BaseName
    $jar = Join-Path $dir ($base + ".jar")
    $aar = Join-Path $dir ($base + ".aar")
    if ((Test-Path $jar) -or (Test-Path $aar)) { return }
    # Prefer jar; if POM says aar, use aar
    $ext = if ($pomText -match '<packaging>\s*aar\s*</packaging>') { "aar" } else { "jar" }
    $relDir = Get-RelativeMavenPath $dir
    [void]$needed.Add("$relDir|$base.$ext")
}

Write-Host "Missing primary artifacts: $($needed.Count)"

$downloaded = 0
$failed = New-Object System.Collections.Generic.List[string]

foreach ($item in ($needed | Sort-Object)) {
    $parts = $item.Split('|', 2)
    $relDir = $parts[0]
    $fileName = $parts[1]
    $destDir = Join-Path $MavenRepo ($relDir -replace '/', '\')
    $dest = Join-Path $destDir $fileName
    if (Test-Path $dest) { continue }

    $ok = $false
    foreach ($root in $Repos) {
        $uri = "$root/$relDir/$fileName"
        try {
            Write-Host "GET $uri"
            New-Item -ItemType Directory -Force -Path $destDir | Out-Null
            Invoke-WebRequest -Uri $uri -OutFile $dest -UseBasicParsing -TimeoutSec 120
            if ((Test-Path $dest) -and ((Get-Item $dest).Length -gt 0)) {
                $downloaded++
                $ok = $true
                break
            }
        } catch {
            if (Test-Path $dest) { Remove-Item -Force $dest -ErrorAction SilentlyContinue }
        }
    }
    if (-not $ok) {
        $failed.Add("$relDir/$fileName")
        Write-Host "FAIL $relDir/$fileName"
    }
}

Write-Host "Downloaded=$downloaded Failed=$($failed.Count)"
if ($failed.Count -gt 0) {
    Write-Host "First failures:"
    $failed | Select-Object -First 30 | ForEach-Object { Write-Host "  $_" }
}

# Re-run KMP url fixup for any name/url mismatches
$fixup = Join-Path $PSScriptRoot "fixup-maven-module-urls.ps1"
if (Test-Path $fixup) { & $fixup }
