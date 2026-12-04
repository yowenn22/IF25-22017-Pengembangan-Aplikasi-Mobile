package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 3.4: Layar daftar laporan =====
// Membaca daftar yang dibagikan lewat PenyimpananLaporan. Setiap laporan
// baru dari form langsung muncul di sini. Simpel untuk sekarang (Modul 3);
// di Modul 5 dipakai navigasi sungguhan + id untuk halaman detail.
@Composable
fun DaftarLaporanScreen(daftar: List<Laporan>) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Daftar Laporan", style = MaterialTheme.typography.titleMedium)
        Text("${daftar.size} laporan", style = MaterialTheme.typography.bodySmall)

        LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
            items(daftar, key = { it.id }) { laporan ->
                Card(modifier = Modifier.padding(vertical = 4.dp).fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(laporan.judul, style = MaterialTheme.typography.titleSmall)
                        Text("📍 ${laporan.lokasi}", style = MaterialTheme.typography.bodySmall)
                        if (laporan.deskripsi.isNotBlank()) {
                            Text(laporan.deskripsi, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
