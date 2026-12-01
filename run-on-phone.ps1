# Script otomatis build, install, dan buka aplikasi langsung di HP
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path
$adb = "C:\Users\assya\AppData\Local\Android\Sdk\platform-tools\adb.exe"

Write-Host "1. Memeriksa koneksi HP via ADB..." -ForegroundColor Cyan
$devices = & $adb devices
$devices

if (-not ($devices -match "\tdevice")) {
    Write-Host "`nHP tidak terdeteksi! Pastikan kabel USB terhubung dan 'USB Debugging' aktif di HP." -ForegroundColor Yellow
    exit 1
}

Write-Host "`n2. Mengompilasi APK..." -ForegroundColor Cyan
.\gradlew.bat assembleDebug

if ($LASTEXITCODE -ne 0) {
    Write-Host "`nBuild gagal. Periksa pesan error di atas." -ForegroundColor Red
    exit 1
}

Write-Host "`n3. Memasang (install) APK ke HP..." -ForegroundColor Cyan
& $adb install -r "app\build\outputs\apk\debug\app-debug.apk"

Write-Host "`n4. Membuka aplikasi di HP..." -ForegroundColor Green
& $adb shell am start -n com.example.andro_asas/.MainActivity

Write-Host "`nSelesai! Aplikasi sudah muncul dan berjalan di layar HP Anda." -ForegroundColor Green
