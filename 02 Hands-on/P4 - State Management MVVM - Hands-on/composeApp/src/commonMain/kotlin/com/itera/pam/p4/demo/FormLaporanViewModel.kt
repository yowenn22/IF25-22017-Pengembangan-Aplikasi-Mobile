package com.itera.pam.p4.demo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// ===== Bagian 3.1 + 3.4: ViewModel dengan StateFlow =====
// Pemilik state form. `_uiState` private (hanya ViewModel boleh mengubah),
// `uiState` publik bertipe StateFlow (hanya bisa dibaca).
class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }  // max 40 karakter

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return  // pengaman kedua
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800)  // Modul 6: diganti panggilan server
            // Bagian 3.4: simpan ke PenyimpananLaporan, lalu daftar ikut bertambah
            PenyimpananLaporan.tambah(
                _uiState.value.judul.trim(),
                _uiState.value.lokasi,
                _uiState.value.deskripsi.trim()
            )
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
