<#
Downloads a Gradle distribution if missing and runs `gradle appRun`.
Run from project root: `powershell -ExecutionPolicy Bypass -File .\scripts\run-gradle.ps1`
#>

$gradleVersion = '7.6'
$distFile = "gradle-$gradleVersion-bin.zip"
$distUrl = "https://services.gradle.org/distributions/$distFile"
$installRoot = Join-Path $PSScriptRoot '.gradle'
$installDir = Join-Path $installRoot "gradle-$gradleVersion"

$testGradlePath = Join-Path $installDir 'bin\gradle.bat'
if (-not (Test-Path $testGradlePath)) {
    Write-Host "Gradle $gradleVersion not found - downloading..."
    if (-not (Test-Path $installRoot)) { New-Item -ItemType Directory -Path $installRoot | Out-Null }
    $zipPath = Join-Path $installRoot $distFile
    if (-not (Test-Path $zipPath)) {
        Invoke-WebRequest -Uri $distUrl -OutFile $zipPath -UseBasicParsing
    }
    Write-Host "Extracting Gradle..."
    Expand-Archive -LiteralPath $zipPath -DestinationPath $installRoot -Force
    Remove-Item $zipPath -Force
}

$gradleCmd = Join-Path $installDir 'bin\gradle.bat'
if (-not (Test-Path $gradleCmd)) {
    Write-Error "Gradle executable not found after extraction: $gradleCmd"
    exit 1
}

Write-Host "Starting Gradle appRun (this will stream logs)..."
Start-Process -FilePath $gradleCmd -ArgumentList 'appRun' -NoNewWindow -Wait
