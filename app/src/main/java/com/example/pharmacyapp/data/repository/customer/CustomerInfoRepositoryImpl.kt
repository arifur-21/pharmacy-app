package com.example.pharmacyapp.data.repository.customer

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.data.data_source.customer_data_source.CustomerInfoRemoteDataSource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.example.pharmacyapp.domain.repository.customer.CustomerInfoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CustomerInfoRepositoryImpl @Inject constructor(
    private val remoteDataSource: CustomerInfoRemoteDataSource
) : CustomerInfoRepository {
    override suspend fun addCustomer(customer: CustomerInfoModel): Flow<Resource<Unit>> {
        return remoteDataSource.addCustomer(customer)
    }
}