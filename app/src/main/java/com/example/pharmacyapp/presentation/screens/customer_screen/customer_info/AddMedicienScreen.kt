package com.example.pharmacyapp.presentation.screens.customer_screen.customer_info

import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.view_model.AddPharmacyViewModel

@Composable
fun AddMedicineScreen(
    navController: NavController,
    viewModel: AddPharmacyViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    var medicineName by remember { mutableStateOf("") }
    var medicinePrice by remember { mutableStateOf("") }
    var medicineQty by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.toastMessage.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Button(
            onClick = {

        navController.navigate(Screens.HomeScreen.route)
            },

        ) {
            Text("Back Button")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Select Pharmacy", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(16.dp))

        // Medicine Name
        OutlinedTextField(
            value = medicineName,
            onValueChange = { medicineName = it },
            label = { Text("Medicine Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Medicine Price
        OutlinedTextField(
            value = medicinePrice,
            onValueChange = { medicinePrice = it },
            label = { Text("Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Medicine Quantity
        OutlinedTextField(
            value = medicineQty,
            onValueChange = { medicineQty = it },
            label = { Text("Quantity") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val med = MedicineModel(
                    name = medicineName,
                    price = medicinePrice,
                    quantity = medicineQty
                )
                viewModel.addMedicine( med)

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Medicine")
        }
    }
}
