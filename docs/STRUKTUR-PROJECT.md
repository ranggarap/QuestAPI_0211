# Struktur Project

Berikut struktur utama project Android pada repository ini.

```text
Pertemuan11/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/pertemuan11/
│       │   ├── MainActivity.kt
│       │   ├── apiservice/
│       │   │   └── ServiceApiSiswa.kt
│       │   ├── modeldata/
│       │   │   └── DataSiswa.kt
│       │   ├── repositori/
│       │   │   ├── ContainerApp.kt
│       │   │   └── RepositoryDataSiswa.kt
│       │   ├── uicontroller/
│       │   │   ├── PetaNavigasi.kt
│       │   │   └── route/
│       │   │       ├── DestinasiNavigasi.kt
│       │   │       ├── DestinasiHome.kt
│       │   │       ├── DestinasiEntry.kt
│       │   │       ├── DestinasiDetail.kt
│       │   │       └── DestinasiEdit.kt
│       │   ├── view/
│       │   │   ├── HalamanHome.kt
│       │   │   ├── EntrySiswaScreen.kt
│       │   │   ├── HalamanDetail.kt
│       │   │   ├── HalamanEdit.kt
│       │   │   └── SiswaTopAppBar.kt
│       │   ├── viewmodel/
│       │   │   ├── HomeViewModel.kt
│       │   │   ├── EntryViewModel.kt
│       │   │   ├── DetailViewModel.kt
│       │   │   ├── EditViewModel.kt
│       │   │   └── PenyediaViewModel.kt
│       │   └── ui/theme/
│       │       ├── Color.kt
│       │       ├── Theme.kt
│       │       └── Type.kt
│       └── res/
│           ├── drawable/
│           ├── mipmap-*/
│           ├── values/
│           └── xml/
├── docs/
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## Keterangan Folder

- `app`: modul utama aplikasi Android.
- `apiservice`: deklarasi endpoint Retrofit.
- `modeldata`: model data yang dipakai lintas lapisan.
- `repositori`: implementasi akses data dan dependency container.
- `uicontroller`: konfigurasi navigasi dan definisi rute.
- `view`: seluruh layar dan komponen Jetpack Compose.
- `viewmodel`: pengelola state dan logika presentasi.
- `ui/theme`: konfigurasi tema Material 3.
- `res`: resource gambar, ikon, warna, dimensi, dan string.
- `docs`: dokumentasi project.
