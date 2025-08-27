package com.example.pharmacyapp.domain.use_cases.auth_use_cae

import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.repository.AuthRepository
import javax.inject.Inject

class SignUpUseCase @Inject constructor(
    private val authRepository: AuthRepository
){

    operator fun invoke(email: String, password: String, user: User) = authRepository.signup(email,password, user)


}