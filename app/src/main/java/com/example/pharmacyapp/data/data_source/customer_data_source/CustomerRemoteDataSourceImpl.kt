package com.example.pharmacyapp.data.data_source.customer_data_source

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.customer.CustomerInfoModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class CustomerRemoteDataSourceImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : CustomerInfoRemoteDataSource {

    override fun addCustomer(customer: CustomerInfoModel): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            firestore.collection("customers")
                .add(customer)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }
}
