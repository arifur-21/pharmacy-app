package com.example.pharmacyapp.domain.repository

import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.models.UserResponse
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
       fun login(email: String, password: String): Flow<Result<UserResponse>>
        fun signup(email: String, password: String,user: User): Flow<Result<UserResponse>>

}