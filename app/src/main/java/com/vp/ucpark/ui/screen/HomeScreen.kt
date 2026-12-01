package com.vp.ucpark.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.ui.theme.ScreenBg
import com.vp.ucpark.ui.theme.TextDark
import com.vp.ucpark.ui.theme.UcBlue
import com.vp.ucpark.ui.widgets.SummaryCard
import com.vp.ucpark.viewmodel.ParkingViewModel

@Composable
fun HomeScreen(viewModel: ParkingViewModel, onOpenArea: () -> Unit) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("UC Park", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Text("Cek slot parkir kampus secara langsung", fontSize = 13.sp, color = TextDark)
        Spacer(Modifier.height(20.dp))

        SummaryCard(state.emptyCount, state.occupiedCount, state.totalCount)
        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onOpenArea,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = UcBlue)
        ) {
            Text("Lihat denah slot", fontWeight = FontWeight.Bold)
        }
    }
}
