package com.itera.pam.p3.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan

// Bagian 3 no. 1: komponen dengan parameter supaya bisa dipakai ulang.
//  - laporan: wajib diisi
//  - ringkas: punya nilai bawaan (false) — kalau true, lokasi disembunyikan
//  - onKlik : lambda tanpa hasil; kartu tidak tahu apa yang terjadi saat
//             diketuk, pemanggilnya yang memutuskan (pola "bel pintu").
// Tiga cara pakai ada di layar demo (lihat App.kt -> DemoKartu).

@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(laporan.judul, fontWeight = FontWeight.Bold)
                if (!ringkas) Text(laporan.lokasi, color = Color.Gray)
            }
            LabelStatus(laporan.status)
        }
    }
}
