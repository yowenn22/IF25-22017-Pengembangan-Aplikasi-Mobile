package com.itera.pam.p4.demo

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// KolomTeks: composable STATELESS (state hoisting).
// Ia tidak menyimpan nilai apa pun. Nilai dikirim TURUN lewat `value`,
// dan setiap ketikan dilaporkan NAIK lewat `onValueChange`.
// Karena stateless, satu komponen ini bisa dipakai untuk judul, lokasi,
// dan deskripsi tanpa diubah.
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth()
    )
}
