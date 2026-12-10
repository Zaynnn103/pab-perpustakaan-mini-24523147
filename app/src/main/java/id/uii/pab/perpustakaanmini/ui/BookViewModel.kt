package id.uii.pab.perpustakaanmini.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.uii.pab.perpustakaanmini.data.BookRepository
import id.uii.pab.perpustakaanmini.model.Book
import kotlinx.coroutines.launch

/**
 * ViewModel untuk mengelola state UI dan logika bisnis layar perpustakaan.
 * Menerapkan Constructor Injection untuk [BookRepository] (Prinsip OOP - Dependency Injection & Inversion of Control).
 */
class BookViewModel(
    private val repository: BookRepository = BookRepository()
) : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var books by mutableStateOf<List<Book>>(emptyList())
        private set

    /**
     * Memuat daftar buku secara asinkron dari repository.
     * Mengatur state [isLoading] dan memperbarui state [books].
     */
    fun loadBooks() {
        isLoading = true
        viewModelScope.launch {
            books = repository.getBooks()
            isLoading = false
        }
    }

    /**
     * Mencari dan mengembalikan buku berdasarkan [id].
     * @return [Book] jika ditemukan, atau `null` jika tidak ada.
     */
    fun getBookById(id: Int): Book? {
        return books.firstOrNull { it.id == id }
    }
}
