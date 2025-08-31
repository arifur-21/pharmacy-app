package com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.view_model


import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.example.pharmacyapp.domain.use_cases.customer_use_case.CustomerInfoUseCase
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.event.CustomerInfoEvent
import com.example.pharmacyapp.presentation.screens.customer_screen.customer_info.state.CustomerInfoState
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CustomerInfoViewModel @Inject constructor(
    private val customerInfoUseCase: CustomerInfoUseCase
) : ViewModel() {

    private val _resultStatus = mutableStateOf(ResultStatus())
    var resultStatus: State<ResultStatus> = _resultStatus

    private val _state = mutableStateOf(CustomerInfoState())
    var state: State<CustomerInfoState> = _state

    fun onEvent(event: CustomerInfoEvent){

        when(event){
            is CustomerInfoEvent.NameChange -> _state.value = _state.value.copy(name = event.customerName)
            is CustomerInfoEvent.CountryChange -> _state.value = _state.value.copy(country = event.customerCountry)
            is CustomerInfoEvent.CountryOfResidenceChange -> _state.value = _state.value.copy(countryOfResidence = event.customerCountryOfResidence)
            is CustomerInfoEvent.CityAndResidentialAreaChange -> _state.value = _state.value.copy(cityAndResidentArea = event.customerCityAndResidentialArea)
            CustomerInfoEvent.CustomerInfoBtn -> {
                customerInfo()
            }
        }
    }

    private fun customerInfo() = viewModelScope.launch {
        _resultStatus.value = _resultStatus.value.copy(isLoading = true)

        val customerInfo = CustomerInfoModel(
            name = state.value.name,
            country = state.value.country,
            countryOfResidence = state.value.countryOfResidence,
            cityAndResidentArea = state.value.cityAndResidentArea

        )
        customerInfoUseCase.invoke(customerInfo).onEach {result->
            when(result){
                is Resource.Loading -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true)}
                is Resource.Error -> { _resultStatus.value = _resultStatus.value.copy(isLoading = true, error = result.message)}
                is Resource.Success -> {
                    _resultStatus.value = _resultStatus.value.copy(isLoading = false, isSuccessful = true)

                }
            }

        }.launchIn(this)

    }
}