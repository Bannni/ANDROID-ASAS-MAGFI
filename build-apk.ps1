# Script build APK Android via VS Code Terminal
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path

Write-Host "Memulai proses build debug APK..." -ForegroundColor Cyan
.\gradlew.bat assembleDebug

if ($LASTEXITCODE -eq 0) {
    Write-Host "`nBUILD SUKSES!" -ForegroundColor Green
    Write-Host "File APK berlokasi di: app\build\outputs\apk\debug\app-debug.apk" -ForegroundColor Yellow
} else {
    Write-Host "`nBuild gagal. Periksa pesan error di atas." -ForegroundColor Red
}
