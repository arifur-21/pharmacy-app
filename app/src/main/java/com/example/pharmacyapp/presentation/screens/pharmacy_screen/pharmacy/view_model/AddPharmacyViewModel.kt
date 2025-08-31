package com.example.pharmacyapp.presentation.screens.pharmacy_screen.pharmacy.view_model

import android.util.Log
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.use_cases.pharmacy.AddPharmacyUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.GetPharmacyListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

import javax.inject.Inject

@HiltViewModel
class AddPharmacyViewModel @Inject constructor(
    private val getPharmaciesUseCase: GetPharmacyListUseCase,
    private val addMedicineUseCase: AddPharmacyUseCase
) : ViewModel() {

    private val _pharmacyState = MutableStateFlow<Resource<List<PharmacyModel>>>(Resource.Loading())
    val pharmacyState: StateFlow<Resource<List<PharmacyModel>>> = _pharmacyState
    private val _toastMessage = MutableSharedFlow<String>()   // Event
    val toastMessage = _toastMessage.asSharedFlow()

    init {
        fetchPharmacies()
    }

    private fun fetchPharmacies() {
        viewModelScope.launch {
            getPharmaciesUseCase().collect {
                _pharmacyState.value = it
            }
        }
    }

    fun addMedicine(medicine: MedicineModel) {
        viewModelScope.launch {
            addMedicineUseCase(medicine).collect {
                _toastMessage.emit("Medicine Add Successful")
            }
        }
    }
}
