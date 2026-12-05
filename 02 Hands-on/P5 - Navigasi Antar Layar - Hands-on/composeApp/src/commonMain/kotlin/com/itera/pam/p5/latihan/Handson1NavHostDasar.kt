package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Hands-on 1: NavHost & NavController Dasar — VERSI LENGKAP
//
// Idenya sederhana: NavHost adalah peta layar. Kita daftarkan semua layar
// beserta "alamat" (route) masing-masing, lalu NavController yang memegang
// kendali pindah layar dan tumpukan kembali (back stack).
//
// - rememberNavController() membuat satu NavController untuk layar ini.
//   Ia harus diingat (remember) supaya tidak dibuat ulang setiap kali
//   Compose menggambar ulang.
// - NavHost(navController, startDestination = "home") adalah wadah yang
//   menampilkan layar sesuai route yang sedang aktif. Layar pertama yang
//   tampil adalah startDestination, yaitu "home".
// - composable("home") { ... } mendaftarkan satu layar ke peta.
// - navigate("detail") menambah "detail" ke atas back stack.
// - popBackStack() membuang layar paling atas, sehingga kembali ke "home".
//   Inilah yang membuat tombol Back sistem Android juga bekerja: ia
//   memanggil popBackStack() secara otomatis.

@Composable
fun Handson1Screen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("detail") { DetailScreen(navController) }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Home Screen")
        Button(onClick = {
            navController.navigate("detail")
        }) {
            Text("Buka Detail")
        }
    }
}

@Composable
private fun DetailScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Screen")
        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("< Kembali")
        }
    }
}
