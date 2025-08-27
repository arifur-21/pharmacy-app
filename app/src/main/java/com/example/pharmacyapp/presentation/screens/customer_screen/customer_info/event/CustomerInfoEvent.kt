package com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.event

sealed class CustomerInfoEvent {
    data class NameChange(val customerName: String): CustomerInfoEvent()
    data class CountryChange(val customerCountry: String): CustomerInfoEvent()
    data class CountryOfResidenceChange(val customerCountryOfResidence: String): CustomerInfoEvent()
    data class CityAndResidentialAreaChange(val customerCityAndResidentialArea: String): CustomerInfoEvent()
     data object CustomerInfoBtn: CustomerInfoEvent()
}