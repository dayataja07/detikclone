# DetikClone - Aplikasi Portal Berita

Aplikasi berita berbasis Android Kotlin yang terinspirasi dari detikcom. Aplikasi ini memungkinkan pengguna untuk membaca, menambah, dan menghapus berita, dengan dukungan sinkronisasi cloud secara real-time.

Proyek ini dikembangkan untuk memenuhi Tugas Besar / Ujian Akhir Semester (UAS) Mata Kuliah Pemrograman Aplikasi Mobile.

## 👤 Identitas Pengembang

- **Nama:** Muhammad Taufiq Hidayat (2304411858)
- **Kelas:** 5F RPL 2
- **Prodi:** Informatika - Universitas Cokroaminoto Palopo
- **Tahun:** 2024

## 📱 Deskripsi Aplikasi

- **Nama Aplikasi:** DetikClone
- **Aplikasi Rujukan:** [detikcom](https://play.google.com/store/apps/details?id=com.detik.app)
- **DetikClone** adalah aplikasi portal berita yang memungkinkan pengguna untuk menjelajahi berita dalam berbagai kategori. Aplikasi ini mendukung fitur-fitur unggulan seperti otentikasi pengguna (Email & Google Sign-In) dan manajemen konten berita yang terhubung dengan database cloud, lengkap dengan notifikasi untuk berita terbaru.

## 🛠️ Teknologi & Tools

- **Bahasa:** Kotlin
- **IDE:** Android Studio (Hedgehog / Iguana)
- **Database:** Firebase Realtime Database
- **Otentikasi:** Firebase Authentication (Email/Password & Google Sign-In)
- **Penyimpanan File:** Firebase Storage
- **Minimum SDK:** Android 7.0 (Nougat)

## ✅ Fitur & Checklist Ujian (CRUD + Fragment)

Aplikasi ini telah memenuhi seluruh kriteria kelulusan UAS:

### 1. Otentikasi User (Firebase Auth)

- ✔️ **Login & Register** aman menggunakan Email/Password dan Google Sign-In.
- ✔️ **Auto-login** (sesi tersimpan) sehingga pengguna tidak perlu login berulang kali.
- ✔️ **Logout** yang membersihkan sesi Firebase dan Google Sign-In.

### 2. Database & CRUD (Create, Read, Update, Delete)

- ✔️ **Create (Input):** Menambah berita baru (judul & konten) melalui halaman khusus yang diakses via Floating Action Button.
- ✔️ **Read (Tampil):** Menampilkan daftar berita secara real-time dari Firebase di halaman utama.
- ✔️ **Delete (Hapus):** Menghapus berita secara permanen dari database melalui tombol hapus pada setiap item berita.

### 3. Komponen Android

- ✔️ **Fragment:** Menggunakan arsitektur Single-Activity dengan multiple Fragment untuk setiap halaman utama (Home, Explore, Category, Video, Profile).
- ✔️ **Intent:** Perpindahan antar `Activity` (Splash -> Main -> Login/Register/Create Article).
- ✔️ **RecyclerView:** Digunakan secara ekstensif untuk menampilkan daftar berita yang dinamis.
- ✔️ **Service & Notification:** Sebuah `Service` berjalan di latar belakang untuk mendengarkan berita baru dan memunculkan **notifikasi** secara real-time.
- ✔️ **ViewPager2 + TabLayout:** Digunakan di halaman "Home" untuk navigasi berita berdasarkan kategori.

## 📸 Screenshots

Berikut beberapa tampilan aplikasi (semua file ada di folder `screenshots`):

|              Login               |                        Login (Google)                        |                 Buat Akun                  |               Dashboard                |
| :------------------------------: | :----------------------------------------------------------: | :----------------------------------------: | :------------------------------------: |
| ![Login](screenshots/Login.jpeg) | ![Login Google](screenshots/Login%20Via%20Google%20%20.jpeg) | ![Buat Akun](screenshots/Buat%20Akun.jpeg) | ![Dashboard](screenshots/Explore.jpeg) |

|               Daftar               |                Tambah Berita                |                Kategori                |                 Rekomendasi                  |
| :--------------------------------: | :-----------------------------------------: | :------------------------------------: | :------------------------------------------: |
| ![Daftar](screenshots/Daftar.jpeg) | ![Tambah](screenshots/Tambah%20Berita.jpeg) | ![Kategori](screenshots/Kategori.jpeg) | ![Rekomendasi](screenshots/Rekomendasi.jpeg) |

|               Populer                |                Terupdate                 |               Profil               |              Video               |
| :----------------------------------: | :--------------------------------------: | :--------------------------------: | :------------------------------: |
| ![Populer](screenshots/Populer.jpeg) | ![Terupdate](screenshots/Terupdate.jpeg) | ![Profil](screenshots/Profil.jpeg) | ![Video](screenshots/Video.jpeg) |

|                Lifestyle                 |                   (Catatan)                    |
| :--------------------------------------: | :--------------------------------------------: |
| ![Lifestyle](screenshots/Lifestyle.jpeg) | Semua gambar tersimpan di folder `screenshots` |

## 🚀 Cara Menjalankan Aplikasi

1.  **Clone** repository ini ke komputer Anda:
    ```bash
    git clone https://github.com/dayataja07/detikclone.git
    ```
2.  Buka project di **Android Studio**.
3.  Pastikan file `google-services.json` Anda yang valid sudah ditempatkan di dalam folder `app/`.
4.  **Sync Gradle** dan jalankan (**Run**) pada Emulator atau perangkat Android fisik.

---

**Copyright © 2024 [Muhammad Taufiq Hidayat]. All Rights Reserved.**
