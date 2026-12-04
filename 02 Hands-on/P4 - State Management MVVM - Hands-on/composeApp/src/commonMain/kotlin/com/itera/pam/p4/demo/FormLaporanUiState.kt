package com.itera.pam.p4.demo

// ===== Bagian 3.1: satu data class untuk seluruh state layar =====
// Semua yang dibutuhkan layar form dikumpulkan ke satu data class.
// `bisaKirim` dihitung dari nilai lain (get()), TIDAK disimpan sendiri,
// sehingga mustahil tombol Kirim aktif padahal isian belum lengkap.
data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    // Aturan bisnis: judul minimal 3 huruf + lokasi tidak boleh kosong.
    // Dipindah ke sini (ViewModel layer), bukan di View.
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
                lokasi.isNotBlank() &&
                !sedangMengirim

    // Pesan galat ditampilkan saat judul sudah terisi tapi belum 3 huruf.
    val pesanGalat: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) {
            "Judul minimal 3 huruf (sekarang ${judul.trim().length})"
        } else null
}
