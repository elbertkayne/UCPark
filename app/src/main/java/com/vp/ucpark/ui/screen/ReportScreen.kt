package com.vp.ucpark.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.ui.theme.ParkColors

data class ParkingReport(
    val author: String,
    val timeAgo: String,
    val title: String,
    val description: String,
    val status: String,
    val isMine: Boolean = false
)

@Composable
fun ReportListScreen(
    reports: List<ParkingReport>,
    onBack: () -> Unit,
    onCreateReport: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ParkColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, modifier = Modifier.size(32.dp)) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = ParkColors.Blue
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                "KOMUNITAS / REPORT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = ParkColors.Blue
            )
        }

        Spacer(Modifier.height(6.dp))
        Text(
            "Report",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = ParkColors.Navy
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "Report Anda dan pengguna lain, dalam satu tempat.",
            fontSize = 14.sp,
            color = ParkColors.Muted
        )

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = onCreateReport,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ParkColors.Blue)
        ) {
            Text(
                "Buat report",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "REPORT TERBARU",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = ParkColors.Muted
            )
            Text(
                "${reports.size} report",
                fontSize = 12.sp,
                color = ParkColors.Muted
            )
        }

        Spacer(Modifier.height(12.dp))

        reports.forEach { report ->
            ReportCard(report)
            Spacer(Modifier.height(12.dp))
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun ReportCard(report: ParkingReport) {
    val badgeBg = when (report.status) {
        "Menunggu" -> ParkColors.Sky
        else -> ParkColors.Mint
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = ParkColors.White,
        border = BorderStroke(1.dp, ParkColors.Border),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    report.author,
                    fontSize = 12.sp,
                    fontWeight = if (report.isMine) FontWeight.Bold else FontWeight.Normal,
                    color = if (report.isMine) ParkColors.Blue else ParkColors.Muted
                )
                Text(
                    report.timeAgo,
                    fontSize = 11.sp,
                    color = ParkColors.Muted
                )
            }

            Spacer(Modifier.height(6.dp))
            Text(
                report.title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = ParkColors.Navy
            )
            Spacer(Modifier.height(4.dp))
            Text(
                report.description,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = ParkColors.Muted
            )
            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(badgeBg)
                        .padding(horizontal = 14.dp, vertical = 5.dp)
                ) {
                    Text(
                        report.status,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = ParkColors.Navy
                    )
                }

                if (report.isMine) {
                    Text(
                        "Report Anda",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = ParkColors.Blue
                    )
                }
            }
        }
    }
}

@Composable
fun CreateReportScreen(
    onBack: () -> Unit,
    onSubmit: (title: String, description: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        selectedImageUri = uri
    }

    val isValid = title.isNotBlank() && description.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ParkColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack, modifier = Modifier.size(32.dp)) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Kembali",
                    tint = ParkColors.Blue
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                "BANTUAN / REPORT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = ParkColors.Blue
            )
        }

        Spacer(Modifier.height(6.dp))
        Text(
            "Isi Report",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = ParkColors.Navy
        )
        Spacer(Modifier.height(16.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = ParkColors.Blue,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "Bantu parkir jadi lebih baik.",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Temukan kendala? Ceritakan di sini, ya.",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp
                )
            }
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "Judul report *",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = ParkColors.Navy
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            placeholder = {
                Text(
                    "Contoh: Slot terisi tapi terlihat kosong",
                    color = ParkColors.Muted,
                    fontSize = 13.sp
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = ParkColors.White,
                unfocusedContainerColor = ParkColors.White,
                focusedBorderColor = ParkColors.Blue,
                unfocusedBorderColor = ParkColors.Border
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text(
            "Deskripsi *",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = ParkColors.Navy
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            placeholder = {
                Text(
                    "Ceritakan kendalanya, termasuk lokasi dan waktu kejadian.",
                    color = ParkColors.Muted,
                    fontSize = 13.sp
                )
            },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = ParkColors.White,
                unfocusedContainerColor = ParkColors.White,
                focusedBorderColor = ParkColors.Blue,
                unfocusedBorderColor = ParkColors.Border
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
        )

        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Gambar",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = ParkColors.Navy
            )
            Spacer(Modifier.width(8.dp))
            Text(
                "Opsional",
                fontSize = 12.sp,
                color = ParkColors.Muted
            )
        }
        Spacer(Modifier.height(8.dp))

        val borderColor = ParkColors.Border
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ParkColors.White)
                .drawBehind {
                    drawRoundRect(
                        color = borderColor,
                        style = Stroke(
                            width = 3f,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f))
                        ),
                        cornerRadius = CornerRadius(16.dp.toPx())
                    )
                }
                .clickable { imagePicker.launch("image/*") }
                .padding(vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(ParkColors.Mint)
                        .padding(horizontal = 24.dp, vertical = 10.dp)
                ) {
                    Text(
                        if (selectedImageUri != null) "Gambar terpilih ✓" else "Pilih gambar",
                        color = ParkColors.Navy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    "JPG atau PNG · Maks. 5 MB",
                    fontSize = 11.sp,
                    color = ParkColors.Muted
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (isValid) {
                    onSubmit(title.trim(), description.trim())
                }
            },
            enabled = isValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ParkColors.Blue,
                disabledContainerColor = ParkColors.Blue.copy(alpha = 0.5f)
            )
        ) {
            Text(
                "Kirim report",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        Spacer(Modifier.height(8.dp))
        Text(
            "* Judul dan deskripsi wajib diisi.",
            fontSize = 11.sp,
            color = ParkColors.Muted,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(16.dp))
    }
}