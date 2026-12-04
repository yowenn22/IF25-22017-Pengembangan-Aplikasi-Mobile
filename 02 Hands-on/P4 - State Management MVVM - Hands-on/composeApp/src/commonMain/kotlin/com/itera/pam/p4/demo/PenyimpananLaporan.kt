package com.itera.pam.p4.demo

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Tempat penyimpanan sementara (Modul 6 diganti server/database).
// Dibaca oleh form (lewat ViewModel) dan layar daftar (lewat collectAsState),
// supaya laporan baru langsung muncul di daftar.
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String = "") {
        _daftar.update { lama ->
            lama + Laporan(id = lama.size + 1, judul = judul, lokasi = lokasi, deskripsi = deskripsi)
        }
    }
}
