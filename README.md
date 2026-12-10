# Aplikasi Perpustakaan Mini (Kuis PAB)

1. **Layar yang Dibuat:** Aplikasi Android berbasis **Jetpack Compose** secara *offline* dengan 3 tampilan utama, yaitu Daftar Buku (`BookListScreen` dengan `LazyColumn` dan tombol muat ulang), Loading State (`CircularProgressIndicator` 1 detik), serta Detail Buku (`BookDetailScreen` lengkap dengan sinopsis dan tombol kembali).
2. **Pembagian Komponen:** Terdiri dari **UI Layer** (`BookListScreen.kt`, `BookDetailScreen.kt`, `MainActivity.kt` dengan `NavHost`), **ViewModel Layer** (`BookViewModel.kt` untuk state `books`, `isLoading`, dan `getBookById()`), serta **Repository/Data Layer** (`BookRepository.kt`, `BookData.kt`, `Book.kt`).
3. **Penerapan Arsitektur MVVM:** **Model** (`Book`, `BookData`, `BookRepository`) menyediakan data, **View** (`BookListScreen`, `BookDetailScreen`, `MainActivity`) menampilkan UI deklaratif, dan **ViewModel** (`BookViewModel`) menghubungkan keduanya sekaligus menjaga state menggunakan `mutableStateOf` dan `viewModelScope`.
<img width="307" height="686" alt="Screenshot 2026-12-10 132041" src="https://github.com/user-attachments/assets/219d3464-7dff-4ad7-ae5d-b711ba0ab04d" />
<img width="308" height="683" alt="Screenshot 2026-12-10 132016" src="https://github.com/user-attachments/assets/dea49704-b005-4856-8ab0-a609611b5a28" />
<img width="310" height="688" alt="Screenshot 2026-12-10 132030" src="https://github.com/user-attachments/assets/3b86e2dc-982d-4d75-8bf9-2be789ab97ae" />

