package com.example.pharmacyapp.data.repository.auth

import com.example.pharmacyapp.data.data_source.auth_data_source.AuthDataSource
import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.models.UserResponse
import com.example.pharmacyapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authDataSource : AuthDataSource
): AuthRepository{
    override fun login(email: String, password: String): Flow<Result<UserResponse>> = flow {
        try {
            val user = authDataSource.login(email, password)
            emit(Result.success(user))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    override fun signup(email: String, password: String,user: User): Flow<Result<UserResponse>> = flow {
        try {
            val userInfo = authDataSource.signup(email, password, user)
            emit(Result.success(userInfo))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }


}