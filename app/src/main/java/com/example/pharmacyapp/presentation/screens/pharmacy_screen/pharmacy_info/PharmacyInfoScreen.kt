package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.pharmacyapp.presentation.components.CustomButton
import com.example.pharmacyapp.presentation.components.CustomTextField
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.event.PharmacyInfoEvent
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.view_model.PharmacyInfoViewModel

@Composable
fun PharmacyInfoScreen(
    navController: NavController,
    viewModel: PharmacyInfoViewModel = hiltViewModel()
) {

    val state = viewModel.state.value
    val resultStatus = viewModel.resultStatus.value

    Column(
        modifier = Modifier.padding(16.dp) .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CustomTextField(
            value = state.pharmacyStreet,
            onValueChange = { viewModel.onEvent(PharmacyInfoEvent.PharmacyStreetChange(it)) },
            label = "Street",
            placeholder = "Enter you street",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.pharmacyCity,
            onValueChange = { viewModel.onEvent(PharmacyInfoEvent.PharmacyCityChange(it)) },
            label = "City",
            placeholder = "Enter your city",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.pharmacyState,
            onValueChange = { viewModel.onEvent(PharmacyInfoEvent.PharmacyStateChange(it)) },
            label = "State",
            placeholder = "Enter you state",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.pharmacyCountry,
            onValueChange = { viewModel.onEvent(PharmacyInfoEvent.PharmacyCountryChange(it)) },
            label = "Country",
            placeholder = "Enter your country",
            error = "",
            keyboardType = KeyboardType.Text,
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomButton(
            text = "Continue",
            onClick = { viewModel.onEvent(PharmacyInfoEvent.PharmacyInfoBtn)},
            isLoading = resultStatus.isLoading,
        )
        Spacer(modifier = Modifier.height(16.dp))
        if (resultStatus.isSuccessful){
            navController.navigate(Screens.GetPharmacyListScreen.route)
         //   Text(" Pharmacy Info add Successful: ",style = TextStyle(color = Color.Green))
        }
        Spacer(modifier = Modifier.height(16.dp))
        resultStatus.error?.let {

            Text("Error: ${it}", style = TextStyle(color = Color.Red))
        }
    }
}