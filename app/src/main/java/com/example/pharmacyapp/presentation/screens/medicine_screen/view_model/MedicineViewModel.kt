package com.example.pharmacyapp.presentation.screens.medicine_screen.view_model

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.use_cases.pharmacy.GetMedicineListUseCase
import com.example.pharmacyapp.presentation.screens.medicine_screen.MedicineStatus
import com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.state.PharmacyState
import com.example.pharmacyapp.presentation.screens.state.ResultStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MedicineViewModel @Inject constructor(
    private val getMedicineListUseCase: GetMedicineListUseCase
): ViewModel(){
    private val _status = mutableStateOf(MedicineStatus())
    var status: State<MedicineStatus> = _status


    init {
        getMedicine()
    }

    private fun getMedicine() {
        viewModelScope.launch {
            getMedicineListUseCase().collect { result ->
                when(result) {
                    is Resource.Loading -> {
                        _status.value = MedicineStatus(isLoading = true)
                    }
                    is Resource.Success -> {
                        _status.value = MedicineStatus(data = result.data)
                    }
                    is Resource.Error -> {
                        _status.value = MedicineStatus(error = result.message)
                    }
                }
            }
        }
    }

}