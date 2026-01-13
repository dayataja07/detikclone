# MaTask - Smart Task Management App

Aplikasi Android berbasis Kotlin yang dirancang untuk membantu pengguna mencatat, mengatur, dan menyelesaikan tugas harian secara lebih terorganisir dengan sinkronisasi cloud real-time.

Proyek ini dikembangkan untuk memenuhi Tugas Besar / Ujian Akhir Semester (UAS) Mata Kuliah Aplikasi Mobile 2.

## 👤 Identitas Pengembang

- **Nama 1:** Muhammad Taufiq Hidayat (2304411858) | 5F RPL 2
- **Prodi:** Informatika - Universitas Cokroaminoto Palopo
- **Tahun:** 2026

## 📱 Deskripsi Aplikasi

- **Nama Aplikasi:** MaTask
- **Aplikasi Rujukan:** [Google Tasks](https://play.google.com/store/apps/details?id=com.google.android.apps.tasks&pcampaignid=web_share)
- **MaTask** adalah aplikasi manajemen tugas yang memungkinkan pengguna untuk mengelola daftar pekerjaan mereka dalam berbagai kategori. Aplikasi ini mendukung fitur unggulan seperti **Offline Persistence** (tetap bisa input saat tidak ada internet) dan **Real-time Sync** (data otomatis sama di semua perangkat dengan satu akun). Selain itu, terdapat sistem pengingat cerdas yang akan memberi notifikasi saat tugas mendekati batas waktu (H-1 hingga detik deadline).

## 🛠️ Teknologi & Tools

- **Bahasa:** Kotlin
- **IDE:** Android Studio (Ladybug / Koala)
- **Database:** Firebase Firestore (Real-time Cloud Database)
- **Otentikasi:** Firebase Authentication (Email & Password)
- **Penyimpanan Lokal:** Firestore Offline Persistence
- **Minimum SDK:** Android 7.0 (Nougat)

## ✅ Fitur & Checklist Ujian (CRUD + Fragment)

Aplikasi ini telah memenuhi seluruh kriteria kelulusan UAS:

### 1. Otentikasi User (Firebase Auth)

- ✔️ Login & Register aman menggunakan Email.
- ✔️ Auto-login (sesi tersimpan) sehingga user tidak perlu login berulang kali.

### 2. Database & CRUD (Create, Read, Update, Delete)

- ✔️ **Create (Input):** Menambah tugas baru dengan batas waktu, deskripsi, dan kategori melalui Add Task BottomSheet.
- ✔️ **Read (Tampil):** Menampilkan daftar tugas berdasarkan kategori, daftar Favorit, dan tab khusus tugas **Lewat Waktu (Overdue)**.
- ✔️ **Update (Edit):** Mengubah judul, deskripsi, status selesai, atau memindahkan tugas antar kategori.
- ✔️ **Delete (Hapus):** Menghapus tugas secara permanen dari database dengan dialog konfirmasi.

### 3. Komponen Android

- ✔️ **Fragment:** Menggunakan Fragment untuk menampilkan daftar tugas pada setiap kategori (ViewPager2 + TabLayout).
- ✔️ **Intent:** Perpindahan antar halaman (Splash -> Login -> Home -> Detail).
- ✔️ **RecyclerView:** List tugas yang responsif dengan dukungan fitur _Drag and Drop_ untuk mengatur urutan.
- ✔️ **Notification (AlarmManager):** Notifikasi otomatis berbunyi sejak H-1 deadline hingga waktu habis, lengkap dengan tombol aksi langsung (Ditandai Selesai / Jadwal Ulang).

## 📸 Screenshots

Berikut adalah dokumentasi tampilan aplikasi:

|              Login               |            Dashboard (Home)            |               List Tugas               |
| :------------------------------: | :------------------------------------: | :------------------------------------: |
| ![Login](screenshots/Login.jpeg) | ![Dashboard](screenshots/Explore.jpeg) | ![List Tugas](screenshots/Daftar.jpeg) |
|        _(Halaman Login)_         |        _(Beranda/Daftar Tugas)_        |            _(Daftar Tugas)_            |

|                   Tambah Tugas                    |                Tambah Kategori                |                 Detail Tugas                  |
| :-----------------------------------------------: | :-------------------------------------------: | :-------------------------------------------: |
| ![Tambah Tugas](screenshots/Tambah%20Berita.jpeg) | ![Tambah Kategori](screenshots/Kategori.jpeg) | ![Detail Tugas](screenshots/Rekomendasi.jpeg) |
|                  _(Form Tambah)_                  |               _(Form Kategori)_               |               _(Detail & Edit)_               |

|        Notifikasi Pengingat        |               Profil               |                       Tentang                        |
| :--------------------------------: | :--------------------------------: | :--------------------------------------------------: |
| ![Notif](screenshots/Populer.jpeg) | ![Profil](screenshots/Profil.jpeg) | ![Tentang](screenshots/Login%20Via%20Google%20.jpeg) |
|       _(Pengingat Deadline)_       |         _(Halaman Profil)_         |                 _(Tentang Aplikasi)_                 |

_(Catatan: Semua gambar tersimpan di folder 'screenshots')_

## 🚀 Cara Menjalankan Aplikasi

1.  **Clone** repository ini ke laptop Anda:
    ```bash
    git clone https://github.com/dayataja07/detikclone.git
    ```
2.  Buka project di **Android Studio**.
3.  Pastikan file `google-services.json` (Firebase) sudah terhubung.
4.  **Sync Gradle** dan jalankan (**Run**) pada Emulator atau HP Fisik.

---

**Copyright © 2026 [Muhammad Taufiq Hidayat]. All Rights Reserved.**
