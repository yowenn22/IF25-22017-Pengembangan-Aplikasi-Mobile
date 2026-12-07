package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.latihan.CatatanRepository

// Solusi 2: SQLDelight Repository dipakai di layar
//
// CatatanRepository dipakai langsung dari paket latihan
// (com.itera.pam.p7.latihan) — tidak dibuat ulang di sini, supaya hanya
// ada satu definisi repository di proyek. Layar ini contoh pemakaiannya:
// menampilkan jumlah catatan dari Flow, menambah satu catatan contoh,
// dan menghapusnya lagi.

@Composable
fun Handson2ScreenSolusi(database: AppDatabase) {
    val repository = remember { CatatanRepository(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: SQLDelight Repository")
        Text("Jumlah catatan tersimpan: ${catatanList.size}")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { repository.tambah("Catatan contoh", "Ini catatan dari Solusi 2.") }) {
            Text("Tambah catatan contoh")
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Column biasa (bukan LazyColumn) karena App.kt sudah membungkus
        // layar dengan verticalScroll — LazyColumn di dalamnya crash
        // "infinity maximum height constraints". Lihat catatan di
        // Handson3OfflineNotes.kt.
        Column {
            catatanList.forEach { catatan ->
                Text("#${catatan.id} — ${catatan.judul}: ${catatan.isi}")
                Button(onClick = { repository.hapus(catatan.id) }) {
                    Text("Hapus")
                }
            }
        }
    }
}
