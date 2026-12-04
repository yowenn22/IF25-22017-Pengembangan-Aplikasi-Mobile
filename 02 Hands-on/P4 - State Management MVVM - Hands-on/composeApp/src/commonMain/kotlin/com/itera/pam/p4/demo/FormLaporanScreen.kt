package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

// ===== Bagian 3.1 + 3.2: Layar yang membaca ViewModel =====
// View hanya menampilkan uiState dan meneruskan aksi pengguna.
// KolomTeks (stateless dari Bagian 2) dipakai ulang tanpa diubah.
@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bagian 3 — MVVM (FormLaporanScreen)", style = MaterialTheme.typography.titleMedium)
        Text("State di ViewModel: isi form tetap saat layar diputar.", style = MaterialTheme.typography.bodySmall)

        KolomTeks("Judul", state.judul, vm::ubahJudul)
        // Bagian 3.2: tampilkan pesan galat (judul minimal 3 huruf)
        state.pesanGalat?.let {
            Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
        Text("${state.judul.length} dari 40 karakter")

        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, vm::ubahDeskripsi)

        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}
