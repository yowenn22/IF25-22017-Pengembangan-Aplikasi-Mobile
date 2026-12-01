import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// Hands-on 3: StateFlow untuk Counter
// Tugas: Implementasikan counter sederhana menggunakan StateFlow.
// Counter harus bisa increment, decrement, dan reset.

class CounterManager {
    // MutableStateFlow internal — satu-satunya yang boleh diubah,
    // dan hanya bisa disentuh lewat fungsi di kelas ini.
    private val _count = MutableStateFlow(0)

    // Expose ke luar sebagai StateFlow read-only lewat asStateFlow(),
    // supaya pihak luar tidak bisa mengubah nilainya langsung.
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value += 1
    }

    fun decrement() {
        // Minimum 0: hanya dikurangi kalau nilainya masih di atas 0.
        if (_count.value > 0) _count.value -= 1
    }

    fun reset() {
        _count.value = 0
    }
}

fun main() = runBlocking {
    val counter = CounterManager()

    // Collect di background
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }

    delay(100)
    counter.increment() // Count: 1
    delay(100)
    counter.increment() // Count: 2
    delay(100)
    counter.decrement() // Count: 1
    delay(100)
    counter.reset()     // Count: 0
    delay(100)

    job.cancel()
}
