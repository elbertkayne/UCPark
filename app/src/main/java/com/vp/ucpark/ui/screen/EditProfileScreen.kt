package com.vp.ucpark.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vp.ucpark.viewmodel.AuthViewModel

private val EditBg = Color(0xFFF6F9FC)
private val EditPrimaryBlue = Color(0xFF4371A8)
private val EditDarkText = Color(0xFF1E293B)
private val EditMutedText = Color(0xFF64748B)
private val EditBorder = Color(0xFFDCE4EE)
private val EditDisabledBg = Color(0xFFF1F5F9)

@Composable
fun EditProfileScreen(
    authViewModel: AuthViewModel = viewModel(),
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val uiState by authViewModel.uiState.collectAsState()
    val currentName = uiState.currentUser?.fullName ?: "Dave Bryan"
    val currentEmail = uiState.currentUser?.email ?: "dave@student.ciputra.ac.id"

    var fullName by remember(currentName) { mutableStateOf(currentName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EditBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable {
                authViewModel.clearErrors()
                onBackClick()
            }
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Kembali",
                tint = EditDarkText,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "AKUN / EDIT PROFIL",
                color = EditPrimaryBlue,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Edit profil",
            color = EditDarkText,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(18.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(EditPrimaryBlue)
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Text(
                text = "Tetap kenal, tetap terhubung.",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Perbarui informasi akun kampusmu di sini.",
                color = Color.White.copy(alpha = 0.88f),
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Nama lengkap",
            color = EditDarkText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = fullName,
            onValueChange = {
                fullName = it
                authViewModel.clearErrors()
            },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Outlined.Person, contentDescription = null, tint = EditMutedText)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = EditPrimaryBlue,
                unfocusedBorderColor = EditBorder
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Email kampus",
            color = EditDarkText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = currentEmail,
            onValueChange = {},
            enabled = false,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Outlined.Email, contentDescription = null, tint = EditMutedText)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                disabledContainerColor = EditDisabledBg,
                disabledBorderColor = EditBorder,
                disabledTextColor = EditMutedText
            )
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "*Email tidak dapat diubah !",
            color = EditMutedText,
            fontSize = 12.sp
        )

        uiState.editProfileError?.let { errorMsg ->
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = errorMsg,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (authViewModel.updateProfileName(fullName)) {
                    onSaveSuccess()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = EditPrimaryBlue)
        ) {
            Text(
                text = "Simpan perubahan",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    authViewModel.clearErrors()
                    onBackClick()
                }
                .padding(vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Batal",
                color = EditMutedText,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}