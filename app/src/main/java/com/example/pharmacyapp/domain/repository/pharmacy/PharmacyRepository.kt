package com.example.pharmacyapp.domain.repository.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import kotlinx.coroutines.flow.Flow

interface PharmacyRepository {

    suspend fun addPharmacy(pharmacy: PharmacyModel): Flow<Resource<Unit>>
    suspend fun addPharmacyInfo(pharmacyInfo: PharmacyInfoModel): Flow<Resource<Unit>>

    fun addMedicine( medicine: MedicineModel): Flow<Resource<Unit>>
    fun getPharmacyList(): Flow<Resource<List<PharmacyModel>>>
    fun getMedicineList(): Flow<Resource<List<MedicineModel>>>
}

