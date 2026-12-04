package com.itera.pam.p4

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.demo.FormDanDaftarScreen
import com.itera.pam.p4.demo.FormLaporanKesalahanStateful
import com.itera.pam.p4.demo.FormLaporanRemember
import com.itera.pam.p4.demo.FormLaporanRememberSaveable
import com.itera.pam.p4.demo.FormLaporanScreen
import com.itera.pam.p4.demo.FormLaporanStateless
import com.itera.pam.p4.demo.FormLaporanVariabelBiasa
import com.itera.pam.p4.latihan.Handson1Screen
import com.itera.pam.p4.latihan.Handson2Screen
import com.itera.pam.p4.latihan.Handson3Screen

// Menu sederhana berbasis state (BUKAN Navigation Component — itu materi
// Pertemuan 5) untuk berpindah antar layar hands-on dan demo eksplorasi
// Bagian 1-3 (FormLaporan) dari Modul 04.
private enum class Screen(val label: String) {
    Menu("Menu"),

    // Hands-on (dikerjakan sesuai template TODO)
    Latihan1("Latihan 1 - Counter dengan State"),
    Latihan2("Latihan 2 - Form + State Hoisting"),
    Latihan3("Latihan 3 - Todo App + ViewModel"),

    // Demo Bagian 1: State (form yang tidak mau diketik)
    DemoVariabelBiasa("B1.1 - Form variabel biasa (BUG)"),
    DemoRemember("B1.2 - Form remember + mutableStateOf"),
    DemoRememberSaveable("B1.3 - Form rememberSaveable (rotasi)"),

    // Demo Bagian 2: State turun, event naik
    DemoStateless("B2 - KolomTeks stateless + Kosongkan"),
    DemoKesalahanStateful("B2.3 - Kesalahan: KolomJudul stateful"),

    // Demo Bagian 3: ViewModel dan MVVM
    DemoMvvm("B3 - FormLaporanScreen (MVVM)"),
    DemoFormDanDaftar("B3.4 - Form -> Daftar (PenyimpananLaporan)"),
}

@Composable
fun App() {
    MaterialTheme {
        // Navigasi menu memakai rememberSaveable supaya layar yang dipilih
        // tidak ikut kembali ke Menu saat rotasi — supaya perbandingan
        // remember vs rememberSaveable di dalam form bisa diamati.
        var screen by rememberSaveable { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                // Area konten diberi tinggi terbatas (weight) supaya LazyColumn
                // di dalam layar (daftar/todo) tidak diukur dengan tinggi tak hingga.
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    when (screen) {
                        Screen.Menu -> MenuScreen(onSelect = { screen = it })

                        // Hands-on
                        Screen.Latihan1 -> Handson1Screen()
                        Screen.Latihan2 -> Handson2Screen()
                        Screen.Latihan3 -> Handson3Screen()

                        // Demo Bagian 1
                        Screen.DemoVariabelBiasa -> FormLaporanVariabelBiasa()
                        Screen.DemoRemember -> FormLaporanRemember()
                        Screen.DemoRememberSaveable -> FormLaporanRememberSaveable()

                        // Demo Bagian 2
                        Screen.DemoStateless -> FormLaporanStateless()
                        Screen.DemoKesalahanStateful -> FormLaporanKesalahanStateful()

                        // Demo Bagian 3
                        Screen.DemoMvvm -> FormLaporanScreen()
                        Screen.DemoFormDanDaftar -> FormDanDaftarScreen()
                    }
                }
            }
        }
    }
}

// Menu daftar layar. Dibuat scrollable sendiri supaya tetap bisa diakses
// di layar pendek/landscape tanpa membuat tinggi konten tak hingga.
@Composable
private fun MenuScreen(onSelect: (Screen) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Text("Hands-on Pertemuan 4")
        Text("State Management (MVVM)")
        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
            Button(onClick = { onSelect(s) }) { Text(s.label) }
        }
    }
}
