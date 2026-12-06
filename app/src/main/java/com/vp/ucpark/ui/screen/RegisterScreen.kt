package com.vp.ucpark.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vp.ucpark.viewmodel.AuthViewModel

private val RegBg = Color(0xFFF6F9FC)
private val RegPrimaryBlue = Color(0xFF4371A8)
private val RegDarkText = Color(0xFF1E293B)
private val RegMutedText = Color(0xFF64748B)
private val RegBadgeBg = Color(0xFFCDE9F6)
private val RegBorder = Color(0xFFDCE4EE)

@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val uiState by authViewModel.uiState.collectAsState()

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RegBg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(RegPrimaryBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "P",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "UC PARK",
                    color = RegDarkText,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    letterSpacing = 0.5.sp
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(RegBadgeBg)
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "CIPUTRA SURABAYA",
                    color = RegPrimaryBlue,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "02 / DAFTAR",
            color = RegMutedText,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.8.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Mulai dari sini.",
            color = RegDarkText,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Satu akun untuk pantau parkir kampus.",
            color = RegMutedText,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Nama lengkap",
            color = RegDarkText,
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
            placeholder = {
                Text("Nama kamu", color = RegMutedText, fontSize = 14.sp)
            },
            leadingIcon = {
                Icon(Icons.Outlined.Person, contentDescription = null, tint = RegMutedText)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = RegPrimaryBlue,
                unfocusedBorderColor = RegBorder
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Email kampus",
            color = RegDarkText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                authViewModel.clearErrors()
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("nama@student.ciputra.ac.id", color = RegMutedText, fontSize = 14.sp)
            },
            leadingIcon = {
                Icon(Icons.Outlined.Email, contentDescription = null, tint = RegMutedText)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = RegPrimaryBlue,
                unfocusedBorderColor = RegBorder
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Kata sandi",
            color = RegDarkText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                authViewModel.clearErrors()
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Minimal 8 karakter", color = RegMutedText, fontSize = 14.sp)
            },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = RegMutedText)
            },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = "Toggle kata sandi",
                        tint = RegMutedText
                    )
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = RegPrimaryBlue,
                unfocusedBorderColor = RegBorder
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Konfirmasi kata sandi",
            color = RegDarkText,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                authViewModel.clearErrors()
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Ulangi kata sandi", color = RegMutedText, fontSize = 14.sp)
            },
            leadingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null, tint = RegMutedText)
            },
            trailingIcon = {
                IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                    Icon(
                        imageVector = if (confirmPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = "Toggle konfirmasi kata sandi",
                        tint = RegMutedText
                    )
                }
            },
            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = RegPrimaryBlue,
                unfocusedBorderColor = RegBorder
            )
        )

        uiState.registerError?.let { errorMsg ->
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = errorMsg,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Button(
            onClick = {
                if (authViewModel.register(fullName, email, password, confirmPassword)) {
                    onRegisterSuccess()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RegPrimaryBlue)
        ) {
            Text(
                text = "Buat akun",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = RegMutedText)) {
                    append("Dengan mendaftar, kamu menyetujui\n")
                }
                withStyle(SpanStyle(color = RegPrimaryBlue, fontWeight = FontWeight.SemiBold)) {
                    append("Ketentuan penggunaan & Privasi UC Park.")
                }
            },
            fontSize = 12.sp,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Sudah punya akun? ",
                color = RegMutedText,
                fontSize = 13.sp
            )
            Text(
                text = "Masuk",
                color = RegPrimaryBlue,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    authViewModel.clearErrors()
                    onNavigateToLogin()
                }
            )
        }
    }
}