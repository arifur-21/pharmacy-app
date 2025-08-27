package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.use_cases.pharmacy.AddPharmacyInfoUseCase
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.event.PharmacyInfoEvent
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy_info.state.PharmacyInfoState
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PharmacyInfoViewModel @Inject constructor(
    private val pharmacyUseCase: AddPharmacyInfoUseCase
): ViewModel() {

    private val _resultStatus = mutableStateOf(ResultStatus())
    var resultStatus: State<ResultStatus> = _resultStatus

    private val _state = mutableStateOf(PharmacyInfoState())
    var state: State<PharmacyInfoState> = _state

    fun onEvent(event: PharmacyInfoEvent){
        when(event){
            is PharmacyInfoEvent.PharmacyStreetChange-> _state.value = _state.value.copy(pharmacyStreet = event.pharmacyStreet)
            is PharmacyInfoEvent.PharmacyCityChange-> _state.value = _state.value.copy(pharmacyCity = event.pharmacyCity)
            is PharmacyInfoEvent.PharmacyStateChange-> _state.value = _state.value.copy(pharmacyState = event.pharmacyState)
            is PharmacyInfoEvent.PharmacyCountryChange -> _state.value = _state.value.copy(pharmacyCountry = event.pharmacyCountry)

            PharmacyInfoEvent.PharmacyInfoBtn -> pharmacyInfo()

        }
    }


    private fun pharmacyInfo() = viewModelScope.launch {

        val pharmacyInfo = PharmacyInfoModel(
            pharmacyStreet = state.value.pharmacyStreet,
            pharmacyCity = state.value.pharmacyCity,
            pharmacyState = state.value.pharmacyState,
            pharmacyCountry = state.value.pharmacyCountry
        )

        pharmacyUseCase.invoke(pharmacyInfo).onEach {result->
            when(result){
                is Resource.Loading -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true)}
                is Resource.Error -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true, error = result.message)}
                is Resource.Success -> { _resultStatus.value = _resultStatus.value.copy(isLoading = false, isSuccessful = true)}
            }

        }.launchIn(this)



    }
}