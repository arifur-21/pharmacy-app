package com.example.pharmacyapp.presentation.navigation

sealed class Screens(val route: String){
    data object LoginScreen: Screens("login")
    data object SignUpScreen: Screens("signup")
    data object  HomeScreen: Screens("home")
    data object  CustomerScreen: Screens("customer")
    data object  PharmacyScreen: Screens("pharmacy")
    data object  PharmacyInfoScreen: Screens("pharmacy_info")
}