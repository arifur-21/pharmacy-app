package com.example.pharmacyapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pharmacyapp.presentation.screens.auth_screen.login.LoginScreen
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.AddMedicineScreen
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.CustomerInfoScreen
import com.example.pharmacyapp.presentation.screens.home.HomeScreen
import com.example.pharmacyapp.presentation.screens.login.SignUpScreen
import com.example.pharmacyapp.presentation.screens.medicine_screen.GetMedicineScreen
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.GetPharmacyListScreen
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.PharmacyScreen
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.PharmacyInfoScreen

@Composable
fun AppNavigationItem(
    navHostController: NavHostController
) {


    NavHost(navController = navHostController,
        startDestination = Screens.LoginScreen.route) {

        composable(route = Screens.LoginScreen.route) {
            LoginScreen(navHostController)
        }

        composable(route = Screens.SignUpScreen.route) {
            SignUpScreen(navHostController)
        }
        composable(route= Screens.HomeScreen.route) {
          HomeScreen(navHostController)
        }

        composable(route = Screens.CustomerScreen.route) {
            CustomerInfoScreen(navHostController)
        }

        composable(route = Screens.PharmacyScreen.route) {
            PharmacyScreen(navHostController)
        }
        composable(route = Screens.PharmacyInfoScreen.route) {
            PharmacyInfoScreen(navHostController)
        }

        composable(route = Screens.GetPharmacyListScreen.route) {
            GetPharmacyListScreen(navHostController)
        }
        composable(route = Screens.AddMedicineScreen.route) {

            AddMedicineScreen(navHostController)
        }
        composable(route = Screens.GetMedicineScreen.route) {

            GetMedicineScreen(navHostController)
        }
    }

}