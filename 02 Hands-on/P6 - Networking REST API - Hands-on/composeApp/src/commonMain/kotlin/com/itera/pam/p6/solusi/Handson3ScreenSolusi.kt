package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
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

// Solusi 3: versi lengkap dari Latihan 3 — menampilkan UiState di Compose
// dengan Loading / Success / Error. Bedanya dengan Handson3Screen
// (latihan): ada tombol "Muat Ulang" di keadaan Success, supaya pengguna
// bisa mengambil ulang data tanpa harus pindah layar dulu. Logika state
// dan retry-nya sama persis: holder dari paket latihan, when yang
// exhaustive karena UiState adalah sealed interface.
@Composable
fun Handson3ScreenSolusi() {
    val holder = remember { UserListStateHolder() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        holder.load()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Loading/Error UI")
        Spacer(modifier = Modifier.height(8.dp))
        when (val s = state) {
            is UiState.Loading -> {
                CircularProgressIndicator()
                Text("Memuat data user...")
            }
            is UiState.Success -> {
                Text("Ditemukan ${s.users.size} user")
                Button(onClick = {
                    scope.launch { holder.load() }
                }) {
                    Text("Muat Ulang")
                }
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
                Text(s.message)
                Text("Periksa koneksi internet, lalu tekan tombol di bawah.")
                Button(onClick = {
                    scope.launch { holder.load() }
                }) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
