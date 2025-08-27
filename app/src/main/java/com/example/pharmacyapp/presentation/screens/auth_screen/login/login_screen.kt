package com.example.pharmacyapp.presentation.screens.auth_screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import com.example.pharmacyapp.presentation.screens.auth_screen.login.view_model.LoginViewModel

@Composable
fun LoginScreen(
    navController: NavController ,
    viewModel: LoginViewModel = hiltViewModel(),
){

    val state = viewModel.state.value
    val authState = viewModel.authState.value

    var passwordVisible by remember { mutableStateOf(false) }

    Column (
        modifier = Modifier.padding(16.dp) .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (authState.isSuccessful){
            LaunchedEffect(Unit) {
                navController.navigate(Screens.HomeScreen.route)
            }
        }

        AuthCustomTextField(
            value = state.email,
            onValueChange = { viewModel.onEvent(LoginEvents.EmailChange(it)) },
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
            onValueChange = { viewModel.onEvent(LoginEvents.PasswordChange(it)) },
            label = "Password",
            error = state.passwordError,
            placeholder = "password",
            leadingIcon = Icons.Default.Lock,
            trailingIcon = {
                val image = if (passwordVisible) {
                    painterResource(id = R.drawable.lock1)
                } else {
                    painterResource(id = R.drawable.unlock)
                }

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(painter = image, contentDescription = "Toggle password visibility",
                        modifier = Modifier.size(24.dp))

                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardType = KeyboardType.Password,

            )

        Spacer(modifier = Modifier.height(16.dp))
        CustomButton(
            text = "Login",
            onClick = {viewModel.onEvent(LoginEvents.LoginBtn)},
            isLoading = authState.isLoading,
            fontSize = 18.sp,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Don't have an account? Create", modifier = Modifier.clickable {
            navController.navigate(Screens.SignUpScreen.route)
        })

    }
}
