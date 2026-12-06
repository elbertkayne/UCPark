package com.vp.ucpark.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.data.ParkingArea
import com.vp.ucpark.ui.components.Chip
import com.vp.ucpark.ui.components.rememberUpdatedText
import com.vp.ucpark.ui.theme.ParkColors

@Composable
fun BerandaScreen(
    area: ParkingArea,
    userName: String = "Dave Bryan",
    onSeeAll: () -> Unit,
    onSeeReports: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val updated = rememberUpdatedText(area.lastUpdated)

    Column(
        modifier
            .fillMaxSize()
            .background(ParkColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(24.dp))
        Text("Selamat pagi, $userName.", color = ParkColors.Muted, fontSize = 14.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            "Parkir tanpa\nputar-putar.",
            color = ParkColors.Navy,
            fontSize = 34.sp,
            lineHeight = 38.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))

        SummaryCard(area)

        Spacer(Modifier.height(8.dp))
        Text("Pembaruan • $updated", color = ParkColors.Muted, fontSize = 12.sp)
        Spacer(Modifier.height(20.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Parking Slot", color = ParkColors.Navy, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(
                "Lihat semua",
                color = ParkColors.Blue,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable { onSeeAll() }
            )
        }
        Text(area.name.replace("Parkiran", "Parkiran"), color = ParkColors.Muted, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))

        LocationRow(area, onClick = onSeeAll)

        Spacer(Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = ParkColors.White,
            border = BorderStroke(1.dp, ParkColors.Border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    "Report bersama",
                    color = ParkColors.Navy,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Lihat kendala atau bagikan report Anda.",
                    color = ParkColors.Muted,
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(14.dp))
                Button(
                    onClick = onSeeReports,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ParkColors.Blue)
                ) {
                    Text(
                        "Lihat semua report",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Surface(shape = RoundedCornerShape(16.dp), color = ParkColors.Mint, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Pantau saja, tanpa booking.", color = ParkColors.Navy, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Status contoh dapat berubah sewaktu-waktu.", color = ParkColors.Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun SummaryCard(area: ParkingArea) {
    Surface(shape = RoundedCornerShape(28.dp), color = ParkColors.Blue, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("KETERSEDIAAN KAMPUS", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Chip("LAPANGAN")
            }
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("${area.available}", color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.Bold, lineHeight = 76.sp)
                    Text("slot kosong", color = Color.White.copy(alpha = .85f), fontSize = 15.sp)
                }
                ProgressRing(area)
            }
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = Color.White.copy(alpha = .25f))
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${area.total} TOTAL SLOT", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Khusus parkir mobil", color = Color.White.copy(alpha = .85f), fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun ProgressRing(area: ParkingArea) {
    val freeFraction = if (area.total == 0) 0f else area.available.toFloat() / area.total
    Box(Modifier.size(104.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 9.dp.toPx()
            val inset = stroke / 2
            val arcSize = Size(size.width - stroke, size.height - stroke)
            drawArc(
                color = Color.White.copy(alpha = .25f),
                startAngle = 0f, sweepAngle = 360f, useCenter = false,
                topLeft = Offset(inset, inset), size = arcSize,
                style = Stroke(stroke)
            )
            drawArc(
                color = ParkColors.BlueLight,
                startAngle = -90f, sweepAngle = 360f * freeFraction, useCenter = false,
                topLeft = Offset(inset, inset), size = arcSize,
                style = Stroke(stroke, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("${area.occupied}", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text("terisi", color = Color.White.copy(alpha = .85f), fontSize = 12.sp)
        }
    }
}

@Composable
private fun LocationRow(area: ParkingArea, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = ParkColors.White,
        border = BorderStroke(1.dp, ParkColors.Border),
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(12.dp), color = ParkColors.Sky, modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text(area.badge, color = ParkColors.Navy, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(area.shortName, color = ParkColors.Navy, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("${area.total} slot", color = ParkColors.Muted, fontSize = 12.sp)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("${area.available}", color = ParkColors.Blue, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                Text("kosong", color = ParkColors.Muted, fontSize = 11.sp, textAlign = TextAlign.Center)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = ParkColors.Blue)
        }
    }
}