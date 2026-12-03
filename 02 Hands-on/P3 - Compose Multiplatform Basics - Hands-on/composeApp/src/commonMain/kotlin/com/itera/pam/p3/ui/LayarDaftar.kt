package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.ringkas

// Bagian 2 no. 1: satu layar, tiga varian penataan daftar (spacedBy,
// SpaceBetween, Center) — bisa dipilih lewat parameter `gaya`.
// Bagian 3 no. 2: daftar disaring (hanya belum Selesai) lalu diurutkan
// (terbaru = id terbesar di atas) SEBELUM ditampilkan.
// Bagian 3 no. 3: mode "banyak" membandingkan Column+forEach vs LazyColumn.

enum class GayaDaftar(val label: String) {
    SpacedBy("Arrangement.spacedBy(12.dp)"),
    SpaceBetween("Arrangement.SpaceBetween"),
    Center("Arrangement.Center"),
}

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    gaya: GayaDaftar = GayaDaftar.SpacedBy,
    pakaiLazy: Boolean = false,
    modifier: Modifier = Modifier,
) {
    // Mengolah daftar SEBELUM ditampilkan (Modul 03, Langkah 9):
    val tampil = semua
        .filter { it.status !is StatusLaporan.Selesai } // hanya yang belum selesai
        .sortedByDescending { it.id } // terbaru di atas

    if (pakaiLazy) {
        // LazyColumn hanya menyusun item yang terlihat di layar — cocok
        // untuk daftar panjang (200 laporan tetap ringan).
        LazyColumn(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = when (gaya) {
                GayaDaftar.SpacedBy -> Arrangement.spacedBy(12.dp)
                GayaDaftar.SpaceBetween -> Arrangement.SpaceBetween
                GayaDaftar.Center -> Arrangement.Center
            },
            contentPadding = PaddingValues(4.dp)
        ) {
            items(tampil) { laporan ->
                Text(laporan.ringkas())
            }
        }
    } else {
        // Column + forEach menyusun SEMUA item sekaligus, bahkan yang di
        // luar layar — berat kalau datanya banyak.
        Column(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = when (gaya) {
                GayaDaftar.SpacedBy -> Arrangement.spacedBy(12.dp)
                GayaDaftar.SpaceBetween -> Arrangement.SpaceBetween
                GayaDaftar.Center -> Arrangement.Center
            }
        ) {
            tampil.forEach { laporan ->
                Text(
                    laporan.ringkas(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
