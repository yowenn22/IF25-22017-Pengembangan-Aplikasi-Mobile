package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 2.1 + 2.2: State turun, event naik + tombol Kosongkan =====
// KolomTeks (stateless) dipakai untuk judul, lokasi, dan deskripsi.
// State semuanya dipegang FormLaporan (satu-satunya pemilik), jadi tombol
// Kosongkan cukup mengubah state di sini — KolomTeks tidak perlu diubah.
@Composable
fun FormLaporanStateless() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 2 — KolomTeks stateless + Kosongkan", style = MaterialTheme.typography.titleMedium)
        Text("State turun (value), event naik (onValueChange). Satu KolomTeks untuk tiga field.", style = MaterialTheme.typography.bodySmall)

        KolomTeks("Judul", judul, onValueChange = { judul = it })
        KolomTeks("Lokasi", lokasi, onValueChange = { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, onValueChange = { deskripsi = it })

        Text("Pratinjau: $judul di $lokasi", style = MaterialTheme.typography.bodyMedium)

        Button(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) {
            Text("Kosongkan")
        }
    }
}

// ===== Bagian 2.3: Kesalahan umum yang DISENGAJA — komponen stateful =====
// KolomJudulStateful menyimpan state-nya sendiri (terkunci di dalam).
// Akibatnya, dari luar (parent) TIDAK bisa membaca/mengosongkannya.
// Bandingkan dengan KolomTeks yang stateless: tombol Kosongkan bisa
// mengosongkannya karena state dipegang parent.
@Composable
fun KolomJudulStateful(label: String) {
    var teks by remember { mutableStateOf("") }   // state TERSEMBUNYI di dalam
    OutlinedTextField(
        value = teks,
        onValueChange = { teks = it },
        label = { Text(label) }
    )
}

// Layar yang menunjukkan "kesalahan": dua kolom stateful + satu tombol Kosongkan
// yang TIDAK bisa mengosongkannya (state-nya tidak bisa diakses dari sini).
@Composable
fun FormLaporanKesalahanStateful() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 2.3 — kesalahan disengaja: KolomJudul stateful", style = MaterialTheme.typography.titleMedium)
        Text("Tombol Kosongkan tidak berfungsi, karena state terkunci di dalam KolomJudulStateful.", style = MaterialTheme.typography.bodySmall)

        KolomJudulStateful("Judul")
        KolomJudulStateful("Lokasi")

        Button(onClick = {
            // Tidak bisa: judul/lokasi disimpan di dalam KolomJudulStateful,
            // bukan di sini. Tombol ini tidak punya akses ke state-nya.
        }) {
            Text("Kosongkan (tidak berfungsi)")
        }
    }
}
