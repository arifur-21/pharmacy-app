package com.example.pharmacyapp.presentation.screens.state

data class ResultStatus(
    val isLoading: Boolean = false,
    val isSuccessful: Boolean = false,
    val error: String? = null
)
