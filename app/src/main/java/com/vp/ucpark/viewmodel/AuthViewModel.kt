package com.vp.ucpark.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class UserAccount(
    val fullName: String,
    val email: String,
    val password: String
)

data class AuthUiState(
    val currentUser: UserAccount? = UserAccount(
        fullName = "Dave Bryan",
        email = "dave@student.ciputra.ac.id",
        password = "password123"
    ),
    val registeredUsers: List<UserAccount> = listOf(
        UserAccount(
            fullName = "Dave Bryan",
            email = "dave@student.ciputra.ac.id",
            password = "password123"
        )
    ),
    val isLoggedIn: Boolean = true,
    val loginError: String? = null,
    val registerError: String? = null,
    val editProfileError: String? = null,
    val profileSavedMessage: String? = null
)

class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val campusEmailDomain = "@student.ciputra.ac.id"

    fun clearErrors() {
        _uiState.update {
            it.copy(
                loginError = null,
                registerError = null,
                editProfileError = null,
                profileSavedMessage = null
            )
        }
    }

    fun login(emailInput: String, passwordInput: String): Boolean {
        val cleanEmail = emailInput.trim().lowercase()
        val cleanPassword = passwordInput

        if (cleanEmail.isEmpty()) {
            _uiState.update { it.copy(loginError = "Email kampus wajib diisi.") }
            return false
        }
        if (!cleanEmail.endsWith(campusEmailDomain)) {
            _uiState.update {
                it.copy(loginError = "Gunakan email kampus berakhiran $campusEmailDomain.")
            }
            return false
        }
        if (cleanPassword.length < 8) {
            _uiState.update {
                it.copy(loginError = "Kata sandi minimal 8 karakter.")
            }
            return false
        }

        val matchedUser = _uiState.value.registeredUsers.find {
            it.email.equals(cleanEmail, ignoreCase = true) && it.password == cleanPassword
        }

        return if (matchedUser != null) {
            _uiState.update {
                it.copy(
                    currentUser = matchedUser,
                    isLoggedIn = true,
                    loginError = null
                )
            }
            true
        } else {
            _uiState.update {
                it.copy(loginError = "Email kampus atau kata sandi tidak sesuai.")
            }
            false
        }
    }

    fun register(
        fullNameInput: String,
        emailInput: String,
        passwordInput: String,
        confirmPasswordInput: String
    ): Boolean {
        val cleanName = fullNameInput.trim()
        val cleanEmail = emailInput.trim().lowercase()

        if (cleanName.isEmpty()) {
            _uiState.update { it.copy(registerError = "Nama lengkap wajib diisi.") }
            return false
        }
        if (cleanEmail.isEmpty()) {
            _uiState.update { it.copy(registerError = "Email kampus wajib diisi.") }
            return false
        }
        if (!cleanEmail.endsWith(campusEmailDomain)) {
            _uiState.update {
                it.copy(registerError = "Email harus menggunakan domain $campusEmailDomain.")
            }
            return false
        }
        if (passwordInput.length < 8) {
            _uiState.update {
                it.copy(registerError = "Kata sandi minimal 8 karakter.")
            }
            return false
        }
        if (confirmPasswordInput != passwordInput) {
            _uiState.update {
                it.copy(registerError = "Konfirmasi kata sandi tidak sama.")
            }
            return false
        }

        val emailExists = _uiState.value.registeredUsers.any {
            it.email.equals(cleanEmail, ignoreCase = true)
        }
        if (emailExists) {
            _uiState.update {
                it.copy(registerError = "Email kampus ini sudah terdaftar.")
            }
            return false
        }

        val newUser = UserAccount(
            fullName = cleanName,
            email = cleanEmail,
            password = passwordInput
        )

        _uiState.update { state ->
            state.copy(
                currentUser = newUser,
                registeredUsers = state.registeredUsers + newUser,
                isLoggedIn = true,
                registerError = null,
                loginError = null
            )
        }
        return true
    }

    fun updateProfileName(newNameInput: String): Boolean {
        val cleanName = newNameInput.trim()
        if (cleanName.isEmpty()) {
            _uiState.update {
                it.copy(
                    editProfileError = "Nama lengkap tidak boleh kosong.",
                    profileSavedMessage = null
                )
            }
            return false
        }

        val activeUser = _uiState.value.currentUser ?: return false
        val updatedUser = activeUser.copy(fullName = cleanName)

        _uiState.update { state ->
            state.copy(
                currentUser = updatedUser,
                registeredUsers = state.registeredUsers.map { user ->
                    if (user.email.equals(updatedUser.email, ignoreCase = true)) updatedUser else user
                },
                editProfileError = null,
                profileSavedMessage = "Perubahan profil berhasil disimpan."
            )
        }
        return true
    }

    fun logout() {
        _uiState.update {
            it.copy(
                currentUser = null,
                isLoggedIn = false,
                loginError = null,
                registerError = null,
                editProfileError = null,
                profileSavedMessage = null
            )
        }
    }
}