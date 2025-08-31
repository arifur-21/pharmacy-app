package com.example.pharmacyapp.data.data_source.pharmacy

import android.util.Log
import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch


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

    override fun addMedicine( medicine: MedicineModel): Flow<Resource<Unit>> = flow {
        Log.e("tag", "add medicine")
        try {
            emit(Resource.Loading())
            val docRef = firestore.collection("medicines")
                .add(medicine)

            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Error adding medicine"))
        }
    }


    override fun getPharmacies(): Flow<Resource<List<PharmacyModel>>> = flow {
        emit(Resource.Loading())
        try {
            val snapshot = firestore.collection("pharmacy").get().await()
            val pharmacies = snapshot.documents.mapNotNull { doc ->
                doc.toObject(PharmacyModel::class.java)?.copy(id = doc.id)
            }
            emit(Resource.Success(pharmacies))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown Firestore error"))
        }
    }

    override fun getMedicines(): Flow<Resource<List<MedicineModel>>> = flow{
        emit(Resource.Loading())
        try {
            val snapshot = firestore.collection("medicines").get().await()
            val medicine = snapshot.documents.mapNotNull { doc ->
                doc.toObject(MedicineModel::class.java)?.copy(id = doc.id)
            }
            emit(Resource.Success(medicine))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown Firestore error"))
        }
    }


}


