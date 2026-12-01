package com.vp.ucpark.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.model.ParkingLayout
import com.vp.ucpark.ui.theme.MapBg
import com.vp.ucpark.ui.theme.ScreenBg
import com.vp.ucpark.ui.theme.SlotBorder
import com.vp.ucpark.ui.theme.SlotRed
import com.vp.ucpark.ui.theme.TextDark
import com.vp.ucpark.ui.theme.UcBlue
import com.vp.ucpark.ui.theme.UcMint
import com.vp.ucpark.ui.widgets.ParkingMap
import com.vp.ucpark.ui.widgets.SummaryCard
import com.vp.ucpark.viewmodel.ParkingViewModel
import kotlin.math.abs

@Composable
fun AreaScreen(
    viewModel: ParkingViewModel,
    onBack: () -> Unit,
    onOpenDirection: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = UcBlue)
            }
            Text("UC PARKIRAN / DENAH SLOT", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = UcBlue)
        }

        Text("Lapangan Basket", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(Modifier.height(12.dp))

        SummaryCard(
            empty = state.emptyCount,
            occupied = state.occupiedCount,
            total = state.totalCount
        )
        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("VISUALISASI PARKIR", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Text("Geser ⇔ ⇕", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = UcBlue)
        }
        Spacer(Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(MapBg)
        ) {
            when {
                state.isLoading && state.slots.isEmpty() -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center), color = UcBlue)
                }
                state.errorMessage != null && state.slots.isEmpty() -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(state.errorMessage ?: "", color = TextDark, fontSize = 13.sp)
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = { viewModel.loadSlots() },
                            colors = ButtonDefaults.buttonColors(containerColor = UcBlue)
                        ) { Text("Coba lagi") }
                    }
                }
                else -> {
                    Box(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .horizontalScroll(rememberScrollState())
                    ) {
                        ParkingMap(slots = state.slots)
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            LegendBox(Color.White, SlotBorder)
            Text("  Kosong", fontSize = 11.sp, color = TextDark)
            Spacer(Modifier.width(16.dp))
            LegendBox(SlotRed, SlotRed)
            Text("  Terisi", fontSize = 11.sp, color = TextDark)
        }
        Spacer(Modifier.height(10.dp))

        val diff = abs(ParkingLayout.totalSlots - state.totalCount)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(UcMint)
                .padding(12.dp)
        ) {
            Text(
                "Denah ${ParkingLayout.totalSlots} • sistem ${state.totalCount} slot.",
                fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark
            )
            if (diff > 0) {
                Text("Selisih $diff slot perlu validasi lokasi.", fontSize = 11.sp, color = TextDark)
            }
        }
        Spacer(Modifier.height(10.dp))

        Button(
            onClick = onOpenDirection,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = UcBlue)
        ) {
            Icon(Icons.Outlined.Map, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Text("Lihat arah ke area", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun LegendBox(fill: Color, border: Color) {
    Box(
        Modifier
            .size(12.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(fill)
            .border(1.dp, border, RoundedCornerShape(2.dp))
    )
}