package com.example.andro_asas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.andro_asas.data.DatabaseHelper
import com.example.andro_asas.ui.screens.LoginScreen
import com.example.andro_asas.ui.screens.ProfileScreen
import com.example.andro_asas.ui.screens.RegisterScreen
import com.example.andro_asas.ui.theme.AndroAsasTheme

enum class ScreenState {
    LOGIN, REGISTER, PROFILE
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dbHelper = DatabaseHelper(this)

        setContent {
            AndroAsasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentScreen by remember {
                        mutableStateOf(if (dbHelper.isLoggedIn()) ScreenState.PROFILE else ScreenState.LOGIN)
                    }
                    var loginError by remember { mutableStateOf<String?>(null) }
                    var registerError by remember { mutableStateOf<String?>(null) }
                    var userProfile by remember { mutableStateOf(dbHelper.getLoggedInProfile()) }

                    when (currentScreen) {
                        ScreenState.LOGIN -> {
                            LoginScreen(
                                onLoginClick = { email, pass ->
                                    if (email.isBlank() || pass.isBlank()) {
                                        loginError = "Email dan kata sandi wajib diisi."
                                        false
                                    } else if (dbHelper.validateLogin(email, pass)) {
                                        dbHelper.setLoggedInUser(email)
                                        userProfile = dbHelper.getLoggedInProfile()
                                        loginError = null
                                        currentScreen = ScreenState.PROFILE
                                        true
                                    } else {
                                        loginError = "Email atau kata sandi tidak cocok."
                                        false
                                    }
                                },
                                onNavigateToRegister = {
                                    loginError = null
                                    currentScreen = ScreenState.REGISTER
                                },
                                errorMessage = loginError
                            )
                        }
                        ScreenState.REGISTER -> {
                            RegisterScreen(
                                onRegisterClick = { name, email, pass, confirm ->
                                    if (name.isBlank() || email.isBlank() || pass.isBlank()) {
                                        registerError = "Semua bidang wajib diisi."
                                    } else if (!email.contains("@")) {
                                        registerError = "Format email tidak valid."
                                    } else if (pass.length < 6) {
                                        registerError = "Kata sandi minimal 6 karakter."
                                    } else if (pass != confirm) {
                                        registerError = "Konfirmasi kata sandi tidak sama."
                                    } else if (dbHelper.isEmailExists(email)) {
                                        registerError = "Email sudah terdaftar."
                                    } else if (dbHelper.registerUser(name, email, pass)) {
                                        dbHelper.setLoggedInUser(email)
                                        userProfile = dbHelper.getLoggedInProfile()
                                        registerError = null
                                        currentScreen = ScreenState.PROFILE
                                    } else {
                                        registerError = "Gagal menyimpan akun."
                                    }
                                },
                                onNavigateToLogin = {
                                    registerError = null
                                    currentScreen = ScreenState.LOGIN
                                },
                                errorMessage = registerError
                            )
                        }
                        ScreenState.PROFILE -> {
                            ProfileScreen(
                                profile = userProfile,
                                onSaveProfile = { newName, newBio, newPhone ->
                                    dbHelper.updateProfile(userProfile.email, newName, newBio, newPhone)
                                    userProfile = dbHelper.getLoggedInProfile()
                                },
                                onLogout = {
                                    dbHelper.logout()
                                    currentScreen = ScreenState.LOGIN
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
