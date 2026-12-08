package com.itera.pam.p9.latihan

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
import com.itera.pam.p9.hasCameraPermission

// Hands-on 2: Permission Check (Platform-Aware)
// `hasCameraPermission()` sudah diimplementasikan lewat expect/actual: cek
// ASLI di Android (ContextCompat.checkSelfPermission), stub `true` di
// iOS/Desktop karena model permission-nya berbeda dan di luar cakupan
// hands-on ini.
//
// Catatan: tombol di bawah ini hanya memeriksa ulang status izin, bukan
// memanggil API request permission asli (ActivityResultContracts) —
// request permission yang asli ada di LaporKampus Bagian 3 Minggu 8.

@Composable
fun Handson2Screen() {
    var cekUlang by remember { mutableStateOf(0) }
    // Dibaca ulang setiap kali `cekUlang` berubah, supaya tombol di bawah
    // benar-benar memeriksa status terbaru.
    val diizinkan = remember(cekUlang) { hasCameraPermission() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text("Status izin kamera: ${if (diizinkan) "DIBERIKAN" else "BELUM DIBERIKAN"}")
        Text(
            if (diizinkan) {
                "Izin kamera sudah diberikan, jadi tombol foto boleh dibuka."
            } else {
                "Izin kamera belum diberikan — minta izin dulu sebelum membuka kamera."
            }
        )
        Button(onClick = { cekUlang++ }) {
            Text("Periksa Ulang Izin")
        }
        Text("Di iOS/Desktop, hasCameraPermission() selalu mengembalikan true (stub).")
    }
}
