package com.itera.pam.p7.solusi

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
import com.itera.pam.p7.latihan.CatatanRepository

// Solusi 3: Offline Notes — versi lengkap Latihan 3
//
// Bedanya dengan Latihan 3: tiap item menampilkan id-nya juga
// (berguna saat mengecek urutan dan hasil hapus), dan tombol Tambah
// dinonaktifkan kalau judul masih kosong.

@Composable
fun Handson3ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepository(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Offline Notes")
        Text("Catatan tersimpan di database lokal, jadi tetap ada setelah aplikasi ditutup dan dibuka lagi — bahkan dalam mode pesawat.")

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
                repository.tambah(judul, isi)
                judul = ""
                isi = ""
            },
            enabled = judul.isNotBlank()
        ) {
            Text("Tambah")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Column biasa (bukan LazyColumn) karena App.kt sudah membungkus
        // layar dengan verticalScroll — lihat penjelasan di
        // Handson3OfflineNotes.kt.
        if (catatanList.isEmpty()) {
            Text("Belum ada catatan. Tambah catatan pertama di atas.")
        } else {
            Column {
                catatanList.forEach { catatan ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("#${catatan.id} — ${catatan.judul}")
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
