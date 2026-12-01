# Andro Asas

Aplikasi Android berbasis **Kotlin** dan **Jetpack Compose (Material 3)** untuk autentikasi pengguna (Login dan Register) serta manajemen profil akun dengan penyimpanan **SQLite lokal** (`DatabaseHelper`).

## Fitur Utama

- **Masuk ke Akun (Login)**: validasi email dan kata sandi terhadap tabel `users` di SQLite, lengkap dengan toggle tampilkan/sembunyikan kata sandi.
- **Pendaftaran Akun (Register)**: validasi kolom wajib isi, format email (`@`), panjang kata sandi minimal 6 karakter, kecocokan konfirmasi kata sandi, dan pengecekan email duplikat.
- **Profil & Edit Data (`Detail Akun`)**: menampilkan avatar inisial nama, nama lengkap, email, nomor telepon, dan bio, serta mendukung pembaruan profil langsung ke SQLite.
- **Penyimpanan Sesi Lokal (`session`)**: menjaga status login tetap aktif meskipun aplikasi ditutup hingga pengguna menekan **Keluar Sesi**.

## Tampilan Aplikasi

| Masuk ke Akun | Pendaftaran Akun | Profil (`Detail Akun`) | Edit Profil |
|---|---|---|---|
| ![Login](screenshots/01-login.png) | ![Register](screenshots/02-register.png) | ![Profile](screenshots/03-profile.png) | ![Edit Profile](screenshots/04-profile-edit.png) |

## Struktur Project

- `app/src/main/java/com/example/andro_asas/MainActivity.kt`: titik masuk aplikasi, manajemen state layar (`LOGIN`, `REGISTER`, `PROFILE`), dan validasi input.
- `app/src/main/java/com/example/andro_asas/data/DatabaseHelper.kt`: pengelola database SQLite (`andro_asas.db`) dengan tabel `users` dan `session`.
- `app/src/main/java/com/example/andro_asas/ui/screens/`: komponen antarmuka `LoginScreen.kt`, `RegisterScreen.kt`, dan `ProfileScreen.kt`.
- `app/src/main/java/com/example/andro_asas/ui/theme/`: konfigurasi warna (`Color.kt`) dan tema Material 3 (`Theme.kt`).

## Cara Menjalankan ke HP (VS Code / PowerShell)

1. Hubungkan HP Android dengan **USB Debugging** aktif.
2. Jalankan salah satu cara berikut:
   - Tekan **`Ctrl + Shift + B`** di VS Code (`Build & Run on Phone`).
   - Atau jalankan di terminal PowerShell:
     ```powershell
     .\run-on-phone.ps1
     ```
