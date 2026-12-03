package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.label

// Bagian 2 no. 3: label status berwarna — warna sesuai status, memakai
// extension label() dari model (Modul 02) supaya teksnya konsisten.

@Composable
fun LabelStatus(status: StatusLaporan) {
    val warna: Color = when (status) {
        StatusLaporan.Baru -> Color(0xFF9E9E9E) // abu-abu
        is StatusLaporan.Diproses -> Color(0xFFFBC02D) // kuning
        is StatusLaporan.Selesai -> Color(0xFF43A047) // hijau
    }

    Text(
        text = status.label(),
        color = Color.White,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
