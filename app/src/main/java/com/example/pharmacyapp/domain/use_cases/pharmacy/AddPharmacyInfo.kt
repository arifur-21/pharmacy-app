package com.example.pharmacyapp.domain.use_cases.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyInfoModel
import com.example.pharmacyapp.domain.repository.pharmacy.PharmacyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddPharmacyInfoUseCase @Inject constructor(
    private val pharmacyRepository: PharmacyRepository
) {

    suspend operator fun invoke(pharModeInfo: PharmacyInfoModel): Flow<Resource<Unit>> {
        return pharmacyRepository.addPharmacyInfo(pharModeInfo)

    }
}