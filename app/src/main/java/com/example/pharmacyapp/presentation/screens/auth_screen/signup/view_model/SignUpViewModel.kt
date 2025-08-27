package com.example.pharmacyapp.presentation.screens.login.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.use_cases.auth_use_cae.SignUpUseCase
import com.example.pharmacyapp.presentation.screens.login.event.SignUpEvents
import com.example.pharmacyapp.presentation.screens.login.state.SignUpStates
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signUpUseCase: SignUpUseCase
): ViewModel() {

    private val _authState = mutableStateOf(ResultStatus())
    var authState: State<ResultStatus> = _authState

    private val _state = mutableStateOf(SignUpStates())
    var state: State<SignUpStates> = _state

    fun onEvent(event: SignUpEvents){
        when(event){
            is SignUpEvents.FirstNameChange-> _state.value = _state.value.copy(firstName = event.firstName)
            is SignUpEvents.LastNameChange-> _state.value = _state.value.copy(lastName = event.lastName)
            is SignUpEvents.PhoneNumberChange-> _state.value = _state.value.copy(phoneNumber = event.phoneNumber)
            is SignUpEvents.EmailChange -> _state.value = _state.value.copy(email = event.email)
            is SignUpEvents.PasswordChange -> _state.value = _state.value.copy(password = event.password)
            SignUpEvents.SignUpBtn -> signUp()
            else -> {}
        }
    }


  private fun signUp() = viewModelScope.launch {
        _authState.value = _authState.value.copy(isLoading = true)


      val user = User(
          firstName = state.value.firstName,
          lastName = state.value.lastName,
          phone = state.value.phoneNumber,
          email = state.value.email,
      )

            signUpUseCase.invoke(state.value.email, state.value.password,user).collect{result->
                _authState.value = when {
                    result.isSuccess -> ResultStatus(isSuccessful = true, isLoading = false)
                    result.isFailure -> ResultStatus(error = result.exceptionOrNull()?.message, isLoading = false)
                    else -> ResultStatus()
                }


        }
    }

}