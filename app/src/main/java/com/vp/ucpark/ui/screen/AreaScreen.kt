package com.vp.ucpark.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vp.ucpark.R
import com.vp.ucpark.data.ParkingArea
import com.vp.ucpark.data.ParkingRepository
import com.vp.ucpark.data.Sector
import com.vp.ucpark.ui.components.Chip
import com.vp.ucpark.ui.theme.ParkColors
import com.vp.ucpark.ui.widgets.DenahSlotView
import com.vp.ucpark.viewmodel.ParkingViewModel

@Composable
fun AreaScreen(
    viewModel: ParkingViewModel,
    onBack: () -> Unit = {},
    onOpenDirection: () -> Unit = {}
) {
    val area by ParkingRepository.area.collectAsState()
    AreaScreen(
        area = area,
        onOpenMap = onOpenDirection,
        onOpenSector = { onOpenDirection() },
        parkingViewModel = viewModel
    )
}

@Composable
fun AreaScreen(
    area: ParkingArea,
    onOpenMap: () -> Unit = {},
    onOpenSector: (Sector) -> Unit = {},
    modifier: Modifier = Modifier,
    parkingViewModel: ParkingViewModel = viewModel()
) {
    var showDenah by rememberSaveable { mutableStateOf(false) }
    val vmState by parkingViewModel.uiState.collectAsState()

    if (showDenah) {
        DenahSlotView(
            area = area,
            slots = vmState.slots,
            onBack = { showDenah = false },
            onOpenDirection = onOpenMap,
            modifier = modifier
        )
    } else {
        Column(
            modifier
                .fillMaxSize()
                .background(ParkColors.Background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(24.dp))
            Text("PARKIR KAMPUS", color = ParkColors.Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("Area parkir", color = ParkColors.Navy, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("Satu lokasi, tiga sektor untuk dipantau.", color = ParkColors.Muted, fontSize = 14.sp)
            Spacer(Modifier.height(16.dp))

            Surface(shape = RoundedCornerShape(24.dp), color = ParkColors.Blue, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp)) {
                    Text(area.name, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${area.available} kosong  •  ${area.occupied} terisi", color = Color.White, fontSize = 14.sp)
                        Chip("${area.total} TOTAL")
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = ParkColors.White,
                border = BorderStroke(1.dp, ParkColors.Border),
                modifier = Modifier.fillMaxWidth().clickable { showDenah = true }
            ) {
                Column {
                    Image(
                        painter = painterResource(id = R.drawable.lapangan_basket_uc),
                        contentDescription = "UC Sports Hall",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth().height(140.dp)
                    )
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Lihat denah lengkap", color = ParkColors.Navy, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(area.name, color = ParkColors.Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = ParkColors.Blue)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Text("SEKTOR DALAM LOKASI", color = ParkColors.Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))

            area.sectors.forEachIndexed { index, sector ->
                SectorRow(sector, badgeColor = if (index == 1) ParkColors.Mint else ParkColors.Sky) { showDenah = true }
                Spacer(Modifier.height(10.dp))
            }

            Spacer(Modifier.height(8.dp))
            Text("Pemantauan saja • Khusus parkir mobil", color = ParkColors.Muted, fontSize = 12.sp)
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectorRow(sector: Sector, badgeColor: Color, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = ParkColors.White,
        border = BorderStroke(1.dp, ParkColors.Border),
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(12.dp), color = badgeColor, modifier = Modifier.size(width = 52.dp, height = 44.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text(sector.range, color = ParkColors.Navy, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(sector.name, color = ParkColors.Navy, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("${sector.occupied} terisi / ${sector.total} slot", color = ParkColors.Muted, fontSize = 12.sp)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("${sector.available}", color = ParkColors.Blue, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                Text("kosong", color = ParkColors.Muted, fontSize = 11.sp)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = ParkColors.Blue)
        }
    }
}