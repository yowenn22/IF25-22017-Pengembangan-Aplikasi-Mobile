package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 1.1: Form yang TIDAK mau diketik (variabel biasa) =====
// `var judul = ""` adalah variabel biasa, bukan state Compose.
// Tekniknya: dalam `onValueChange` ditambahkan println(it) supaya kita bisa
// membuktikan nilainya SEBENARNYA berubah (di console), padahal di layar
// kolom tetap kosong — sebab Compose tidak diberi tahu ada perubahan.
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""   // variabel biasa BUKAN state
    var lokasi = ""  // variabel biasa BUKAN state

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 1.1 — variabel biasa (BUG)", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = judul,
            onValueChange = {
                judul = it
                println("onValueChange judul -> '$it'")  // terbukti di console
            },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judul.length} dari 40 karakter")

        OutlinedTextField(
            value = lokasi,
            onValueChange = {
                lokasi = it
                println("onValueChange lokasi -> '$it'")
            },
            label = { Text("Lokasi") },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            "Ketik \"AC\": kolom tetap kosong dan penghitung tetap 0, " +
                "walau console menampilkan 'A' lalu 'C'. " +
                "Ini karena variabel biasa tidak diawasi Compose → tidak ada recomposition.",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
