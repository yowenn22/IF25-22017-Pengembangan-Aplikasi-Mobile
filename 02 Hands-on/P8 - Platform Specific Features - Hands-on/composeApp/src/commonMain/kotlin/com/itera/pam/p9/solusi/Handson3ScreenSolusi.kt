package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.di.GreetingRepository
import org.koin.compose.koinInject

// Solusi 3 (pemanasan Pertemuan 9): Dependency Injection dengan Koin
// Repository diambil lewat koinInject — bukan dibuat langsung dengan
// GreetingRepositoryImpl() — supaya yang dipakai layar ini adalah instance
// yang didaftarkan di appModule dan bisa diganti versi palsunya di test.

@Composable
fun Handson3ScreenSolusi() {
    val repository: GreetingRepository = koinInject<GreetingRepository>()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Dependency Injection dengan Koin")
        Text(repository.greeting())
        Text("Pesan di atas datang dari GreetingRepositoryImpl yang didaftarkan di appModule (single).")
    }
}
