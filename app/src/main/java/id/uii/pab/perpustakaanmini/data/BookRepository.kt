package id.uii.pab.perpustakaanmini.data

import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.delay

/**
 * Repository yang bertanggung jawab mengelola akses dan pengolahan data buku (Data Layer).
 * Menerapkan prinsip OOP (Encapsulation & Single Responsibility Principle).
 */
class BookRepository {

    /**
     * Mengambil daftar buku dari data source dengan simulasi waktu tunggu jaringan.
     */
    suspend fun getBooks(): List<Book> {
        delay(1000L)
        return dummyBooks
    }
}
