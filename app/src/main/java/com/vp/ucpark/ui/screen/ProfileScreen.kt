package com.vp.ucpark.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.ui.theme.ScreenBg
import com.vp.ucpark.ui.theme.TextDark

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("Profil", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Text("Halaman profil (isi sendiri sesuai kebutuhan)", fontSize = 13.sp, color = TextDark)
    }
}
