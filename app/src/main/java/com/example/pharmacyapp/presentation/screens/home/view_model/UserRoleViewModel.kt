package com.example.pharmacyapp.presentation.screens.home.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.UserRoleConstants
import com.example.pharmacyapp.presentation.navigation.Screens
import com.example.pharmacyapp.presentation.screens.home.event.UserRoleEvent
import com.example.pharmacyapp.presentation.screens.home.state.UserRoleState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserRoleViewModel @Inject constructor(

) : ViewModel() {
    private val _state = mutableStateOf(UserRoleState())
    val state: State<UserRoleState> = _state


    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    fun onEvent(event: UserRoleEvent){
        when(event){

            is UserRoleEvent.SelectRole -> {   _state.value = _state.value.copy(selectedRole = event.role)}

            UserRoleEvent.RoleBtn -> {
                viewModelScope.launch {
                    when(_state.value.selectedRole) {
                        UserRoleConstants.CUSTOMER -> _uiEvent.send(UiEvent.Navigate(Screens.CustomerScreen.route))
                        UserRoleConstants.PHARMACY -> _uiEvent.send(UiEvent.Navigate(Screens.PharmacyScreen.route))
                        null -> _uiEvent.send(UiEvent.ShowMessage("Please select a role"))
                    }
                }
            }
        }
    }
}

sealed class UiEvent {
    data class Navigate(val route: String) : UiEvent()
    data class ShowMessage(val message: String) : UiEvent()
}