# Panduan Pengujian

Dokumen ini berisi skenario pengujian manual untuk memastikan seluruh fitur aplikasi berjalan dengan baik.

## Pengujian Build

| No | Perintah | Hasil yang Diharapkan |
| --- | --- | --- |
| 1 | `gradlew assembleDebug` | Build berhasil dan APK dihasilkan |
| 2 | `gradlew lintDebug` | Tidak ada error lint |
| 3 | `gradlew testDebugUnitTest` | Seluruh unit test lulus |

## Pengujian Fungsional

| No | Skenario | Langkah | Hasil yang Diharapkan |
| --- | --- | --- | --- |
| 1 | Menampilkan daftar siswa | Buka aplikasi | Daftar siswa tampil atau pesan error dengan tombol Retry |
| 2 | Menambah siswa | Tekan tombol plus, isi form, tekan Submit | Data tersimpan dan muncul pada daftar |
| 3 | Validasi form | Kosongkan salah satu field | Tombol Submit tidak aktif |
| 4 | Melihat detail | Tekan salah satu kartu siswa | Halaman detail menampilkan nama, alamat, dan telepon |
| 5 | Retry detail | Matikan server, buka detail, nyalakan server, tekan Retry | Data detail berhasil dimuat |
| 6 | Mengubah data | Dari detail tekan Edit, ubah data, tekan Submit | Data berubah dan daftar dimuat ulang |
| 7 | Menghapus data | Dari detail tekan Hapus, pilih Ya | Data terhapus dan daftar dimuat ulang |
| 8 | Membatalkan hapus | Dari detail tekan Hapus, pilih Tidak | Dialog tertutup dan data tetap ada |
| 9 | Navigasi kembali | Tekan tombol back pada top app bar | Kembali ke halaman sebelumnya atau Home |

## Pengujian Error

- Matikan Apache, lalu buka aplikasi. Home harus menampilkan status error dan tombol Retry.
- Gunakan id siswa yang tidak ada pada endpoint detail. Aplikasi harus menampilkan status error tanpa crash.
- Pastikan aplikasi tidak menampilkan layar kosong saat proses pemuatan data berlangsung.
