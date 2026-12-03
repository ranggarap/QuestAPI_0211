# Arsitektur Aplikasi

Project ini menggunakan pola MVVM (Model-View-ViewModel) dengan pemisahan tanggung jawab sebagai berikut.

## Lapisan Aplikasi

### Model

Berisi kelas data yang digunakan bersama antara lapisan jaringan, repository, dan tampilan.

- `modeldata/DataSiswa.kt`: model utama data siswa yang diserialisasi dari JSON.
- `viewmodel/EntryViewModel.kt`: menyimpan `UIStateSiswa` dan `DetailSiswa` untuk kebutuhan form.

### View

Berisi composable Jetpack Compose untuk menampilkan antarmuka.

- `HalamanHome.kt`: daftar siswa.
- `EntrySiswaScreen.kt`: form tambah siswa.
- `HalamanDetail.kt`: detail siswa.
- `HalamanEdit.kt`: form edit siswa.
- `SiswaTopAppBar.kt`: top app bar yang dipakai bersama.

### ViewModel

Menjembatani View dengan Repository dan menyimpan state yang dibutuhkan tampilan.

- `HomeViewModel`: memuat daftar siswa dan mengelola status loading/error.
- `EntryViewModel`: mengelola input dan proses tambah siswa.
- `DetailViewModel`: memuat satu siswa dan proses hapus.
- `EditViewModel`: memuat data awal dan proses edit.

### Repository

Menjadi perantara antara ViewModel dan layanan jaringan.

- `RepositoryDataSiswa`: kontrak operasi data siswa.
- `JaringanRepositoryDataSiswa`: implementasi yang memanggil `ServiceApiSiswa`.

### Layanan API

- `ServiceApiSiswa`: deklarasi endpoint Retrofit.
- `ContainerApp`: menyediakan instance Retrofit, converter JSON, dan repository.
- `AplikasiDataSiswa`: kelas Application yang menyimpan container dependency.

### Navigasi

- `PetaNavigasi.kt`: NavHost dan seluruh rute aplikasi.
- `DestinasiHome`, `DestinasiEntry`, `DestinasiDetail`, `DestinasiEdit`: definisi rute.

## Alur Data

1. Composable meminta data melalui ViewModel.
2. ViewModel memanggil method pada Repository.
3. Repository memanggil ServiceApiSiswa menggunakan Retrofit.
4. Respons JSON diubah menjadi model `DataSiswa`.
5. ViewModel memperbarui state.
6. Compose melakukan rekomposisi dan menampilkan data terbaru.
