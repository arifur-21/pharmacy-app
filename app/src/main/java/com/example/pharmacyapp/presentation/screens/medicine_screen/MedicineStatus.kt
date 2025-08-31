package com.example.pharmacyapp.presentation.screens.medicine_screen

import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel

data class MedicineStatus(
    val isLoading: Boolean = false,
    val isSuccessful: Boolean = false,
    val data : List<MedicineModel> = emptyList(),
    val error: String? = null
)

