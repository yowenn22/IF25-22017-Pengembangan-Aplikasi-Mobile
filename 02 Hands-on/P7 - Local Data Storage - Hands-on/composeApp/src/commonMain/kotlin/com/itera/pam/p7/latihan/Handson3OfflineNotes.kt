package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Hands-on 3: Offline-First — Tampilkan & Hapus Catatan
// Gunakan CatatanRepository dari Handson2Repository.kt (yang sudah kamu
// lengkapi) untuk menampilkan daftar catatan, form untuk
// menambah catatan baru, dan tombol hapus per item.
//
// Cara kerjanya offline-first: semua data dibaca dari database lokal
// (SQLDelight), bukan dari jaringan. Jadi tanpa internet pun daftar
// tetap tampil, dan catatan yang ditambahkan tetap ada setelah aplikasi
// ditutup lalu dibuka lagi.

@Composable
fun Handson3Screen(database: AppDatabase) {
    // 1. Repository dibuat sekali dan diingat, supaya tidak dibuat ulang
    //    setiap recomposition.
    val repository = remember { CatatanRepository(database) }
    // 2. Kumpulkan Flow dari getAll() sebagai state Compose. Setiap kali
    //    tabel Catatan berubah, Flow emit ulang dan layar ikut berubah.
    val catatanList by repository.getAll().collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 3: Offline Notes")

        // Form tambah catatan.
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                if (judul.isNotBlank()) {
                    repository.tambah(judul, isi)
                    // Kosongkan field setelah tersimpan, supaya jelas
                    // catatannya sudah masuk daftar.
                    judul = ""
                    isi = ""
                }
            }
        ) {
            Text("Tambah")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Tampilkan daftar. Kalau kosong, tampilkan teks penjelas,
        //    bukan layar kosong tanpa keterangan.
        //    CATATAN: di sini dipakai Column biasa, bukan LazyColumn.
        //    App.kt membungkus semua layar dengan
        //    Column(Modifier.verticalScroll(...)), dan LazyColumn di dalam
        //    container yang sudah scrollable membuat crash
        //    "Vertically scrollable component was measured with an
        //    infinity maximum height constraints". Column biasa aman
        //    karena ikut digulir oleh container luar.
        if (catatanList.isEmpty()) {
            Text("Belum ada catatan. Tambah catatan pertama di atas.")
        } else {
            Column {
                catatanList.forEach { catatan ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(catatan.judul)
                            Text(catatan.isi)
                        }
                        Button(onClick = { repository.hapus(catatan.id) }) {
                            Text("Hapus")
                        }
                    }
                }
            }
        }
    }
}
