package com.example.pharmacyapp.data.data_source.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import kotlinx.coroutines.flow.Flow

interface PharmacyRemoteDataSource {

    fun addPharmacy(pharmacyModel: PharmacyModel): Flow<Resource<Unit>>
    fun addPharmacyInfo(pharmacyInfoModel: PharmacyInfoModel): Flow<Resource<Unit>>
}