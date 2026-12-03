package com.itera.pam.p3.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

// Modul 03, Langkah "composable pertama": fungsi yang menggambar UI.
// Aturan composable: diberi @Composable, dipanggil dari composable lain,
// tidak mengembalikan apa pun, nama PascalCase.

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp
    )
}
