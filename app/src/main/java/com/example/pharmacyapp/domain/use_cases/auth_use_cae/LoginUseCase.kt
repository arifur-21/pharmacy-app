package com.example.pharmacyapp.domain.use_cases.auth_use_cae

import com.example.pharmacyapp.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
){
    operator fun invoke(email: String, password: String) = authRepository.login(email,password)

}