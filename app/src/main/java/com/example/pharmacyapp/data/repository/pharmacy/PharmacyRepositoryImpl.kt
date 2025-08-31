package com.example.pharmacyapp.data.repository.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.data.data_source.pharmacy.PharmacyRemoteDataSource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.repository.pharmacy.PharmacyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PharmacyRepositoryImpl @Inject constructor(
    private val pharmacyRemoteDataSource: PharmacyRemoteDataSource
) : PharmacyRepository{
    override suspend fun addPharmacy(pharmacy: PharmacyModel): Flow<Resource<Unit>> {
        return pharmacyRemoteDataSource.addPharmacy(pharmacy)
    }

    override suspend fun addPharmacyInfo(pharmacyInfo: PharmacyInfoModel): Flow<Resource<Unit>> {
       return pharmacyRemoteDataSource.addPharmacyInfo(pharmacyInfo)
    }

    override fun addMedicine(medicine: MedicineModel): Flow<Resource<Unit>> {
        return pharmacyRemoteDataSource.addMedicine(medicine)
    }

    override fun getPharmacyList(): Flow<Resource<List<PharmacyModel>>> {
        return pharmacyRemoteDataSource.getPharmacies()
    }

    override fun getMedicineList(): Flow<Resource<List<MedicineModel>>> {
        return pharmacyRemoteDataSource.getMedicines()
    }
}