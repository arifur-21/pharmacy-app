package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.event

sealed class PharmacyInfoEvent {
    data class PharmacyStreetChange(val pharmacyStreet: String): PharmacyInfoEvent()
    data class PharmacyCityChange(val pharmacyCity: String): PharmacyInfoEvent()
    data class PharmacyStateChange(val pharmacyState: String): PharmacyInfoEvent()
    data class PharmacyCountryChange(val pharmacyCountry: String): PharmacyInfoEvent()
     data object PharmacyInfoBtn: PharmacyInfoEvent()

}