# Dokumentasi API

Aplikasi ini menggunakan backend PHP yang disiapkan terpisah dari repository Android. Seluruh respons menggunakan format JSON.

## Base URL

```text
http://10.0.2.2/umyTI/
```

Alamat tersebut digunakan dari emulator Android. `10.0.2.2` merupakan alamat host komputer dari dalam emulator.

## Endpoint

### 1. Mengambil daftar siswa

```http
GET bacateman.php
```

Contoh respons:

```json
[
  {
    "id": 1,
    "nama": "rangga",
    "alamat": "jogja",
    "telpon": "02937839919238"
  }
]
```

### 2. Menambah siswa

```http
POST insertTM.php
Content-Type: application/json
```

Contoh body:

```json
{
  "id": 0,
  "nama": "Nama Siswa",
  "alamat": "Alamat Siswa",
  "telpon": "08123456789"
}
```

Contoh respons:

```json
{
  "message": "Data berhasil ditambahkan"
}
```

### 3. Mengambil detail satu siswa

```http
GET baca1Teman.php?id=1
```

Contoh respons:

```json
{
  "id": 1,
  "nama": "rangga",
  "alamat": "jogja",
  "telpon": "02937839919238"
}
```

### 4. Mengubah data siswa

```http
PUT editTM.php?id=1
Content-Type: application/json
```

Contoh body:

```json
{
  "id": 1,
  "nama": "Nama Baru",
  "alamat": "Alamat Baru",
  "telpon": "08987654321"
}
```

Contoh respons:

```json
{
  "message": "Data berhasil di-update"
}
```

### 5. Menghapus data siswa

```http
DELETE deleteTM.php?id=1
```

Contoh respons:

```json
{
  "message": "Data berhasil dihapus"
}
```

## Pemetaan ke Retrofit

| Aksi | Method | Endpoint |
| --- | --- | --- |
| Daftar siswa | GET | `bacateman.php` |
| Tambah siswa | POST | `insertTM.php` |
| Detail siswa | GET | `baca1Teman.php?id={id}` |
| Edit siswa | PUT | `editTM.php?id={id}` |
| Hapus siswa | DELETE | `deleteTM.php?id={id}` |

Seluruh endpoint dideklarasikan pada `ServiceApiSiswa.kt` dan dipanggil melalui `RepositoryDataSiswa`.
