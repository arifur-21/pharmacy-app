package com.example.pharmacyapp.presentation.screens.auth_screen.login.view_model


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.domain.use_cases.auth_use_cae.LoginUseCase
import com.example.pharmacyapp.presentation.screens.auth_screen.login.event.LoginEvents
import com.example.pharmacyapp.presentation.screens.auth_screen.login.state.LoginState
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _authState = mutableStateOf(ResultStatus())
    var authState: State<ResultStatus> = _authState

    private val _state = mutableStateOf(LoginState())
    var state: State<LoginState> = _state

    fun onEvent(event: LoginEvents){
        when(event){
            is LoginEvents.EmailChange -> {
                _state.value = _state.value.copy(email = event.email)
            }
            is LoginEvents.PasswordChange -> {
                _state.value = _state.value.copy(password = event.password)
            }
            LoginEvents.LoginBtn -> {
                login()
            }

        }
    }

    private fun login() = viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true)
            loginUseCase.invoke(state.value.email, state.value.password).collect { result ->
                _authState.value = when {
                    result.isSuccess -> ResultStatus(isSuccessful = true, isLoading = false)
                    result.isFailure -> ResultStatus(error = result.exceptionOrNull()?.message, isLoading = false)
                    else -> ResultStatus()
                }
            }
    }
}