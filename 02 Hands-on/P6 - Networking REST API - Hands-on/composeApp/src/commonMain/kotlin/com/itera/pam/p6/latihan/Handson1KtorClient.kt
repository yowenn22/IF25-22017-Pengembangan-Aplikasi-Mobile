package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: Ktor Client Dasar & GET Request
// Endpoint yang dipakai di seluruh hands-on Pertemuan 6:
// https://jsonplaceholder.typicode.com/users (fake REST API gratis untuk belajar,
// mengembalikan array JSON berisi data user).
//
// Isi JSON tiap user di endpoint ini lebih banyak dari DTO di bawah
// (ada username, address, phone, website, company), tapi itu tidak masalah:
// Json { ignoreUnknownKeys = true } membuat field yang tidak ada di DTO
// diabaikan saja saat decode.

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

// HttpClient dengan ContentNegotiation + json() supaya Ktor bisa otomatis
// decode response JSON menjadi objek Kotlin. Engine-nya tidak ditulis di
// sini: tiap platform sudah punya engine sendiri lewat dependensi
// (ktor-client-android di Android, ktor-client-cio di Desktop,
// ktor-client-darwin di iOS) — lihat composeApp/build.gradle.kts.
val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

// GET ke /users, lalu decode body-nya menjadi List<RemoteUser>.
suspend fun fetchUsers(): List<RemoteUser> {
    return client.get("https://jsonplaceholder.typicode.com/users").body()
}

@Composable
fun Handson1Screen() {
    // Contoh pemanggilan fetchUsers() dari Composable: tombol memanggilnya
    // lewat coroutine scope, hasilnya disimpan di state supaya tampilannya
    // ikut berubah. Versi yang lebih lengkap (pakai LazyColumn) ada di
    // Solusi 1.
    val scope = rememberCoroutineScope()
    var hasil by remember { mutableStateOf("Belum mengambil data. Tekan tombol di bawah.") }
    var sedangMemuat by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Button(
            onClick = {
                sedangMemuat = true
                scope.launch {
                    try {
                        val users = fetchUsers()
                        hasil = "Berhasil: ${users.size} user. Pertama: " +
                            "${users.firstOrNull()?.name} (${users.firstOrNull()?.email})"
                    } catch (e: Exception) {
                        hasil = "Gagal: ${e.message}"
                    } finally {
                        sedangMemuat = false
                    }
                }
            }
        ) {
            Text(if (sedangMemuat) "Memuat..." else "Ambil Data")
        }
        Text(hasil)
    }
}
