package com.example.pharmacyapp.presentation.screens.customer_screen.customer_info

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pharmacyapp.presentation.components.CustomButton
import com.example.pharmacyapp.presentation.components.CustomTextField
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.event.CustomerInfoEvent
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.view_model.CustomerInfoViewModel
import org.w3c.dom.Text

@Composable
fun CustomerInfoScreen(
    navController: NavController,
    viewModel: CustomerInfoViewModel = hiltViewModel(),
    ){
    val state = viewModel.state.value
    val resultStatus = viewModel.resultStatus.value
    Column(
        modifier = Modifier.padding(12.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        CustomTextField(
            value = state.name,
            onValueChange = { viewModel.onEvent(CustomerInfoEvent.NameChange(it)) },
            label = "Name",
            placeholder = "Enter your name",
            error = "",
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.country,
            onValueChange = { viewModel.onEvent(CustomerInfoEvent.CountryChange(it)) },
            label = "Country",
            placeholder = "Enter your country",
            error = "",
            keyboardType = KeyboardType.Text,
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.countryOfResidence,
            onValueChange = { viewModel.onEvent(CustomerInfoEvent.CountryOfResidenceChange(it)) },
            label = "Country of residence",
            placeholder = "Enter your country of residence",
            error = "",
            keyboardType = KeyboardType.Text,
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = state.cityAndResidentArea,
            onValueChange = { viewModel.onEvent(CustomerInfoEvent.CityAndResidentialAreaChange(it)) },
            label = "City and resident area",
            placeholder = "Enter your city and resident area",
            error = "",
            keyboardType = KeyboardType.Text,
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomButton(
            text = "Continue",
            onClick = {
                viewModel.onEvent(CustomerInfoEvent.CustomerInfoBtn)

                      },
            isLoading = resultStatus.isLoading,
            fontSize = 18.sp,
            backgroundColor = Color.Green
        )

        if (resultStatus.isSuccessful){
            Text("Successful: ",style = TextStyle(color = Color.Green))
            navController.navigate(Screens.AddMedicineScreen.route)
        }
        resultStatus.error?.let {

            Text("Error: ${it}", style = TextStyle(color = Color.Red))
        }

    }

}