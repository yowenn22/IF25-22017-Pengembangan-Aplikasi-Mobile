package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.getPlatformName
import com.itera.pam.p9.vibrate

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat
// `vibrate()` sudah diimplementasikan lewat expect/actual (lihat Platform.kt
// dan actual-nya di androidMain/iosMain/desktopMain) — tugas di sini hanya
// memanggilnya dari tombol di bawah.

@Composable
fun Handson1Screen() {
    var sudahDigetar by remember { mutableStateOf(0) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        Text("Platform: ${getPlatformName()}")
        Text("Android dan iOS benar-benar bergetar, Desktop hanya mencetak log ke console.")
        Button(
            onClick = {
                vibrate()
                sudahDigetar++
            }
        ) {
            Text("Getar!")
        }
        if (sudahDigetar > 0) {
            Text("vibrate() sudah dipanggil $sudahDigetar kali.")
        }
    }
}
