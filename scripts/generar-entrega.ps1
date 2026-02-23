Param(
    [string]$NombreBase = "Devsu_QA_Entrega"
)

$ErrorActionPreference = "Stop"

$raiz = Split-Path -Parent $PSScriptRoot
$dist = Join-Path $raiz "dist"
$timestamp = Get-Date -Format "yyyyMMdd_HHmmss"
$zipPath = Join-Path $dist ("{0}_{1}.zip" -f $NombreBase, $timestamp)

if (!(Test-Path $dist)) {
    New-Item -ItemType Directory -Path $dist | Out-Null
}

$tempDir = Join-Path $dist ("tmp_entrega_{0}" -f $timestamp)
New-Item -ItemType Directory -Path $tempDir | Out-Null

$items = @(
    "src",
    "app",
    "bin",
    "gradle",
    "scripts",
    "build.gradle",
    "settings.gradle",
    "gradle.properties",
    "gradlew",
    "gradlew.bat",
    "serenity.properties",
    "README.md",
    "readme.txt",
    "conclusiones.txt",
    "build/reports",
    "build/karate-reports",
    "target/site/serenity",
    "karate-reports"
)

foreach ($item in $items) {
    $sourcePath = Join-Path $raiz $item
    if (Test-Path $sourcePath) {
        $destPath = Join-Path $tempDir $item
        $destParent = Split-Path -Parent $destPath
        if (!(Test-Path $destParent)) {
            New-Item -ItemType Directory -Path $destParent -Force | Out-Null
        }
        Copy-Item -Path $sourcePath -Destination $destPath -Recurse -Force
    }
}

if (Test-Path $zipPath) {
    Remove-Item $zipPath -Force
}

Compress-Archive -Path (Join-Path $tempDir "*") -DestinationPath $zipPath -Force
Remove-Item -Recurse -Force $tempDir

Write-Host "Entrega generada: $zipPath"
