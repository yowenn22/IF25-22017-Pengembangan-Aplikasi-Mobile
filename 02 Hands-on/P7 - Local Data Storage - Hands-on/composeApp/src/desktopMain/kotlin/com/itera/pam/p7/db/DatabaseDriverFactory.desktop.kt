package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File
import java.util.Properties

// Tantangan (Bagian 4 No. 2): driver desktop diganti dari in-memory
// menjadi berkas, supaya data bertahan setelah aplikasi ditutup.
//
// Driver bawaan di file dosen:
//     JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
// Data di sana cuma hidup selama proses jalan — begitu aplikasi desktop
// ditutup, semua catatan hilang.
//
// Driver di file ini:
//     JdbcSqliteDriver("jdbc:sqlite:<lokasi berkas>", Properties(), AppDatabase.Schema)
// Data ditulis ke berkas SQLite sungguhan, jadi tetap ada setelah
// aplikasi ditutup dan dibuka lagi.
//
// Lokasi berkasnya:
//   - Windows: C:\Users\<nama user>\.handson-p7\catatan.db
//   - Linux/macOS: ~/.handson-p7/catatan.db
// Folder .handson-p7 dibuat dulu dengan mkdirs(), supaya tidak gagal
// kalau foldernya belum ada.
//
// Dua hal yang berubah dari file dosen:
// 1. Tidak ada lagi JdbcSqliteDriver.IN_MEMORY.
// 2. Tidak ada lagi pemanggilan manual AppDatabase.Schema.create(driver).
//    Skema dibuat otomatis karena AppDatabase.Schema dikirim sebagai
//    parameter ketiga ke JdbcSqliteDriver — polanya sama seperti
//    DriverFactory.jvm di proyek kelompok TebenganKampus, yang memakai
//    File(System.getProperty("user.home"), ".tebengkampus/tebengkampus.db").
//    (AndroidSqliteDriver dan NativeSqliteDriver juga sudah otomatis
//    membuat skema lewat parameter schema, jadi pola ini konsisten
//    di semua platform.)
//
// Kalau mau mengosongkan database desktop dari nol, hapus berkas
// catatan.db itu — saat aplikasi dibuka lagi, berkas dan tabelnya
// dibuat ulang secara otomatis.

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val berkas = File(System.getProperty("user.home"), ".handson-p7/catatan.db")
        berkas.parentFile?.mkdirs()
        return JdbcSqliteDriver(
            "jdbc:sqlite:${berkas.absolutePath}",
            Properties(),
            AppDatabase.Schema
        )
    }
}
