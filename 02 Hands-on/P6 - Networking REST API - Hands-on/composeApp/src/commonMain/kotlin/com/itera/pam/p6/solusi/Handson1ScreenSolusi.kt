package com.itera.pam.p6.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p6.latihan.RemoteUser
import com.itera.pam.p6.latihan.fetchUsers

// Solusi 1: contoh pemanggilan fetchUsers() dari Composable.
// Bedanya dengan Handson1Screen (latihan): layar ini langsung mengambil
// data begitu dibuka, tanpa menunggu tombol ditekan — pakai LaunchedEffect.
// Kalau gagal (misalnya mode pesawat), tampil pesan error, bukan crash.
@Composable
fun Handson1ScreenSolusi() {
    var users by remember { mutableStateOf<List<RemoteUser>?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            users = fetchUsers()
        } catch (e: Exception) {
            error = e.message ?: "Terjadi kesalahan"
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Ktor Client Dasar & GET Request")
        when {
            error != null -> Text("Gagal memuat data: $error")
            users == null -> {
                CircularProgressIndicator()
                Text("Memuat data user...")
            }
            else -> {
                Text("Berhasil: ${users!!.size} user")
                LazyColumn {
                    items(users!!) { user ->
                        Column(modifier = Modifier.padding(vertical = 8.dp)) {
                            Text(user.name)
                            Text(user.email)
                        }
                    }
                }
            }
        }
    }
}
