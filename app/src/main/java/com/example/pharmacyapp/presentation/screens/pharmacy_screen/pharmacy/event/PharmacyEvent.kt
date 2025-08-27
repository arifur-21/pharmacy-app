package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.event

sealed class PharmacyEvent {
    data class PharmacyNameChange(val pharmacyName: String): PharmacyEvent()
    data class PharmacyRegChange(val pharmacyReg: String): PharmacyEvent()
     data object PharmacyInfoBtn: PharmacyEvent()
}