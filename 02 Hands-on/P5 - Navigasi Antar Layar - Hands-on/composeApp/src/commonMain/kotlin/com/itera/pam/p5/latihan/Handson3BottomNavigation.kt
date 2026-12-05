package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Hands-on 3: Bottom Navigation — VERSI DIPERBAIKI
//
// BUG LAMA (sudah diperbaiki di bawah):
//   navController.navigate(tab.route)
// Setiap ketuk tab menambah satu entri baru ke back stack, tanpa pernah
// membuang entri lama. Contoh: Home > Search > Home > Search > Profil
// menghasilkan tumpukan [home, search, home, search, profil]. Tombol Back
// lalu harus ditekan 4 kali hanya untuk kembali ke Home, dan 1 kali lagi
// untuk keluar aplikasi — padahal pengguna merasa baru "pindah tab",
// bukan "membuka 4 layar baru". Tab yang sama juga bisa muncul
// berkali-kali di tumpukan, dan state tab lama tidak pernah dipakai lagi.
//
// PERBAIKAN — navigate dengan tiga opsi sekaligus:
//   navController.navigate(tab.route) {
//       popUpTo(navController.graph.findStartDestination().id) {
//           saveState = true
//       }
//       launchSingleTop = true
//       restoreState = true
//   }
// - popUpTo(startDestination) { saveState = true }: sebelum pindah tab,
//   buang semua entri di atas layar awal (home), tapi SIMPAN state-nya
//   dulu. Jadi tumpukan tidak menumpuk, dan state tab yang ditinggalkan
//   tidak hilang begitu saja.
// - launchSingleTop = true: kalau tab yang dituju sudah berada di puncak
//   tumpukan, jangan buat salinannya lagi; pakai yang sudah ada.
// - restoreState = true: saat kembali ke tab yang pernah dibuka,
//   kembalikan state yang tadi disimpan oleh saveState (misalnya posisi
//   scroll). saveState tanpa restoreState berarti menyimpan tapi tidak
//   pernah dipakai; restoreState tanpa saveState berarti tidak ada yang
//   bisa dikembalikan. Keduanya harus berpasangan.
//
// Hasilnya, tumpukan selalu pendek: paling banyak [home, <tab aktif>].
// Satu kali Back dari tab lain langsung kembali ke Home, dan Back sekali
// lagi dari Home keluar dari latihan (bukan menelusuri riwayat tab).
//
// Catatan import: `by` pada
//   val backStackEntry by navController.currentBackStackEntryAsState()
// membutuhkan import androidx.compose.runtime.getValue. Tanpa import ini,
// `by` akan berwarna merah di Android Studio.

private data class Tab(val route: String, val label: String)

private val tabs = listOf(
    Tab("home", "Home"),
    Tab("search", "Search"),
    Tab("profil", "Profil"),
)

@Composable
fun Handson3Screen() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route

                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") { Text("Halaman Home", modifier = Modifier.padding(16.dp)) }
            composable("search") { Text("Halaman Search", modifier = Modifier.padding(16.dp)) }
            composable("profil") { Text("Halaman Profil", modifier = Modifier.padding(16.dp)) }
        }
    }
}
