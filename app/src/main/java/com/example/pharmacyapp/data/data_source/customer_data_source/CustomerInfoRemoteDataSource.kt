package com.example.pharmacyapp.data.data_source.customer_data_source

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import kotlinx.coroutines.flow.Flow

interface CustomerInfoRemoteDataSource {
    fun addCustomer(customer: CustomerInfoModel): Flow<Resource<Unit>>
}