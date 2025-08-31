package com.example.pharmacyapp.domain.models.pharmacy

import com.example.pharmacyapp.domain.models.medicien.MedicineModel

data class PharmacyModel(
    val id: String = "",
    val pharmacyName: String = "",
    val pharmacyReg: String = "",
    val location: String = "",
   // val medicines: List<MedicineModel> = emptyList()
)
