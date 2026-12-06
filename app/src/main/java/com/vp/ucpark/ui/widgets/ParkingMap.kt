package com.vp.ucpark.ui.widgets

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import com.vp.ucpark.data.ParkingArea
import com.vp.ucpark.ui.components.Chip
import com.vp.ucpark.ui.theme.ParkColors
import com.vp.ucpark.ui.theme.ScreenBg
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.model.ParkingLayout
import com.vp.ucpark.model.ParkingSlot
import com.vp.ucpark.ui.theme.RoadColor
import com.vp.ucpark.ui.theme.ScreenBg
import com.vp.ucpark.ui.theme.SlotBorder
import com.vp.ucpark.ui.theme.SlotRed
import com.vp.ucpark.ui.theme.TextDark
import com.vp.ucpark.ui.theme.UcBlue
import com.vp.ucpark.ui.theme.UcMint
import com.vp.ucpark.ui.theme.UcSky

// UKURAN DENAH
private val SlotWidth = 38.dp
private val SlotHeight = 17.dp
private val SlotGap = 4.dp
private val RoadWidth = 26.dp
private val ColumnGap = 6.dp

// Lebar seluruh denah
private val MapWidth = SlotWidth * 8 + RoadWidth * 4 + ColumnGap * 11
// Lebar lapangan basket
private val CourtWidth = SlotWidth * 4 + RoadWidth + ColumnGap * 4

// DENAH UTAMA
// slots = data dari backend. Dicari berdasarkan kode, misal "A01".
@Composable
fun ParkingMap(slots: List<ParkingSlot>, modifier: Modifier = Modifier) {
    // Ubah list jadi Map supaya gampang dicari: "A01" -> true/false
    val slotMap = remember(slots) { slots.associate { it.code to it.isOccupied } }

    Column(
        modifier = modifier.padding(16.dp).width(MapWidth),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("UTARA ↑", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = UcBlue)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(Color.White)
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Text("DENAH ILUSTRATIF", fontSize = 8.sp, fontWeight = FontWeight.Bold, color = TextDark)
            }
        }

        TopSection(slotMap)
        HorizontalRoad()
        BottomSection(slotMap)
        EntranceRow()
    }
}

// A-H
@Composable
private fun TopSection(slotMap: Map<String, Boolean>) {
    Row(
        modifier = Modifier.height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(ColumnGap)
    ) {
        SlotGroupColumn("A", slotMap); VerticalRoad()
        SlotGroupColumn("B", slotMap); SlotGroupColumn("C", slotMap); VerticalRoad()
        SlotGroupColumn("D", slotMap); SlotGroupColumn("E", slotMap); VerticalRoad()
        SlotGroupColumn("F", slotMap); SlotGroupColumn("G", slotMap); VerticalRoad()
        SlotGroupColumn("H", slotMap)
    }
}

// I-M
@Composable
private fun BottomSection(slotMap: Map<String, Boolean>) {
    Row(
        modifier = Modifier.height(IntrinsicSize.Min),
        horizontalArrangement = Arrangement.spacedBy(ColumnGap)
    ) {
        SlotGroupColumn("I", slotMap)
        VerticalRoad()

        // Bagian tengah lapangan basket + baris N + baris O
        Column(modifier = Modifier.width(CourtWidth)) {
            BasketCourt()
            Spacer(Modifier.height(10.dp))
            SideRow("N", slotMap)
            Spacer(Modifier.height(8.dp))
            SideRow("O", slotMap)
        }

        VerticalRoad()
        SlotGroupColumn("J", slotMap)
        SlotGroupColumn("K", slotMap)
        VerticalRoad()

        // L di atas, M di bawah
        Column {
            SlotGroupColumn("L", slotMap)
            Spacer(Modifier.height(10.dp))
            SlotGroupColumn("M", slotMap)
        }
    }
}
@Composable
private fun SlotGroupColumn(letter: String, slotMap: Map<String, Boolean>) {
    val group = ParkingLayout.group(letter)
    Column(verticalArrangement = Arrangement.spacedBy(SlotGap)) {
        GroupHeader(group.label)
        Spacer(Modifier.height(4.dp))
        for (number in 1..group.total) {
            val code = ParkingLayout.codeOf(letter, number)
            val isOccupied = slotMap[code] ?: true
            SlotBox(code = code, isOccupied = isOccupied)
        }
    }
}

// N-O
@Composable
private fun SideRow(letter: String, slotMap: Map<String, Boolean>) {
    val group = ParkingLayout.group(letter)
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        GroupHeader(group.label)
        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            for (number in 1..group.total) {
                val code = ParkingLayout.codeOf(letter, number)
                SlotBox(
                    code = code,
                    isOccupied = slotMap[code] ?: true,
                    width = 17.dp,
                    height = 40.dp,
                    fontSize = 7.sp,
                    rotateText = true
                )
            }
        }
    }
}

// Slot box
@Composable
fun SlotBox(
    code: String,
    isOccupied: Boolean,
    width: Dp = SlotWidth,
    height: Dp = SlotHeight,
    fontSize: TextUnit = 8.sp,
    rotateText: Boolean = false
) {
    val shape = RoundedCornerShape(3.dp)
    val background = if (isOccupied) SlotRed else Color.White
    val borderColor = if (isOccupied) SlotRed else SlotBorder
    val textColor = if (isOccupied) Color.White else TextDark

    Box(
        modifier = Modifier
            .size(width, height)
            .clip(shape)
            .background(background)
            .border(1.dp, borderColor, shape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = code,
            color = textColor,
            fontSize = fontSize,
            lineHeight = fontSize,
            maxLines = 1,
            softWrap = false,
            modifier = if (rotateText) Modifier.rotate(270f) else Modifier
        )
    }
}

