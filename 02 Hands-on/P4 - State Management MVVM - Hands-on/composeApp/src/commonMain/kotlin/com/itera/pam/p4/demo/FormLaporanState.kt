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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Bagian 1.2: Perbaikan dengan remember + mutableStateOf =====
// mutableStateOf membuat Compose tahu ada perubahan (seperti papan skor),
// remember menjaga nilainya tidak kembali kosong saat dipanggil ulang.
// Hasilnya: huruf muncul di kolom dan penghitung ikut berubah.
// Kalau `remember` dihapus → `var judul by mutableStateOf("")`:
// Compose tetap tahu perubahannya, tapi setiap recomposition membuat state
// baru yang kosong lagi → kolom kembali kosong (jelaskan ini di jawaban).
@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }   // state yang diawasi Compose
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 1.2 — remember + mutableStateOf (BENAR)", style = MaterialTheme.typography.titleMedium)
        Text("Judul, lokasi, dan deskripsi semuanya state, jadi bisa diketik dan dihitung.", style = MaterialTheme.typography.bodySmall)

        KolomTeks("Judul", judul, onValueChange = { judul = it })
        Text("${judul.length} dari 40 karakter")

        KolomTeks("Lokasi", lokasi, onValueChange = { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, onValueChange = { deskripsi = it })

        Text("Pratinjau: $judul di $lokasi", style = MaterialTheme.typography.bodyMedium)
    }
}

// ===== Bagian 1.3: rememberSaveable (tahan rotasi layar) =====
// Di Android, saat layar diputar Activity dibuat ulang → nilai di `remember`
// ikut hilang. `rememberSaveable` menyimpan nilainya ke tempat yang selamat
// dari pembuatan ulang, lalu mengembalikannya ke wadah yang baru.
@Composable
fun FormLaporanRememberSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 1.3 — rememberSaveable (tahan rotasi)", style = MaterialTheme.typography.titleMedium)
        Text("Isi kolom bertahan setelah emulator diputar (Ctrl + panah kiri/kanan).", style = MaterialTheme.typography.bodySmall)

        KolomTeks("Judul", judul, onValueChange = { judul = it })
        KolomTeks("Lokasi", lokasi, onValueChange = { lokasi = it })
        Text("Pratinjau: $judul di $lokasi", style = MaterialTheme.typography.bodyMedium)
    }
}
