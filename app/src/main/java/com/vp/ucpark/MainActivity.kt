package com.vp.ucpark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.vp.ucpark.data.ParkingRepository
import com.vp.ucpark.ui.components.BottomBar
import com.vp.ucpark.ui.components.Tab
import com.vp.ucpark.ui.screens.AreaScreen
import com.vp.ucpark.ui.screens.BerandaScreen
import com.vp.ucpark.ui.theme.UCParkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UCParkTheme {
                var tab by rememberSaveable { mutableStateOf(Tab.Beranda) }
                val area by ParkingRepository.area.collectAsState()

                Scaffold(bottomBar = { BottomBar(tab) { tab = it } }) { padding ->
                    val m = Modifier.padding(padding)
                    when (tab) {
                        Tab.Beranda -> BerandaScreen(area, onSeeAll = { tab = Tab.Area }, modifier = m)
                        Tab.Area -> AreaScreen(area, modifier = m)
                        // Arah (halaman Ariel/Sean) & Profil menyusul
                        else -> Box(m.fillMaxSize(), contentAlignment = Alignment.Center) { Text(tab.label) }
                    }
                }
            }
        }
    }
}