package com.example.pharmacyapp.presentation.screens.auth_screen.login.state

data class LoginState(
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,

)
