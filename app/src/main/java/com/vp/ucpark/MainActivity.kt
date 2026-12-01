package com.vp.ucpark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vp.ucpark.navigation.AppNavHost
import com.vp.ucpark.ui.theme.UCParkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UCParkTheme {
                AppNavHost()
            }
        }
    }
}