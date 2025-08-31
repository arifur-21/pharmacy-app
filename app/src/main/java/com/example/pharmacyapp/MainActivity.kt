package com.example.pharmacyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.pharmacyapp.presentation.navigation.AppNavigationItem
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.AddMedicineScreen
import com.example.pharmacyapp.presentation.screens.medicine_screen.GetMedicineScreen
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.GetPharmacyListScreen
import com.example.pharmacyapp.ui.theme.PharmacyAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PharmacyAppTheme {
               Surface (color = MaterialTheme.colorScheme.background) {

                   val navController = rememberNavController()
                   AppNavigationItem(navController)


               }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PharmacyAppTheme {
        Greeting("Android")
    }
}