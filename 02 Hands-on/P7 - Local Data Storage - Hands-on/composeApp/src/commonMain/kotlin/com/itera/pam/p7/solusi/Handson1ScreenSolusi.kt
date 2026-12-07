package com.itera.pam.p7.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

// Solusi 1: Preferensi Sederhana
//
// Sama seperti Latihan 1 (read-modify-write pada tabel Preferensi),
// ditambah tombol "Tambah 1 lagi" supaya pola yang sama bisa dicoba
// tanpa harus menutup lalu membuka layar.

private const val KEY_JUMLAH_DIBUKA = "jumlah_dibuka"

@Composable
fun Handson1ScreenSolusi(database: AppDatabase) {
    var jumlah by remember { mutableStateOf(0L) }

    // Logika menaikkan angka dipisah ke fungsi lokal, supaya bisa
    // dipakai dua kali: sekali saat layar dibuka, sekali saat tombol ditekan.
    fun naikkanSekali() {
        val nilaiLama = database.preferensiQueries.selectByKey(KEY_JUMLAH_DIBUKA)
            .executeAsOneOrNull()?.toLongOrNull() ?: 0L
        val nilaiBaru = nilaiLama + 1
        database.preferensiQueries.upsert(KEY_JUMLAH_DIBUKA, nilaiBaru.toString())
        jumlah = nilaiBaru
    }

    LaunchedEffect(Unit) {
        naikkanSekali()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Preferensi Sederhana")
        Text("Aplikasi ini sudah dibuka: $jumlah kali")
        Text("Setiap kali layar ini dibuka, angkanya naik 1 — dan nilainya tersimpan di database, jadi tidak reset saat aplikasi ditutup.")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { naikkanSekali() }) {
            Text("Tambah 1 lagi")
        }
    }
}
