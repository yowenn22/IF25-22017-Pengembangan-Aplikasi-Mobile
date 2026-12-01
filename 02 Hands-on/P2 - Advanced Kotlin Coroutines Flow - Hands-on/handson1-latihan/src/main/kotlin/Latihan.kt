import kotlinx.coroutines.*

// Hands-on 1: Coroutines Dasar
// Tugas: Ambil data dari 2 sumber secara PARALEL menggunakan async/await,
// lalu gabungkan hasilnya. Total waktu eksekusi harus < 2 detik (bukan ~1800ms
// yang akan terjadi jika dijalankan secara sequential).

suspend fun fetchUserProfile(userId: String): String {
    delay(1000) // Simulasi network delay
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800) // Simulasi network delay
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    // TODO 1 (selesai): kedua fetch dijalankan PARALEL dengan async.
    // Keduanya langsung dijalankan bersamaan, tidak saling menunggu.
    val profileDeferred = async { fetchUserProfile("123") }
    val postsDeferred = async { fetchUserPosts("123") }

    // TODO 2 (selesai): tunggu kedua hasil dengan await(), lalu tampilkan.
    val profile = profileDeferred.await()
    val posts = postsDeferred.await()
    println(profile)
    println("Posts: $posts")

    val endTime = System.currentTimeMillis()
    // TODO 3 (selesai): waktu eksekusi mendekati 1000ms (durasi fetch TERLAMA),
    // bukan 1800ms (1000 + 800) seperti jika dijalankan sequential.
    println("Waktu: ${endTime - startTime}ms")
}
