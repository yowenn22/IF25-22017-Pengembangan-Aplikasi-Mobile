package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Hands-on 2: Passing Data via Arguments — VERSI LENGKAP (string-route)
//
// Di Hands-on 1, route "detail" tidak membawa data apa-apa, jadi layar
// Detail tidak tahu item mana yang dibuka. Di sini route-nya diberi
// placeholder: "detail/{itemId}".
//
// Cara kerjanya:
// 1. Daftarkan route dengan placeholder dan tipenya:
//      composable(
//          route = "detail/{itemId}",
//          arguments = listOf(navArgument("itemId") { type = NavType.IntType })
//      )
//    navArgument memberitahu Navigation bahwa {itemId} harus dibaca
//    sebagai Int, bukan String.
// 2. Saat pindah layar, isi placeholder itu dengan nilai aslinya:
//      navController.navigate("detail/${item.id}")
//    Misalnya item Laptop (id = 2) menjadi route "detail/2".
// 3. Di layar tujuan, baca kembali dari backStackEntry:
//      val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1
//    Nilai -1 dipakai sebagai penanda "tidak ada id yang valid", supaya
//    Detail tetap bisa tampil dengan pesan "(tidak ditemukan)" dan tidak
//    crash bila id-nya tidak cocok dengan daftar.
//
// Catatan: nama placeholder di route, di navArgument, dan di getInt harus
// sama persis ("itemId"). Kalau ada yang berbeda satu huruf saja,
// Navigation akan melempar IllegalArgumentException karena route yang
// dipanggil tidak cocok dengan yang didaftarkan.

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeListScreen(navController) }
        composable(
            route = "detail/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: -1
            DetailItemScreen(navController, itemId)
        }
    }
}

@Composable
private fun HomeListScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")
        daftarItem.forEach { item ->
            Button(onClick = {
                navController.navigate("detail/${item.id}")
            }) {
                Text(item.nama)
            }
        }
    }
}

@Composable
private fun DetailItemScreen(navController: NavHostController, itemId: Int) {
    val item = daftarItem.find { it.id == itemId }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}
