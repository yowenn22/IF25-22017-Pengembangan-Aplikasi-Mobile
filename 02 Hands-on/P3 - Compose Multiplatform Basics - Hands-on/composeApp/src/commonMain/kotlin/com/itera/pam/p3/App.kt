package com.itera.pam.p3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.ui.BarisLokasi
import com.itera.pam.p3.ui.FotoLaporan
import com.itera.pam.p3.ui.GayaDaftar
import com.itera.pam.p3.ui.KartuLaporan
import com.itera.pam.p3.ui.LayarDaftar
import com.itera.pam.p3.ui.SapaanPelapor
import com.itera.pam.p3.ui.TombolAksi
import com.itera.pam.p3.ui.ulangi

// Menu sederhana berbasis state (BUKAN Navigation Component — itu materi
// Pertemuan 5) untuk berpindah antar layar latihan + demo komponen modul.
private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Latihan 1 - ProfileCard"),
    Latihan2("Latihan 2 - Login Form"),
    Latihan3("Latihan 3 - Product List"),

    // Demo komponen Modul 03 (jawaban tugas form):
    DemoSapaan("Demo - SapaanPelapor"),
    DemoTombol("Demo - TombolAksi"),
    DemoDaftar("Demo - LayarDaftar (3 gaya)"),
    DemoBaris("Demo - BarisLokasi (weight)"),
    DemoFoto("Demo - FotoLaporan (tukar urutan Box)"),
    DemoPadding("Demo - Modifier padding.background.padding"),
    DemoKartu("Demo - KartuLaporan (3 cara)"),
    DemoBanyak("Demo - 200 laporan: Column vs LazyColumn"),
}

// Data contoh laporan (LaporKampus, Modul 02).
private val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC tidak dingin", "GKU 2 R305", "https://x/foto2.jpg", StatusLaporan.Diproses("Pak Andi")),
    Laporan(3, "Kursi rusak", "Lab RPL", null, StatusLaporan.Selesai("Sudah diganti")),
    Laporan(4, "LCD berkedip", "GKU 3 R101", "https://x/foto4.jpg"),
    Laporan(5, "Pintu macet", "Gedung E L2", null, StatusLaporan.Diproses("Bu Sari")),
)

// 200 laporan contoh untuk perbandingan Column vs LazyColumn (Bagian 3 no. 3).
private val banyakLaporan = (1..200).map { i ->
    Laporan(
        id = i,
        judul = "Laporan ke-$i",
        lokasi = "Ruang ${100 + i}",
        fotoUrl = if (i % 3 == 0) "https://x/foto$i.jpg" else null,
        status = if (i % 5 == 0) StatusLaporan.Selesai("Beres") else StatusLaporan.Baru
    )
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                when (screen) {
                    Screen.Menu -> {
                        Text("Hands-on Pertemuan 3")
                        Text("Compose Multiplatform Basics")
                        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                            Button(onClick = { screen = s }) { Text(s.label) }
                        }
                    }

                    Screen.Latihan1 -> Handson1Screen()
                    Screen.Latihan2 -> Handson2Screen()
                    Screen.Latihan3 -> Handson3Screen()

                    // ===== Demo komponen Modul 03 =====
                    Screen.DemoSapaan -> SapaanPelapor(nama = "Rina")
                    Screen.DemoTombol -> TombolAksi(
                        onUtama = { println("Lapor!") },
                        onSekunder = { println("Detail!") },
                        onRingan = { println("Batal!") },
                    )

                    Screen.DemoDaftar -> Column {
                        GayaDaftar.entries.forEach { gaya ->
                            Text(gaya.label)
                            LayarDaftar(
                                semua = contohLaporan,
                                gaya = gaya,
                                modifier = Modifier.height(220.dp)
                            )
                        }
                    }

                    Screen.DemoBaris -> BarisLokasi(lokasi = "GKU 1 R201", waktu = "07.30")

                    Screen.DemoFoto -> Column {
                        Text("Foto dulu, label di atas (default):")
                        FotoLaporan(contohLaporan[0])
                        Text("Label dulu, foto menutupi label (tertukar):")
                        FotoLaporan(contohLaporan[0], fotoDiAtas = true)
                    }

                    Screen.DemoPadding -> Column {
                        Text("padding(16.dp).background(kuning).padding(8.dp):")
                        Box(
                            modifier = Modifier
                                .padding(16.dp)
                                .background(Color(0xFFFBC02D))
                                .padding(8.dp)
                        ) {
                            Text("Konten")
                        }
                    }

                    Screen.DemoKartu -> Column {
                        // Tiga cara memakai KartuLaporan (Bagian 3 no. 1):
                        KartuLaporan(laporan = contohLaporan[0]) // default
                        KartuLaporan(laporan = contohLaporan[0], ringkas = true) // tanpa lokasi
                        KartuLaporan(laporan = contohLaporan[0], onKlik = { println("Klik #1") }) // + aksi
                    }

                    Screen.DemoBanyak -> Column {
                        Text("Column + forEach (200 item)")
                        LayarDaftar(
                            semua = banyakLaporan,
                            pakaiLazy = false,
                            modifier = Modifier.height(260.dp)
                        )
                        Text("LazyColumn (200 item)")
                        LayarDaftar(
                            semua = banyakLaporan,
                            pakaiLazy = true,
                            modifier = Modifier.height(260.dp)
                        )
                    }
                }
            }
        }
    }
}
