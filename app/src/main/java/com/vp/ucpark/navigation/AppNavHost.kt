package com.vp.ucpark.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.vp.ucpark.data.ParkingRepository
import com.vp.ucpark.ui.screen.AreaScreen
import com.vp.ucpark.ui.screen.DirectionScreen
import com.vp.ucpark.ui.screen.EditProfileScreen
import com.vp.ucpark.ui.screen.HomeScreen
import com.vp.ucpark.ui.screen.LoginScreen
import com.vp.ucpark.ui.screen.ProfileScreen
import com.vp.ucpark.ui.screen.RegisterScreen
import com.vp.ucpark.ui.screens.BerandaScreen
import com.vp.ucpark.ui.widgets.BottomNavBar
import com.vp.ucpark.viewmodel.AuthViewModel
import com.vp.ucpark.viewmodel.ParkingViewModel

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val parkingViewModel: ParkingViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()
    val area by ParkingRepository.area.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Routes.HOME,
        Routes.AREA,
        Routes.DIRECTION,
        Routes.PROFILE
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onItemClick = { route -> navigateTab(navController, route) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    authViewModel = authViewModel,
                    onLoginSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Routes.REGISTER)
                    }
                )
            }

            composable(Routes.REGISTER) {
                RegisterScreen(
                    authViewModel = authViewModel,
                    onRegisterSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.popBackStack()
                    }
                )
            }

            // Halaman Utama: Beranda ("Parkir tanpa putar-putar.")
            composable(Routes.HOME) {
                BerandaScreen(
                    area = area,
                    onSeeAll = { navigateTab(navController, Routes.AREA) }
                )
            }

            // Halaman Area Parkir: Klik "Lihat denah lengkap" atau Sektor akan membuka denah
            composable(Routes.AREA) {
                AreaScreen(
                    area = area,
                    onOpenMap = { navigateTab(navController, Routes.DIRECTION) },
                    onOpenSector = { navigateTab(navController, Routes.DIRECTION) }
                )
            }

            // Halaman Denah Slot Merah/Hijau (dari HomeScreen.kt)
            composable("denah_slot") {
                HomeScreen(
                    viewModel = parkingViewModel,
                    onOpenArea = { navController.popBackStack() }
                )
            }

            // Halaman Petunjuk Arah Google Maps
            composable(Routes.DIRECTION) {
                DirectionScreen(
                    viewModel = parkingViewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Routes.PROFILE) {
                ProfileScreen(
                    authViewModel = authViewModel,
                    onEditProfileClick = {
                        navController.navigate(Routes.EDIT_PROFILE)
                    },
                    onLogoutConfirmed = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Routes.EDIT_PROFILE) {
                EditProfileScreen(
                    authViewModel = authViewModel,
                    onBackClick = { navController.popBackStack() },
                    onSaveSuccess = { navController.popBackStack() }
                )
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