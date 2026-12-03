# Alur Penggunaan Aplikasi

## 1. Membuka aplikasi

Saat aplikasi dibuka, `HomeScreen` ditampilkan dan `HomeViewModel` otomatis memuat daftar siswa dari endpoint `bacateman.php`.

Kondisi yang mungkin muncul:

- Loading: ditampilkan gambar loading.
- Success: daftar siswa ditampilkan dalam bentuk kartu.
- Error: ditampilkan pesan gagal dan tombol Retry.

## 2. Menambah siswa

1. Tekan tombol tambah (ikon plus) pada halaman Home.
2. Isi nama, alamat, dan nomor telepon.
3. Tombol Submit hanya aktif jika seluruh field terisi.
4. Setelah Submit berhasil, aplikasi kembali ke Home dan daftar dimuat ulang.

## 3. Melihat detail siswa

1. Tekan salah satu kartu siswa pada daftar.
2. Aplikasi membuka halaman Detail Siswa.
3. Data diambil dari endpoint `baca1Teman.php?id={id}`.
4. Halaman menampilkan nama, alamat, dan nomor telepon.
5. Jika gagal memuat, tombol Retry dapat digunakan untuk mencoba lagi.

## 4. Mengubah data siswa

1. Dari halaman Detail, tekan tombol Edit.
2. Form edit akan terisi data siswa yang dipilih.
3. Ubah data yang diperlukan, lalu tekan Submit.
4. Setelah berhasil, aplikasi kembali ke Home dan daftar dimuat ulang.

## 5. Menghapus data siswa

1. Dari halaman Detail, tekan tombol Hapus.
2. Dialog konfirmasi akan muncul.
3. Pilih Ya untuk menghapus atau Tidak untuk membatalkan.
4. Setelah berhasil dihapus, aplikasi kembali ke Home dan daftar dimuat ulang.
