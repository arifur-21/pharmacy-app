package com.example.pharmacyapp.presentation.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.pharmacyapp.core.UserRoleConstants
import com.example.pharmacyapp.presentation.components.CustomButton
import com.example.pharmacyapp.presentation.screens.home.event.UserRoleEvent
import com.example.pharmacyapp.presentation.screens.home.view_model.UiEvent
import com.example.pharmacyapp.presentation.screens.home.view_model.UserRoleViewModel

@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: UserRoleViewModel = hiltViewModel()
) {
    val state by viewModel.state
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.Navigate -> navController.navigate(event.route)
                is UiEvent.ShowMessage -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Select Option", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier.padding(12.dp),
            ) {
                Button(
                    onClick = { viewModel.onEvent(UserRoleEvent.SelectRole(UserRoleConstants.CUSTOMER)) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (state.selectedRole == UserRoleConstants.CUSTOMER) Color.Green else Color.Gray
                    )
                ) { Text("Customer") }

                Spacer(modifier = Modifier.width(10.dp))

                Button(
                    onClick = { viewModel.onEvent(UserRoleEvent.SelectRole(UserRoleConstants.PHARMACY)) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (state.selectedRole == UserRoleConstants.PHARMACY) Color.Green else Color.Gray
                    )
                ) { Text("Pharmacy") }

            }

            Spacer(modifier = Modifier.height(30.dp))

            CustomButton(
                text = "Continue",
                onClick = {viewModel.onEvent(UserRoleEvent.RoleBtn)
                },
                enabled = state.selectedRole != null
            )

        }
    }

