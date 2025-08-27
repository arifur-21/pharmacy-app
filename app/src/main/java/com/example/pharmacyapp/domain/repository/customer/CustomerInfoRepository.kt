package com.example.pharmacyapp.domain.repository.customer

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import kotlinx.coroutines.flow.Flow

interface CustomerInfoRepository {
    suspend fun addCustomer(customer: CustomerInfoModel): Flow<Resource<Unit>>
}