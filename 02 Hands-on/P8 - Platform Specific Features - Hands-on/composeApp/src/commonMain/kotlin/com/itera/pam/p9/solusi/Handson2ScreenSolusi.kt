package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.hasCameraPermission

// Solusi 2: Permission Check (Platform-Aware)
// Status dibaca dari hasCameraPermission() dan bisa diperiksa ulang.
// Tombol di sini sengaja hanya memeriksa ulang, bukan meminta izin sungguhan
// (request permission asli memakai ActivityResultContracts — itu ada di
// LaporKampus Bagian 3 Minggu 8, bukan di hands-on ini).

@Composable
fun Handson2ScreenSolusi() {
    var cekUlang by remember { mutableStateOf(0) }
    val diizinkan = remember(cekUlang) { hasCameraPermission() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Permission Check")
        Text("Platform: ${getPlatformName()}")
        Text("Status izin kamera: ${if (diizinkan) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(
            if (diizinkan) {
                "Izin sudah diberikan — kamera boleh dibuka."
            } else {
                "Izin belum diberikan — minta izin dulu. Kalau ditolak dua kali, " +
                    "dialog sistem tidak muncul lagi dan pengguna harus lewat Pengaturan."
            }
        )
        Button(onClick = { cekUlang++ }) {
            Text("Periksa Ulang Izin")
        }
        Text("Catatan: di iOS/Desktop, hasCameraPermission() adalah stub yang selalu true.")
    }
}
