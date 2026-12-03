package com.itera.pam.p3.model

// Model LaporKampus dari Modul 02 — dipakai ulang di Pertemuan 3 untuk
// komponen ui/ (LabelStatus, FotoLaporan, KartuLaporan, LayarDaftar).

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?, // satu-satunya yang boleh kosong
    val status: StatusLaporan = StatusLaporan.Baru
)

sealed class StatusLaporan {
    data object Baru : StatusLaporan() // nggak bawa data
    data class Diproses(val petugas: String) : StatusLaporan() // bawa data petugas
    data class Selesai(val catatan: String) : StatusLaporan() // bawa data catatan
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"
