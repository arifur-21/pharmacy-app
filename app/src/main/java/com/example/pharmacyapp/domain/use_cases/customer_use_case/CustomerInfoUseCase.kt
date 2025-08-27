package com.example.pharmacyapp.domain.use_cases.customer_use_case

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.example.pharmacyapp.domain.repository.customer.CustomerInfoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CustomerInfoUseCase @Inject constructor(
    private val repository: CustomerInfoRepository
) {

   suspend operator fun invoke(customerInfoModel: CustomerInfoModel): Flow<Resource<Unit>>{
        return repository.addCustomer(customerInfoModel)
    }
}