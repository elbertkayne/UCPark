package com.vp.ucpark.ui.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.sp
import com.vp.ucpark.navigation.Routes
import com.vp.ucpark.ui.theme.UcBlue
import com.vp.ucpark.ui.theme.UcSky

private data class BottomItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun BottomNavBar(currentRoute: String?, onItemClick: (String) -> Unit) {
    val items = listOf(
        BottomItem(Routes.HOME, "Beranda", Icons.Outlined.Home),
        BottomItem(Routes.AREA, "Area", Icons.Outlined.GridView),
        BottomItem(Routes.DIRECTION, "Arah", Icons.Outlined.Map),
        BottomItem(Routes.PROFILE, "Profil", Icons.Outlined.Person)
    )

    NavigationBar(containerColor = Color.White) {
        items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { onItemClick(item.route) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = UcBlue,
                    selectedTextColor = UcBlue,
                    indicatorColor = UcSky,
                    unselectedIconColor = UcBlue,
                    unselectedTextColor = UcBlue
                )
            )
        }
    }
}
