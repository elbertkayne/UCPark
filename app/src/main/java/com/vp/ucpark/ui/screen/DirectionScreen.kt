package com.vp.ucpark.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.R
import com.vp.ucpark.ui.theme.ScreenBg
import com.vp.ucpark.ui.theme.TextDark
import com.vp.ucpark.ui.theme.UcBlue
import com.vp.ucpark.ui.theme.UcMint
import com.vp.ucpark.viewmodel.ParkingViewModel

private const val MAPS_URL = "https://maps.app.goo.gl/1jrzd7MN56SftGUa6"

@Composable
fun DirectionScreen(viewModel: ParkingViewModel, onBack: () -> Unit) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = UcBlue)
            }
            Text("PANDUAN LOKASI", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = UcBlue)
        }

        Text("Petunjuk arah", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(Modifier.height(10.dp))

        Image(
            painter = painterResource(id = R.drawable.lapangan_basket_uc),
            contentDescription = "Foto Lapangan UC",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
        )
        Spacer(Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .border(1.dp, UcMint, RoundedCornerShape(16.dp))
                .padding(14.dp)
        ) {
            Text("TUJUAN PARKIR", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = UcBlue)
            Spacer(Modifier.height(4.dp))
            Text("UC Parkiran Lapangan Basket", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = TextDark)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(UcMint)
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    Text("${state.emptyCount} slot kosong", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark)
                }
                Spacer(Modifier.width(12.dp))
                Text("Tanpa pemesanan", fontSize = 11.sp, color = TextDark)
            }
        }

        Spacer(Modifier.height(14.dp))

        Text("Rute mobil dari lokasimu melalui Google Maps.", fontSize = 12.sp, color = TextDark)
        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(MAPS_URL))
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = UcBlue)
        ) {
            Text("Buka Google Maps", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null)
            }
        }
        Spacer(Modifier.height(12.dp))
    }
}