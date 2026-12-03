package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan

// Bagian 2 no. 3: foto laporan + label status, memakai Box.
//
// Box menumpuk anak-anaknya pada satu area, dan urutan PENULISAN anak
// menentukan lapisannya: anak yang ditulis lebih akhir digambar paling atas.
//  - fotoDiAtas = false (default): LabelStatus ditulis terakhir -> label
//    tampil DI ATAS foto (seperti contoh di Modul 03).
//  - fotoDiAtas = true : foto ditulis terakhir -> foto MENUTUPI label.
//    Inilah hasil "tukar urutan anak Box": isinya sama, tampakannya beda.
// Belum ada gambar sungguhan (Coil/AsyncImage baru di Modul 6), jadi foto
// diwakili kotak berwarna: biru kalau ada fotoUrl, abu-abu kalau tidak.
@Composable
fun FotoLaporan(laporan: Laporan, fotoDiAtas: Boolean = false) {
    val foto: @Composable () -> Unit = {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(if (laporan.fotoUrl == null) Color(0xFFBDBDBD) else Color(0xFF90CAF9))
        )
    }
    // LabelStatus polos; posisinya (BottomEnd) ditentukan pemanggil lewat
    // Modifier.align — align hanya bisa dipakai di dalam scope Box.
    val label: @Composable () -> Unit = {
        LabelStatus(laporan.status)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
    ) {
        // Urutan penulisan anak inilah yang "ditukar" lewat parameter.
        if (fotoDiAtas) {
            Box(modifier = Modifier.align(Alignment.BottomEnd)) { label() } // lapisan bawah
            foto()                                                         // menutupi label
        } else {
            foto()                                                         // lapisan bawah
            Box(modifier = Modifier.align(Alignment.BottomEnd)) { label() } // tampil di atas foto
        }
    }
}
