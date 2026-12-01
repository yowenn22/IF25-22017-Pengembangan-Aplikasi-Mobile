// Hands-on 3: Sealed Class untuk State
// Tugas: Modelkan hasil pemanggilan network sebagai sealed class NetworkResult
// dengan 3 kemungkinan state: Loading, Success (membawa data), dan Error (membawa pesan).

// TODO 1 (selesai): sealed class — semua subclass harus dideklarasikan di file yang sama,
// sehingga compiler tahu semua kemungkinan dan `when` bisa exhaustive tanpa "else".
sealed class NetworkResult {
    // TODO 2 (selesai): Loading sebagai object (singleton, tanpa data tambahan).
    object Loading : NetworkResult()

    // TODO 3 (selesai): Success sebagai data class pembawa data.
    data class Success(val data: String) : NetworkResult()

    // TODO 4 (selesai): Error sebagai data class pembawa pesan.
    data class Error(val message: String) : NetworkResult()
}

fun describe(result: NetworkResult): String {
    // TODO 5 (selesai): when exhaustive tanpa "else" — kalau ada subclass baru
    // yang lupa ditangani, compiler langsung error.
    return when (result) {
        is NetworkResult.Loading -> "Sedang memuat..."
        is NetworkResult.Success -> "Berhasil: ${result.data}"
        is NetworkResult.Error -> "Gagal: ${result.message}"
    }
}

fun main() {
    println(describe(NetworkResult.Loading))
    println(describe(NetworkResult.Success("Data pengguna berhasil diambil")))
    println(describe(NetworkResult.Error("Koneksi terputus")))
}
