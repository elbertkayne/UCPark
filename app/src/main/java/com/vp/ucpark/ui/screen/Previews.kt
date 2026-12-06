package com.vp.ucpark.ui.screens

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import com.vp.ucpark.data.ParkingRepository
import com.vp.ucpark.ui.theme.UCParkTheme
import androidx.compose.runtime.collectAsState
import com.vp.ucpark.ui.screen.AreaScreen

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun BerandaPreview() {
    UCParkTheme {
        BerandaScreen(area = ParkingRepository.area.collectAsState().value, onSeeAll = {})
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun AreaPreview() {
    UCParkTheme {
        AreaScreen(area = ParkingRepository.area.collectAsState().value)
    }
}