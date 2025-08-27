package com.example.pharmacyapp.data.data_source.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class PharmacyRemoteDataSourceImpl @Inject constructor(
    private val firestore: FirebaseFirestore
): PharmacyRemoteDataSource {
    override fun addPharmacy(pharmacyModel: PharmacyModel): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            firestore.collection("pharmacy")
                .add(pharmacyModel)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }

    override fun addPharmacyInfo(pharmacyInfoModel: PharmacyInfoModel): Flow<Resource<Unit>> = flow {
        try {
            emit(Resource.Loading())

            firestore.collection("pharmacyinfo")
                .add(pharmacyInfoModel)
                .await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }
}