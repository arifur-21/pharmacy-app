package com.example.pharmacyapp.presentation.screens.login.event

sealed class SignUpEvents {
    data class FirstNameChange(val firstName: String): SignUpEvents()
    data class LastNameChange(val lastName: String): SignUpEvents()
    data class PhoneNumberChange(val phoneNumber: String): SignUpEvents()
    data class EmailChange(val email: String): SignUpEvents()
    data class PasswordChange(val password: String): SignUpEvents()
     data object SignUpBtn: SignUpEvents()
}