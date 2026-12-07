package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Hands-on 2: Repository Pattern & Loading State
// Bungkus fetchUsers() (dari Handson1KtorClient.kt) di balik sebuah Repository,
// lalu buat state holder sederhana yang merepresentasikan status pengambilan
// data: Loading / Success / Error.
//
// Catatan desain: state holder ini sengaja berupa class biasa (bukan
// androidx.lifecycle.ViewModel) supaya hands-on ini tetap fokus ke konsep
// networking/repository — pola ViewModel yang lebih lengkap akan dipelajari
// di Pertemuan 4 (State Management MVVM).

class UserRepository {
    suspend fun getUsers(): List<RemoteUser> = fetchUsers()
}

// pesanUntuk: mengubah exception / kode status HTTP menjadi pesan Bahasa
// Indonesia yang bisa langsung ditampilkan di layar. Dipakai di load()
// saat fetch gagal, supaya layar Error tidak menampilkan pesan mentah
// dari exception (misalnya "Unable to resolve host ...").
//
// Pemetaan yang dipakai:
// - 404            -> "Tidak ditemukan"
// - 401            -> sesi habis, minta login lagi
// - 403            -> "Akses ditolak"
// - 5xx            -> "Server sedang bermasalah, coba lagi nanti"
// - gagal koneksi  -> "Tidak ada koneksi internet"
// - selain itu     -> pesan bawaan exception, atau "Terjadi kesalahan"
fun pesanUntuk(e: Throwable): String {
    if (e is ClientRequestException) {
        return when (e.response.status.value) {
            404 -> "Tidak ditemukan"
            401 -> "Sesi habis, silakan login lagi"
            403 -> "Akses ditolak"
            else -> "Permintaan gagal (kode ${e.response.status.value})"
        }
    }
    if (e is ServerResponseException) {
        return "Server sedang bermasalah, coba lagi nanti"
    }
    // Ktor tidak selalu membungkus gagal koneksi dalam tipe exception yang
    // sama di semua platform, jadi yang dicek adalah isi pesannya.
    // Mode pesawat di Android biasanya menghasilkan
    // "Unable to resolve host \"jsonplaceholder.typicode.com\"".
    val pesan = e.message.orEmpty()
    if ("Unable to resolve host" in pesan ||
        "Network is unreachable" in pesan ||
        "No address associated" in pesan ||
        "Failed to connect" in pesan
    ) {
        return "Tidak ada koneksi internet"
    }
    return e.message ?: "Terjadi kesalahan"
}

// Tantangan (Bagian 4 No. 2): UiState diubah dari sealed class menjadi
// sealed interface. Yang berubah karena itu:
// - Tiap turunan ditulis `: UiState`, bukan `: UiState()` — interface
//   tidak punya constructor, jadi tidak ada tanda kurung.
// - `data object Loading` tetap bisa dipakai, karena object boleh
//   mengimplementasikan interface.
// - `when (state)` di Handson3 tetap exhaustive tanpa else, karena
//   compiler tetap tahu semua turunan UiState ada di file ini.
// - Kalau nanti ditambah keadaan keempat (misalnya Kosong, seperti
//   tantangan di Bagian 3), compiler langsung menunjuk semua `when`
//   yang belum menangani keadaan baru itu.
sealed interface UiState {
    data object Loading : UiState
    data class Success(val users: List<RemoteUser>) : UiState
    data class Error(val message: String) : UiState
}

class UserListStateHolder(
    private val repository: UserRepository = UserRepository()
) {
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    suspend fun load() {
        _state.value = UiState.Loading
        try {
            val users = repository.getUsers()
            _state.value = UiState.Success(users)
        } catch (e: Exception) {
            _state.value = UiState.Error(pesanUntuk(e))
        }
    }
}

@Composable
fun Handson2Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Repository Pattern & Loading State")
        Text("load() sudah lengkap: Loading -> try fetch -> Success/Error. Lihat Solusi 2 untuk contoh penggunaannya di Compose.")
    }
}
