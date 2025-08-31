package com.example.pharmacyapp.domain.use_cases.pharmacy

import com.example.pharmacyapp.core.Resource
import com.example.pharmacyapp.domain.models.pharmacy.PharmacyModel
import com.example.pharmacyapp.domain.repository.pharmacy.PharmacyRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPharmacyListUseCase @Inject constructor(
    private val repository: PharmacyRepository
) {
    operator fun invoke(): Flow<Resource<List<PharmacyModel>>> = repository.getPharmacyList()
}