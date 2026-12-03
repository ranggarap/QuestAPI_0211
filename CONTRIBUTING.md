# Panduan Kontribusi

Terima kasih telah tertarik untuk berkontribusi pada project ini.

## Alur Kontribusi

1. Buat branch baru dari `master`.
2. Lakukan perubahan dengan cakupan yang jelas.
3. Pastikan project berhasil di-build.
4. Buat commit dengan pesan yang deskriptif dalam bahasa Indonesia.
5. Ajukan pull request atau push sesuai kebutuhan.

## Penamaan Branch

Gunakan nama branch yang menggambarkan perubahan, contoh:

```text
fitur/halaman-detail-siswa
perbaikan/validasi-form
dokumentasi/panduan-instalasi
```

## Format Pesan Commit

Gunakan kalimat bahasa Indonesia yang menjelaskan perubahan, contoh:

```text
Menambahkan halaman detail siswa
Memperbaiki validasi input pada form tambah siswa
Memperbarui dokumentasi endpoint API
```

## Sebelum Commit

Jalankan pemeriksaan berikut:

```bash
./gradlew assembleDebug
./gradlew lintDebug
./gradlew testDebugUnitTest
```

## Aturan Umum

- Jangan meng-commit folder build, file konfigurasi lokal, atau kredensial.
- Jaga konsistensi gaya kode Kotlin dan penamaan yang sudah ada.
- Perbarui dokumentasi bila menambah fitur atau mengubah endpoint.
- Satu commit sebaiknya berisi satu perubahan yang fokus.
