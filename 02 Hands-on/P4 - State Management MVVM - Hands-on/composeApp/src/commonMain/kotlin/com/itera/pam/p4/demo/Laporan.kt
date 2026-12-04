package com.itera.pam.p4.demo

// Model laporan (dipakai bersama oleh form dan layar daftar).
// Sama seperti data class di Modul 2/3, ditambah deskripsi untuk field tambahan.
data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String = ""
)

// Tiga laporan contoh dari Modul 3 (dipakai sebagai isi awal PenyimpananLaporan).
val contohLaporan = listOf(
    Laporan(1, "Jalan rusak di GKU 2", "GKU 2 R305", "Lantai retak dan berlubang"),
    Laporan(2, "Lampu perpustakaan mati", "Perpustakaan ITERA", "Beberapa lampu padam"),
    Laporan(3, "AC ruang kelas tidak dingin", "GKU 1 R102", "AC menyala tapi tidak terasa")
)
