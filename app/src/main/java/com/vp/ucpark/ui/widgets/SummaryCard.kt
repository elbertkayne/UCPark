package com.vp.ucpark.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.ui.theme.UcBlue

@Composable
fun SummaryCard(empty: Int, occupied: Int, total: Int, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(UcBlue)
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text("$empty", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(" kosong", color = Color.White, fontSize = 12.sp)
        }
        Box(Modifier.width(1.dp).height(36.dp).background(Color.White.copy(alpha = 0.4f)))
        Row(verticalAlignment = Alignment.Bottom) {
            Text("$occupied", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(" terisi", color = Color.White, fontSize = 12.sp)
        }
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
            Text("$total SLOT", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}
