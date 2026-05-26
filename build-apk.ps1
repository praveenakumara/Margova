param(
    [switch]$SkipInstall
)

Write-Host "=== Margova APK Builder ===" -ForegroundColor Cyan
Write-Host ""

# IMPORTANT: Before building, update the API URL for your phone
Write-Host "IMPORTANT: Edit frontend/js/config.js before building!" -ForegroundColor Yellow
Write-Host "  - Phone on same WiFi as laptop: set your laptop's local IP"
Write-Host "    Example: http://192.168.1.100:8080"
Write-Host "  - Run 'ipconfig' on laptop to find your IP under 'IPv4 Address'"
Write-Host ""

# Check prerequisites
$hasNode = Get-Command node -ErrorAction SilentlyContinue
$hasJava = Get-Command java -ErrorAction SilentlyContinue
$hasAndroidHome = Test-Path Env:ANDROID_HOME

if (-not $hasNode) {
    Write-Host "ERROR: Node.js is required. Install from https://nodejs.org" -ForegroundColor Red
    exit 1
}

if (-not $hasAndroidHome) {
    Write-Host "WARNING: ANDROID_HOME not set. Install Android Studio first." -ForegroundColor Yellow
    Write-Host "  Download: https://developer.android.com/studio" -ForegroundColor Yellow
    Write-Host "  After install, set environment variable ANDROID_HOME to your SDK path." -ForegroundColor Yellow
    Write-Host ""
    $continue = Read-Host "Continue anyway? (y/N)"
    if ($continue -ne "y") { exit 1 }
}

# Install Capacitor if needed
if (-not $SkipInstall) {
    Write-Host "1. Installing Capacitor..." -ForegroundColor Green
    npm install @capacitor/core @capacitor/cli @capacitor/android

    if ($LASTEXITCODE -ne 0) {
        Write-Host "ERROR: npm install failed" -ForegroundColor Red
        exit 1
    }
}

# Build web assets
Write-Host "2. Ensuring web assets are ready..." -ForegroundColor Green

# Init Capacitor (idempotent)
if (-not (Test-Path "android")) {
    Write-Host "3. Adding Android platform..." -ForegroundColor Green
    npx cap init Margova com.margova.transport --webDir frontend
    npx cap add android
} else {
    Write-Host "3. Syncing Android platform..." -ForegroundColor Green
    npx cap sync android
}

# Open Android Studio
Write-Host "4. Opening Android Studio..." -ForegroundColor Green
Write-Host "   In Android Studio: Build > Build Bundle(s) / APK(s) > Build APK(s)"
Write-Host ""
npx cap open android

Write-Host ""
Write-Host "=== Done ===" -ForegroundColor Cyan
Write-Host "APK will be in: android/app/build/outputs/apk/debug/" -ForegroundColor Cyan
