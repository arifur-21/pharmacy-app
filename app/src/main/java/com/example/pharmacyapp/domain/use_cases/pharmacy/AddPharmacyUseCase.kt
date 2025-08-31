package com.example.pharmacyapp.domain.use_cases.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.medicien.MedicineModel
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.repository.pharmacy.PharmacyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddPharmacyUseCase @Inject constructor(
    private val pharmacyRepository: PharmacyRepository
) {

    suspend operator fun invoke(pharmacyModel: PharmacyModel): Flow<Resource<Unit>> {
        return pharmacyRepository.addPharmacy(pharmacyModel)

    }

    operator fun invoke( medicine: MedicineModel) =
        pharmacyRepository.addMedicine(medicine)


}