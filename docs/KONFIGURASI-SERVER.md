# Konfigurasi Server Lokal

Aplikasi Android membutuhkan backend PHP untuk mengelola data siswa. Backend tidak disertakan di dalam repository ini, tetapi harus disiapkan pada komputer yang menjalankan XAMPP.

## Kebutuhan Server

- XAMPP dengan Apache dan MySQL aktif.
- Database dengan nama `tiumy`.
- Tabel `teman` dengan kolom:

```sql
CREATE TABLE teman (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    alamat VARCHAR(255) NOT NULL,
    telpon VARCHAR(20) NOT NULL
);
```

## File PHP yang Dibutuhkan

Letakkan file berikut di dalam folder `C:\xampp\htdocs\umyTI\`:

- `koneksi.php`: konfigurasi koneksi database.
- `bacateman.php`: mengambil seluruh data siswa.
- `insertTM.php`: menambah data siswa.
- `baca1Teman.php`: mengambil detail satu siswa.
- `editTM.php`: mengubah data siswa.
- `deleteTM.php`: menghapus data siswa.

## Base URL

Nilai default pada project:

```text
http://10.0.2.2/umyTI/
```

Alamat tersebut dipakai saat aplikasi berjalan di emulator Android. Jika menggunakan perangkat fisik, ganti dengan alamat IP komputer pada jaringan lokal, misalnya:

```text
http://192.168.1.10/umyTI/
```

Base URL dapat diubah pada file:

```text
app/src/main/java/com/example/pertemuan11/repositori/ContainerApp.kt
```

## Cleartext Traffic

Manifest aplikasi sudah mengaktifkan `android:usesCleartextTraffic="true"` agar dapat mengakses server HTTP lokal pada masa pengembangan.
