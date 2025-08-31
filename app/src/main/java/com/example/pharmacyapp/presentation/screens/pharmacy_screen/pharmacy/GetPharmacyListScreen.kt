package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.AddMedicineScreen
import com.example.pharmacyapp.presentation.screens.medicine_screen.GetMedicineScreen
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.view_model.PharmacyViewModel

@Composable
fun GetPharmacyListScreen(
    navController: NavController,
    viewModel: PharmacyViewModel = hiltViewModel())
{
    val state = viewModel.status.value

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            !state.error.isNullOrEmpty() -> {
                Text(
                    text = state.error,
                    color = Color.Red,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            else -> {
                Text("Pharmacy List", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    items(state.data) { pharmacy ->
                        PharmacyItem(pharmacy, navController)
                        }
                    }
                }
            }
        }
    }


@Composable
fun PharmacyItem(pharmacy: PharmacyModel, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                navController.navigate(Screens.GetMedicineScreen.route)

            },
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Name: ${pharmacy.pharmacyName}", fontWeight = FontWeight.Bold)
            Text(text = "Reg: ${pharmacy.pharmacyReg}")

        }
    }
}
