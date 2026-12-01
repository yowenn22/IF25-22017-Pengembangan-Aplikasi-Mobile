// Hands-on 1: Class & Inheritance
// Tugas: Buat hierarki class kendaraan menggunakan open class, primary constructor,
// dan override fungsi. Vehicle adalah base class, Car dan Motorcycle adalah turunannya.

// TODO 1 (selesai): Vehicle ditandai "open" agar bisa diturunkan.
open class Vehicle(val name: String, val maxSpeed: Int) {

    // TODO 2 (selesai): describe() ditandai "open" agar bisa di-override subclass.
    open fun describe(): String {
        return "$name dapat melaju hingga $maxSpeed km/h"
    }
}

// TODO 3 (selesai): Car turunan Vehicle, meneruskan name + maxSpeed = 180.
class Car(name: String, val numberOfDoors: Int) : Vehicle(name, maxSpeed = 180) {
    override fun describe(): String {
        return "${super.describe()} dan punya $numberOfDoors pintu"
    }
}

// TODO 4 (selesai): Motorcycle turunan Vehicle, meneruskan name + maxSpeed = 220.
class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, maxSpeed = 220) {
    override fun describe(): String {
        val keterangan = if (hasSidecar) "dengan sidecar" else "tanpa sidecar"
        return "${super.describe()} ($keterangan)"
    }
}

fun main() {
    val vehicles = listOf<Vehicle>(
        // TODO 5 (selesai): 1 instance Car dan 1 instance Motorcycle.
        Car("Toyota", numberOfDoors = 4),
        Motorcycle("Ninja", hasSidecar = false)
    )

    // Polymorphism: setiap elemen dipanggil lewat interface Vehicle,
    // tapi describe() yang jalan adalah versi milik subclass masing-masing.
    vehicles.forEach { println(it.describe()) }
}
