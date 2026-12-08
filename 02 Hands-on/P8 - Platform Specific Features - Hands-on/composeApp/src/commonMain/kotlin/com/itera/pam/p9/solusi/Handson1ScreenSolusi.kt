package com.itera.pam.p9.solusi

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

// Solusi 1: Getar Perangkat (expect/actual)
// Sama seperti latihan, ditambah penghitung panggilan dan nama platform,
// supaya terlihat jelas di platform mana tombol itu ditekan.

@Composable
fun Handson1ScreenSolusi() {
    var jumlahGetar by remember { mutableStateOf(0) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: Getar Perangkat (expect/actual)")
        Text("Platform: ${getPlatformName()}")
        Text("Android dan iOS benar-benar bergetar (Vibrator / UIImpactFeedbackGenerator).")
        Text("Desktop tidak bergetar — actual-nya hanya println ke console (no-op).")
        Button(
            onClick = {
                vibrate()
                jumlahGetar++
            }
        ) {
            Text("Getar!")
        }
        Text("vibrate() sudah dipanggil $jumlahGetar kali.")
        if (jumlahGetar > 0) {
            Text("Di emulator Android, getar kadang tidak terasa — lihat log sebagai bukti fungsi terpanggil.")
        }
    }
}
