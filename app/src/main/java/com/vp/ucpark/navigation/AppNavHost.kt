package com.vp.ucpark.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.vp.ucpark.ui.screen.AreaScreen
import com.vp.ucpark.ui.screen.DirectionScreen
import com.vp.ucpark.ui.screen.HomeScreen
import com.vp.ucpark.ui.screen.ProfileScreen
import com.vp.ucpark.ui.widgets.BottomNavBar
import com.vp.ucpark.viewmodel.ParkingViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    // 1 ViewModel dipakai bersama oleh semua layar
    val parkingViewModel: ParkingViewModel = viewModel()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = currentRoute,
                onItemClick = { route -> navigateTab(navController, route) }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    viewModel = parkingViewModel,
                    onOpenArea = { navigateTab(navController, Routes.AREA) }
                )
            }
            composable(Routes.AREA) {
                AreaScreen(
                    viewModel = parkingViewModel,
                    onBack = { navController.popBackStack() },
                    onOpenDirection = { navigateTab(navController, Routes.DIRECTION) }
                )
            }
            composable(Routes.DIRECTION) {
                DirectionScreen(
                    viewModel = parkingViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.PROFILE) {
                ProfileScreen()
            }
        }
    }
}

private fun navigateTab(navController: NavHostController, route: String) {
    navController.navigate(route) {
        popUpTo(Routes.HOME) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
