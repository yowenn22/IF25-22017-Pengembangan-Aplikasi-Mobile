package com.itera.pam.p3.ui

// Bagian 3 no. 4: fungsi versi sendiri yang menerima lambda (Int) -> Unit.
// Lambda disimpan sebagai parameter `aksi`, lalu dipanggil sekali per putaran
// dengan nomor putaran sebagai masukannya. Pemanggil yang menentukan
// aksinya — mirip pola onKlik di KartuLaporan.
//
// Contoh pemakaian:
//   ulangi(3) { println("Laporan ke-$it") }
//   -> Laporan ke-1
//      Laporan ke-2
//      Laporan ke-3

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}
