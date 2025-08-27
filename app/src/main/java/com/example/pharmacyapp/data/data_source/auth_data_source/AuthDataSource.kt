package com.example.pharmacyapp.data.data_source.auth_data_source

import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.models.UserResponse

interface AuthDataSource {
    suspend fun login(email: String, password: String): UserResponse
    suspend fun signup(email: String, password: String, user: User): UserResponse
}