package com.vp.ucpark.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.ui.theme.ParkColors
import kotlinx.coroutines.delay

@Composable
fun Chip(text: String, modifier: Modifier = Modifier) {
    Surface(shape = CircleShape, color = ParkColors.Mint, modifier = modifier) {
        Text(
            text,
            color = ParkColors.Navy,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
        )
    }
}

/** Hitung "x detik lalu" yang jalan terus tiap 1 detik */
@Composable
fun rememberUpdatedText(lastUpdated: Long): String {
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            now = System.currentTimeMillis()
        }
    }
    val sec = ((now - lastUpdated) / 1000).coerceAtLeast(0)
    return when {
        sec < 60 -> "$sec detik lalu"
        sec < 3600 -> "${sec / 60} menit lalu"
        else -> "${sec / 3600} jam lalu"
    }
}

enum class Tab(val label: String, val icon: ImageVector) {
    Beranda("Beranda", Icons.Filled.Home),
    Area("Area", Icons.AutoMirrored.Filled.List),
    Arah("Arah", Icons.Filled.Place),
    Profil("Profil", Icons.Filled.Person)
}

@Composable
fun BottomBar(selected: Tab, onSelect: (Tab) -> Unit) {
    NavigationBar(containerColor = ParkColors.White) {
        Tab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selected,
                onClick = { onSelect(tab) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = ParkColors.Sky,
                    selectedIconColor = ParkColors.Navy,
                    selectedTextColor = ParkColors.Navy,
                    unselectedIconColor = ParkColors.Muted,
                    unselectedTextColor = ParkColors.Muted
                )
            )
        }
    }
}