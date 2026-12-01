// Hands-on 2: Interface & Data Class
// Tugas: Buat interface Payable dengan fungsi calculateSalary(), lalu implementasikan
// lewat data class Employee. Manfaatkan fitur bawaan data class: toString(), equals(),
// dan copy().

interface Payable {
    // TODO 1 (selesai): fungsi abstrak calculateSalary() — tanpa body.
    fun calculateSalary(): Double
}

// TODO 2 (selesai): jadi data class (otomatis dapat equals/hashCode/toString/copy)
// dan mengimplementasikan Payable.
data class Employee(val name: String, val baseSalary: Double, val bonus: Double) : Payable {

    // TODO 3 (selesai): override calculateSalary() = baseSalary + bonus.
    override fun calculateSalary(): Double {
        return baseSalary + bonus
    }
}

fun main() {
    val alice = Employee("Alice", baseSalary = 5_000_000.0, bonus = 500_000.0)

    // TODO 4 (selesai): copy() hanya mengubah name, sisanya diwarisi dari alice.
    val bob = alice.copy(name = "Bob")

    println("Gaji ${alice.name}: ${alice.calculateSalary()}")
    println("Gaji ${bob.name}: ${bob.calculateSalary()}")

    // TODO 5 (selesai): aliceDuplicate dibuat dengan copy() tanpa perubahan,
    // lalu dibandingkan dengan == yang memakai equals() bawaan data class
    // (membandingkan ISI, bukan referensi).
    val aliceDuplicate = alice.copy()
    println("alice == aliceDuplicate? ${alice == aliceDuplicate}")

    // toString() bawaan data class mencetak semua property otomatis.
    println(alice)
}
