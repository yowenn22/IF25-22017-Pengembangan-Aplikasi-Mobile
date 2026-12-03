package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Bagian 2 no. 2: weight membagi ruang sisa Row secara proporsional.
// weight(2f) pada lokasi dan weight(1f) pada waktu => lokasi dapat 2/3
// lebar sisa, waktu 1/3. Angka weight itu RASIO, bukan dp.

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Place,
            contentDescription = "Lokasi laporan", // Bagian 1 no. 4: deskripsi utk screen reader
            tint = Color(0xFF8C1515)
        )

        // weight(2f): bagian lokasi paling lebar (2/3 ruang sisa)
        Text(
            text = lokasi,
            modifier = Modifier
                .weight(2f)
                .padding(start = 8.dp)
        )

        Icon(
            imageVector = Icons.Default.DateRange,
            contentDescription = "Waktu lapor",
            tint = Color.Gray
        )

        // weight(1f): bagian waktu lebih sempit (1/3 ruang sisa)
        Text(
            text = waktu,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        )
    }
}
