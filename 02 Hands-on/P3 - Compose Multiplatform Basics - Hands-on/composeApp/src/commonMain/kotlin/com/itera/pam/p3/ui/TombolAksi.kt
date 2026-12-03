package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Bagian 1 no. 3: satu composable berisi tiga varian tombol Material 3.
// Button = aksi utama (kotak penuh), OutlinedButton = aksi menengah (garis),
// TextButton = aksi ringan (teks saja, tanpa kotak).

@Composable
fun TombolAksi(onUtama: () -> Unit, onSekunder: () -> Unit, onRingan: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Button(onClick = onUtama, modifier = Modifier.fillMaxWidth()) {
            Text("Laporkan")
        }
        OutlinedButton(onClick = onSekunder, modifier = Modifier.fillMaxWidth()) {
            Text("Lihat Detail")
        }
        TextButton(onClick = onRingan, modifier = Modifier.fillMaxWidth()) {
            Text("Batal")
        }
    }
}
