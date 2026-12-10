# Aplikasi Perpustakaan Mini (Kuis PAB)

Aplikasi Android berbasis **Jetpack Compose** dengan pola arsitektur **MVVM (Model-View-ViewModel)** yang menampilkan koleksi buku perpustakaan serta detail informasinya secara fully offline.

---

## 1. Layar yang Dibuat

1. **Layar Daftar Buku (`BookListScreen`)**
   - Menampilkan daftar koleksi buku yang tersedia (Judul & Penulis) menggunakan `LazyColumn` dan pembatas baris (`HorizontalDivider`).
   - Memiliki header modern bertema Material 3 `"📚 Daftar Buku"` dan tombol **"🔄 Muat Ulang"** untuk memicu pengambilan ulang data secara dinamis.
2. **Layar Loading (`Loading State`)**
   - Tampilan saat data sedang diambil secara asinkron dari repository (`isLoading = true`).
   - Menampilkan indikator `CircularProgressIndicator` di tengah layar selama 1 detik.
3. **Layar Detail Buku (`BookDetailScreen`)**
   - Menampilkan rincian informasi buku yang dipilih (Judul, Penulis, Tahun Terbit, dan Sinopsis).
   - Memiliki tombol navigasi **"← Kembali"** untuk kembali ke layar daftar utama.

---

## 2. Pembagian Komponen (UI, ViewModel, Repository)

- **UI Layer (Tampilan)**:
  - `BookListScreen.kt` — Komponen antarmuka daftar buku dan tombol muat ulang.
  - `BookDetailScreen.kt` — Komponen antarmuka detail lengkap informasi buku.
  - `MainActivity.kt` — Komponen entry point dan pengatur navigasi (`NavHost`).
- **ViewModel Layer (Logika State UI)**:
  - `BookViewModel.kt` — Mengelola state UI (`books` & `isLoading`), memicu coroutine pemuatan data, dan menyediakan logika pencarian `getBookById()`.
- **Repository / Data Layer (Sumber Data)**:
  - `BookRepository.kt` — Mengelola pemanggilan data dari data source dengan simulasi waktu tunggu.
  - `BookData.kt` — Menyimpan daftar data dummy (`dummyBooks`).
  - `Book.kt` — Data class model entity objek buku.

---

## 3. Penerapan Arsitektur MVVM (Model-View-ViewModel)

- **Model**: `Book.kt`, `BookData.kt`, dan `BookRepository.kt` sebagai penyedia dan pengelola data.
- **View**: `BookListScreen.kt`, `BookDetailScreen.kt`, dan `MainActivity.kt` sebagai tampilan deklaratif Compose yang mengamati state dan bereaksi terhadap aksi pengguna.
- **ViewModel**: `BookViewModel.kt` sebagai jembatan yang menghubungkan View dan Model, mengisolasi logika bisnis, serta menjaga state UI menggunakan `mutableStateOf` dan `viewModelScope`.
