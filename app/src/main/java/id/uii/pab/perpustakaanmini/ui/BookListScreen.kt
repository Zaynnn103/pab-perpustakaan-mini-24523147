package id.uii.pab.perpustakaanmini.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.uii.pab.perpustakaanmini.model.Book

/**
 * Layar daftar book.
 *
 * @param books daftar book yang ditampilkan
 * @param isLoading true selama data sedang dimuat
 * @param onBookClick dipanggil dengan id book saat sebuah baris ditekan
 */
@Composable
fun BookListScreen(
    books: List<Book>,
    isLoading: Boolean,
    onBookClick: (Int) -> Unit
) {
    // TODO T1: Buat Column (fillMaxSize, padding 16.dp) berisi:
    //  - Text("Daftar Buku") dengan gaya MaterialTheme.typography.headlineSmall
    //  - LazyColumn yang menampilkan setiap book:
    //      * judul buku (fontWeight = FontWeight.Bold)
    //      * penulis di bawahnya: book.author, gaya bodySmall
    //      * baris dapat ditekan: Modifier.clickable { onBookClick(book.id) }
    //      * HorizontalDivider() di bawah setiap baris
    // TODO T2: Jika isLoading bernilai true, tampilkan CircularProgressIndicator()
    //  di tengah layar sebagai pengganti LazyColumn.
    //  Gunakan Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center).
}

