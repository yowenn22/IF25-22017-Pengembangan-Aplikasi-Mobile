package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 3.4: form tersambung ke layar daftar =====
// Satu layar demo yang berpindah antara FormLaporanScreen dan
// DaftarLaporanScreen lewat `if`. Form menambah ke PenyimpananLaporan,
// daftar membacanya lewat collectAsState — laporan baru langsung tampil.
//
// CATATAN (Bagian 4.4): perpindahan dengan `if` ini hanya sementara.
// Saat form terbuka, menekan tombol kembali Android menutup seluruh app,
// bukan kembali ke daftar. Ini diganti navigasi sungguhan di Modul 5.
@Composable
fun FormDanDaftarScreen() {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { diForm = !diForm }) {
            Text(if (diForm) "Lihat daftar" else "Buat laporan")
        }
        if (diForm) {
            FormLaporanScreen()
        } else {
            DaftarLaporanScreen(daftar)
        }
    }
}
