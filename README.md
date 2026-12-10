# Kuis PAB — Perpustakaan Mini (Starter)

Proyek starter untuk Kuis Pengembangan Aplikasi Bergerak (SIF502), studi kasus
**Perpustakaan Mini**. Baca naskah soal kuis sebelum mulai:
[Naskah-Soal-Perpustakaan-Mini.pdf](Naskah-Soal-Perpustakaan-Mini.pdf).

> Saat mengumpulkan, ganti seluruh isi README ini dengan jawaban yang diminta
> pada Bagian I naskah soal (maksimal 3 baris).

## Cara mengambil proyek

1. Tekan tombol **Use this template → Create a new repository** di kanan atas halaman ini.
2. Beri nama `pab-perpustakaan-mini-NIM` (ganti NIM dengan NIM Anda) dan pilih **Public**.
3. Clone repository milik Anda:

   ```bash
   git clone https://github.com/USERNAME/pab-perpustakaan-mini-NIM.git
   ```

4. Buka folder hasil clone di Android Studio, tunggu Gradle sync selesai, lalu jalankan.
   Layar masih kosong. Itu normal.
5. Buka **View → Tool Windows → TODO** untuk melihat semua bagian yang harus dikerjakan.

## Isi proyek

```
app/src/main/java/id/uii/pab/perpustakaanmini/
├── MainActivity.kt                ← ada TODO (T1, T2)
├── model/Book.kt                  ← SUDAH JADI, jangan diubah
├── data/BookData.kt               ← ada TODO (T1)
├── data/BookRepository.kt         ← ada TODO (T3)
├── ui/BookViewModel.kt            ← ada TODO (T2, T3)
├── ui/BookListScreen.kt           ← ada TODO (T1, T2)
├── ui/BookDetailScreen.kt         ← ada TODO (T1)
└── ui/theme/                      ← SUDAH JADI
```

## Aturan singkat

- Tulis kode hanya di bagian bertanda `// TODO`.
- Jangan mengubah `build.gradle.kts`, menambah library, atau menambah dependency.
- Aplikasi harus berjalan tanpa internet.
- Commit dan push ke repository Anda sebelum waktu kuis berakhir.
