package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Layar solusi (diimpor App.kt). Isinya sama seperti layar latihan, bedanya
// layar ini mengarahkan ke versi lengkap di commonTest/.../p11/solusi/.

@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Unit Test Dasar — Counter")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/CounterTest.kt")
        Text("Tiga test mengikuti pola Arrange-Act-Assert: increment dua kali jadi 2, decrement di 0 tetap 0, reset kembali ke 0.")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: Test Double — Fake ClockProvider")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/SessionLoggerTest.kt")
        Text("FakeClockProvider mendelegasikan TimeSource ke TestTimeSource, lalu test memajukan jam palsu 5 detik dan memeriksa endSession() mengembalikan 5 detik.")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Koin DI Module")
        Text("Lihat: composeApp/src/commonTest/kotlin/.../p11/solusi/KoinModuleTest.kt")
        Text("Test memakai KoinTest + by inject(), startKoin { modules(appModule) } di @BeforeTest, dan stopKoin() di @AfterTest.")
    }
}
