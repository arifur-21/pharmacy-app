package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.view_model


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.use_cases.auth_use_cae.LoginUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.AddPharmacyUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.GetPharmacyListUseCase
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.event.PharmacyEvent
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.state.PharmacyState
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PharmacyViewModel @Inject constructor(
    private val pharmacyUseCase: AddPharmacyUseCase,
    private val getPharmacyListUseCase: GetPharmacyListUseCase
) : ViewModel() {

    private val _status = mutableStateOf(ResultStatus())
    var status: State<ResultStatus> = _status

    private val _resultStatus = mutableStateOf(ResultStatus())
    var resultStatus: State<ResultStatus> = _resultStatus

    private val _state = mutableStateOf(PharmacyState())
    var state: State<PharmacyState> = _state

    init {
        getPharmacies()
    }

    private fun getPharmacies() {
        viewModelScope.launch {
            getPharmacyListUseCase().collect { result ->
                when(result) {
                    is Resource.Loading -> {
                        _status.value = ResultStatus(isLoading = true)
                    }
                    is Resource.Success -> {
                        _status.value = ResultStatus(data = result.data)
                    }
                    is Resource.Error -> {
                        _status.value = ResultStatus(error = result.message)
                    }
                }
            }
        }
    }
    fun onEvent(event: PharmacyEvent){

        when(event){
            is PharmacyEvent.PharmacyNameChange -> _state.value = _state.value.copy(pharmacyName = event.pharmacyName)
            is PharmacyEvent.PharmacyRegChange -> _state.value = _state.value.copy(pharmacyReg = event.pharmacyReg)
            PharmacyEvent.PharmacyInfoBtn -> {
                pharmacy()
            }
        }
    }

    private fun pharmacy() = viewModelScope.launch {

        val pharmacy = PharmacyModel(
            pharmacyName = state.value.pharmacyName,
            pharmacyReg = state.value.pharmacyReg
        )
        pharmacyUseCase.invoke(pharmacy).onEach {result->
            when(result){
                is Resource.Loading -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true)}
                is Resource.Error -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true, error = result.message)}
                is Resource.Success -> { _resultStatus.value = _resultStatus.value.copy(isLoading = false, isSuccessful = true)}
            }

        }.launchIn(this)
    }
}