//
@Composable
private fun GroupHeader(label: String) {
    Box(
        modifier = Modifier
            .size(SlotWidth, 20.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(UcSky),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontSize = 8.sp, fontWeight = FontWeight.Bold, color = TextDark, maxLines = 1, softWrap = false)
    }
}

// Jalan putus-putus
@Composable
private fun VerticalRoad() {
    Canvas(
        modifier = Modifier
            .width(RoadWidth)
            .fillMaxHeight()
            .clip(RoundedCornerShape(6.dp))
            .background(RoadColor)
    ) {
        drawLine(
            color = Color(0xFFB8C4D2),
            start = Offset(size.width / 2, 8f),
            end = Offset(size.width / 2, size.height - 8f),
            strokeWidth = 2f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 14f))
        )
    }
}
@Composable
private fun HorizontalRoad() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(RoadColor)
    ) {
        drawLine(
            color = Color(0xFFB8C4D2),
            start = Offset(12f, size.height / 2),
            end = Offset(size.width - 12f, size.height / 2),
            strokeWidth = 2f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 14f))
        )
    }
}

// Lapangan Basket
@Composable
private fun BasketCourt() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFDDE5EE))
            .border(1.dp, Color(0xFFC3CFDB), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val lineColor = Color(0xFFC3CFDB)
            // garis-garis lantai
            var x = 30f
            while (x < size.width - 30f) {
                drawLine(lineColor.copy(alpha = 0.6f), Offset(x, 16f), Offset(x, size.height - 16f), 1f)
                x += 26f
            }
            // garis lapangan
            drawRect(lineColor, Offset(16f, 16f), Size(size.width - 32f, size.height - 32f), style = Stroke(2f))
            drawLine(lineColor, Offset(16f, size.height / 2), Offset(size.width - 16f, size.height / 2), 2f)
            drawCircle(lineColor, radius = 50f, center = center, style = Stroke(2f))
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(Color.White)
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Text(
                text = "UC PARKIRAN\nLAPANGAN BASKET",
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Pintu masuk
@Composable
private fun EntranceRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.width(SlotWidth + RoadWidth + ColumnGap * 2)) {
            Text("AKSES MASUK ↑", fontSize = 7.sp, fontWeight = FontWeight.Bold, color = UcBlue, softWrap = false)
        }
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(UcMint)
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Bolt, contentDescription = null, tint = UcBlue, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(6.dp))
            Text("Utomo Chargeplus", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextDark)
        }
    }
}

@Composable
fun DenahSlotView(
    area: ParkingArea,
    slots: List<ParkingSlot>,
    onBack: () -> Unit,
    onOpenDirection: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, modifier = Modifier.size(32.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = UcBlue)
            }
            Spacer(Modifier.width(8.dp))
            Text("UC PARKIRAN / DENAH SLOT", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = UcBlue)
        }

        Spacer(Modifier.height(6.dp))
        Text("Lapangan Basket", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = ParkColors.Navy)
        Spacer(Modifier.height(14.dp))

        Surface(shape = RoundedCornerShape(20.dp), color = UcBlue, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${area.available}", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(4.dp))
                    Text("kosong", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                    Spacer(Modifier.width(14.dp))
                    Box(Modifier.width(1.dp).height(24.dp).background(Color.White.copy(alpha = 0.3f)))
                    Spacer(Modifier.width(14.dp))
                    Text("${area.occupied}", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(4.dp))
                    Text("terisi", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                }
                Chip("${area.total} SLOT")
            }
        }

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("VISUALISASI PARKIR", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ParkColors.Muted)
            Text("Geser ⇄", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = UcBlue)
        }
        Spacer(Modifier.height(8.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = Color(0xFFF4F7FA),
            border = BorderStroke(1.dp, ParkColors.Border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
                    .verticalScroll(rememberScrollState())
                    .horizontalScroll(rememberScrollState())
            ) {
                ParkingMap(slots = slots)
            }
        }

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(12.dp).clip(RoundedCornerShape(3.dp)).background(Color.White).border(1.dp, SlotBorder, RoundedCornerShape(3.dp)))
                Spacer(Modifier.width(6.dp))
                Text("Kosong", fontSize = 12.sp, color = TextDark)
                Spacer(Modifier.width(16.dp))
                Box(Modifier.size(12.dp).clip(RoundedCornerShape(3.dp)).background(SlotRed))
                Spacer(Modifier.width(6.dp))
                Text("Terisi", fontSize = 12.sp, color = TextDark)
            }
            Text("Denah dari contoh riset", fontSize = 11.sp, color = ParkColors.Muted)
        }

        Spacer(Modifier.height(14.dp))

        Surface(shape = RoundedCornerShape(14.dp), color = UcMint, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(14.dp)) {
                Text("Denah ${area.total} • sistem ${area.total} slot.", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = TextDark)
                Text("Selisih 30 slot perlu validasi lokasi.", fontSize = 11.sp, color = ParkColors.Muted)
            }
        }

        Spacer(Modifier.height(14.dp))

        Button(
            onClick = onOpenDirection,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = UcBlue)
        ) {
            Icon(Icons.Outlined.Directions, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Lihat arah ke area", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }

        Spacer(Modifier.height(16.dp))
    }
}
