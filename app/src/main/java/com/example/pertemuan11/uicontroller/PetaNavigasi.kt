package com.example.pertemuan11.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan11.uicontroller.route.DestinasiDetail
import com.example.pertemuan11.uicontroller.route.DestinasiEdit
import com.example.pertemuan11.uicontroller.route.DestinasiEntry
import com.example.pertemuan11.uicontroller.route.DestinasiHome
import com.example.pertemuan11.view.DetailSiswaScreen
import com.example.pertemuan11.view.EditSiswaScreen
import com.example.pertemuan11.view.EntrySiswaScreen
import com.example.pertemuan11.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { id ->
                    navController.navigate("${DestinasiDetail.route}/$id")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = { navController.kembaliKeHome() })
        }
        composable(
            DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.IntType })
        ) {
            DetailSiswaScreen(
                navigateToEditItem = { id ->
                    navController.navigate("${DestinasiEdit.route}/$id")
                },
                navigateBack = { navController.kembaliKeHome() }
            )
        }
        composable(
            DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.IntType })
        ) {
            EditSiswaScreen(
                navigateBack = { navController.kembaliKeHome() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}

/**
 * Kembali ke Home sekaligus membuat ulang destinasi Home agar daftar siswa
 * dimuat ulang setelah proses tambah, edit, atau hapus data.
 */
private fun NavHostController.kembaliKeHome() {
    navigate(DestinasiHome.route) {
        popUpTo(DestinasiHome.route) { inclusive = true }
    }
}
