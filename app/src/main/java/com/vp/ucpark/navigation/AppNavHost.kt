package com.vp.ucpark.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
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
import com.vp.ucpark.ui.screen.CreateReportScreen
import com.vp.ucpark.ui.screen.DirectionScreen
import com.vp.ucpark.ui.screen.EditProfileScreen
import com.vp.ucpark.ui.screen.LoginScreen
import com.vp.ucpark.ui.screen.ParkingReport
import com.vp.ucpark.ui.screen.ProfileScreen
import com.vp.ucpark.ui.screen.RegisterScreen
import com.vp.ucpark.ui.screen.ReportListScreen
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

    val reportList = remember {
        mutableStateListOf(
            ParkingReport(
                author = "Anda · Dave Bryan",
                timeAgo = "Baru saja",
                title = "Status slot belum sesuai",
                description = "Slot B-12 di Lapangan Basket sudah terisi, tetapi masih ditandai kosong di aplikasi.",
                status = "Menunggu",
                isMine = true
            ),
            ParkingReport(
                author = "Nadia Putri",
                timeAgo = "20 menit lalu",
                title = "Lampu area parkir mati",
                description = "Lampu di sisi timur Lapangan Basket mati sejak sore. Area parkir jadi kurang terang.",
                status = "Diproses"
            ),
            ParkingReport(
                author = "Kevin Wijaya",
                timeAgo = "1 jam lalu",
                title = "Marka slot mulai pudar",
                description = "Garis pembatas slot B-08 dan B-09 di Lapangan Basket kurang terlihat. Mohon diperjelas.",
                status = "Selesai"
            )
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Routes.HOME,
        Routes.AREA,
        Routes.DIRECTION,
        Routes.PROFILE,
        "report_list",
        "create_report"
    )

    val activeNavRoute = when (currentRoute) {
        "report_list" -> Routes.HOME
        "create_report" -> Routes.PROFILE
        else -> currentRoute
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = activeNavRoute,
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

            composable(Routes.HOME) {
                BerandaScreen(
                    area = area,
                    onSeeAll = { navigateTab(navController, Routes.AREA) },
                    onSeeReports = { navController.navigate("report_list") }
                )
            }

            composable("report_list") {
                ReportListScreen(
                    reports = reportList,
                    onBack = { navController.popBackStack() },
                    onCreateReport = { navController.navigate("create_report") }
                )
            }

            composable("create_report") {
                CreateReportScreen(
                    onBack = { navController.popBackStack() },
                    onSubmit = { title, description ->
                        reportList.add(
                            0,
                            ParkingReport(
                                author = "Anda · Dave Bryan",
                                timeAgo = "Baru saja",
                                title = title,
                                description = description,
                                status = "Menunggu",
                                isMine = true
                            )
                        )
                        navController.popBackStack()
                    }
                )
            }

            composable(Routes.AREA) {
                AreaScreen(
                    area = area,
                    onOpenMap = { navigateTab(navController, Routes.DIRECTION) },
                    onOpenSector = { navigateTab(navController, Routes.DIRECTION) }
                )
            }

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