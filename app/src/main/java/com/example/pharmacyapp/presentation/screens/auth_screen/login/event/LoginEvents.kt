package com.example.pharmacyapp.presentation.screens.auth_screen.login.event

sealed class LoginEvents {
    data class EmailChange(val email: String): LoginEvents()
    data class PasswordChange(val password: String): LoginEvents()
    data object LoginBtn: LoginEvents()
}