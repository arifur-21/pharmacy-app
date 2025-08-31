package com.example.pharmacyapp.presentation.screens.state

import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel

data class ResultStatus(
    val isLoading: Boolean = false,
    val isSuccessful: Boolean = false,
    val data : List<PharmacyModel> = emptyList(),
    val error: String? = null
)
