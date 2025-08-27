package com.example.pharmacyapp.presentation.screens.login

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pharmacyapp.R
import com.example.pharmacyapp.presentation.components.AuthCustomTextField
import com.example.pharmacyapp.presentation.components.CustomButton
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.auth_screen.login.event.LoginEvents
import com.example.pharmacyapp.presentation.screens.login.event.SignUpEvents
import com.example.pharmacyapp.presentation.screens.login.view_model.SignUpViewModel

@Composable
fun SignUpScreen(
    navController: NavController,
    viewModel: SignUpViewModel = hiltViewModel(),

    ){
    var passwordVisible by remember { mutableStateOf(false) }
    val state = viewModel.state.value
    val authState = viewModel.authState.value

    Column (
        modifier = Modifier.padding(16.dp) .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (authState.isSuccessful){
            LaunchedEffect(Unit) {
                navController.navigate(Screens.LoginScreen.route)
            }
        }
        AuthCustomTextField(
            value = state.firstName,
            onValueChange = { viewModel.onEvent(SignUpEvents.FirstNameChange(it)) },
            label = "First Name",
            placeholder = "Enter you first name",
            error = state.firstNameError,
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        AuthCustomTextField(
            value = state.lastName,
            onValueChange = { viewModel.onEvent(SignUpEvents.LastNameChange(it)) },
            label = "Last Name",
            placeholder = "Enter you Last name",
            error = state.firstNameError,
            keyboardType = KeyboardType.Text,
        )
        Spacer(modifier = Modifier.height(12.dp))

        AuthCustomTextField(
            value = state.phoneNumber,
            onValueChange = { viewModel.onEvent(SignUpEvents.PhoneNumberChange(it)) },
            label = "Phone Number",
            placeholder = "Enter you phone number",
            error = state.phoneNumberError,
            keyboardType = KeyboardType.Number,
        )
        Spacer(modifier = Modifier.height(12.dp))

        AuthCustomTextField(
            value = state.email,
            onValueChange = { viewModel.onEvent(SignUpEvents.EmailChange(it)) },
            label = "Email",
            placeholder = "example@email.com",
            error = state.emailError,
            leadingIcon = Icons.Default.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Done
        )
        Spacer(modifier = Modifier.height(12.dp))

        AuthCustomTextField(
            value = state.password,
            onValueChange = { viewModel.onEvent(SignUpEvents.PasswordChange(it)) },
            label = "Password",
            error = state.passwordError,
            placeholder = "password",
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                val image = if (passwordVisible) {

                    painterResource(id = R.drawable.eye2)
                } else {
                    painterResource(id = R.drawable.eye1)
                }

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(painter = image, contentDescription = "Toggle password visibility")

                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardType = KeyboardType.Password,

            )

        Spacer(modifier = Modifier.height(16.dp))
        CustomButton(
            text = "SignUp",
            onClick = {viewModel.onEvent(SignUpEvents.SignUpBtn)},
            isLoading = authState.isLoading,
            fontSize = 18.sp,
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text("Already have an account? Login", modifier = Modifier.clickable {

            navController.navigate(Screens.LoginScreen.route)
        })
        Spacer(modifier = Modifier.height(16.dp))

    }
}