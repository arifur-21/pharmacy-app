package com.example.pharmacyapp.data.data_source.auth_data_source

import com.example.pharmacyapp.domain.models.User
import com.example.pharmacyapp.domain.models.UserResponse
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthDataSourceImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val fireStore: FirebaseFirestore
): AuthDataSource {

    private val userCollection = fireStore.collection("users")
    override suspend fun login(email: String, password: String): UserResponse {

        val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
        val user = result.user ?: throw Exception("user not found")
        return UserResponse(user.uid, user.email)
    }

    override suspend fun signup(email: String, password: String, user: User): UserResponse {
       val result = firebaseAuth.createUserWithEmailAndPassword(email,password).await()
        val userInfo = result.user ?: throw Exception("User not found")

        userCollection.document(userInfo.uid).set(user).await()
        return UserResponse(userInfo.uid, user.email)
    }
}