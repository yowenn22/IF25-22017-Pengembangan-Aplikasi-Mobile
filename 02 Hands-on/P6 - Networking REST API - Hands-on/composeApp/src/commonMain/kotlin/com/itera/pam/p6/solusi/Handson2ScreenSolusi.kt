package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p6.latihan.UiState
import com.itera.pam.p6.latihan.UserListStateHolder
import kotlinx.coroutines.launch

// Solusi 2: contoh penggunaan UserListStateHolder di Compose.
// Holder dan UiState dipakai langsung dari paket latihan
// (com.itera.pam.p6.latihan) — tidak dibuat ulang di sini, supaya hanya
// ada satu definisi UiState di proyek. UiState di sini sudah berupa
// sealed interface (tantangan Bagian 4 No. 2), jadi `when (state)`
// tetap exhaustive tanpa else.
@Composable
fun Handson2ScreenSolusi() {
    val holder = remember { UserListStateHolder() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        holder.load()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Repository & UiState")
        when (val s = state) {
            is UiState.Loading -> {
                CircularProgressIndicator()
                Text("Memuat data user...")
            }
            is UiState.Success -> {
                Text("Ditemukan ${s.users.size} user")
                LazyColumn {
                    items(s.users) { user ->
                        Column(modifier = Modifier.padding(vertical = 8.dp)) {
                            Text(user.name)
                            Text(user.email)
                        }
                    }
                }
            }
            is UiState.Error -> {
                // Pesan di sini sudah Bahasa Indonesia, karena load()
                // memakai pesanUntuk(e) — bukan pesan mentah exception.
                Text(s.message)
                Button(onClick = {
                    scope.launch { holder.load() }
                }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
