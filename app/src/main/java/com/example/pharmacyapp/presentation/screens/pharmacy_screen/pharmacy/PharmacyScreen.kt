package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.Navigator
import com.example.pharmacyapp.presentation.components.AuthCustomTextField
import com.example.pharmacyapp.presentation.components.CustomButton
import com.example.pharmacyapp.presentation.components.CustomTextField
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.event.CustomerInfoEvent
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.event.PharmacyEvent
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.view_model.PharmacyViewModel

@Composable
fun PharmacyScreen(
    navController: NavController,
    viewModel: PharmacyViewModel= hiltViewModel(),

){
    val state = viewModel.state.value
    val resultStatus = viewModel.resultStatus.value

    Column(
        modifier = Modifier.padding(12.dp) .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CustomTextField(
            value = state.pharmacyName,
            onValueChange = { viewModel.onEvent(PharmacyEvent.PharmacyNameChange(it)) },
            label = "Pharmacy Name",
            placeholder = "Enter you pharmacy name",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.pharmacyReg,
            onValueChange = { viewModel.onEvent(PharmacyEvent.PharmacyRegChange(it)) },
            label = "Pharmacy Register Number",
            placeholder = "Enter you pharmacy register number",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(16.dp))
        CustomButton(
            text = "Continue",
            onClick = {  viewModel.onEvent(PharmacyEvent.PharmacyInfoBtn)},
            isLoading = resultStatus.isLoading

        )

        Spacer(modifier = Modifier.height(16.dp))
        if (resultStatus.isSuccessful){
            navController.navigate(Screens.PharmacyInfoScreen.route)
            Text("Successful: ",style = TextStyle(color = Color.Green))

        }
        Spacer(modifier = Modifier.height(16.dp))
        resultStatus.error?.let {

            Text("Error: ${it}", style = TextStyle(color = Color.Red))
        }
    }
}