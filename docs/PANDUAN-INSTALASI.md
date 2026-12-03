# Panduan Instalasi

## Prasyarat

- Android Studio versi terbaru.
- JDK sesuai kebutuhan Gradle.
- Android SDK dengan emulator atau perangkat fisik.
- XAMPP dengan Apache dan MySQL untuk backend.

## Langkah Menjalankan

1. Clone repository ini.

```bash
git clone https://github.com/ranggarap/QuestAPI_0211.git
```

2. Buka folder project menggunakan Android Studio.

3. Siapkan backend PHP pada XAMPP dan pastikan database `tiumy` sudah berisi tabel `teman`.

4. Sesuaikan base URL pada `ContainerApp.kt` jika alamat server berbeda.

5. Sinkronkan Gradle, lalu build project.

```bash
./gradlew assembleDebug
```

Pada Windows:

```powershell
.\gradlew.bat assembleDebug
```

6. Jalankan aplikasi pada emulator atau perangkat Android.

## Build dan Pengujian

Perintah yang dapat digunakan:

```bash
./gradlew assembleDebug
./gradlew lintDebug
./gradlew testDebugUnitTest
```

## Catatan

- Emulator Android menggunakan `10.0.2.2` untuk mengakses `localhost` komputer host.
- Pastikan Apache dan MySQL pada XAMPP dalam keadaan berjalan sebelum aplikasi dibuka.
- Jika daftar siswa gagal dimuat, periksa koneksi server dan gunakan tombol Retry.
