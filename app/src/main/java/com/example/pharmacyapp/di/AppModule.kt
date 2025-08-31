package com.example.pharmacyapp.di

import com.example.pharmacyapp.data.data_source.auth_data_source.AuthDataSource
import com.example.pharmacyapp.data.data_source.auth_data_source.AuthDataSourceImpl
import com.example.pharmacyapp.data.data_source.customer_data_source.CustomerInfoRemoteDataSource
import com.example.pharmacyapp.data.data_source.customer_data_source.CustomerRemoteDataSourceImpl
import com.example.pharmacyapp.data.data_source.pharmacy.PharmacyRemoteDataSource
import com.example.pharmacyapp.data.data_source.pharmacy.PharmacyRemoteDataSourceImpl
import com.example.pharmacyapp.data.repository.auth.AuthRepositoryImpl
import com.example.pharmacyapp.data.repository.customer.CustomerInfoRepositoryImpl
import com.example.pharmacyapp.data.repository.pharmacy.PharmacyRepositoryImpl
import com.example.pharmacyapp.domain.repository.AuthRepository
import com.example.pharmacyapp.domain.repository.customer.CustomerInfoRepository
import com.example.pharmacyapp.domain.repository.pharmacy.PharmacyRepository
import com.example.pharmacyapp.domain.use_cases.auth_use_cae.LoginUseCase
import com.example.pharmacyapp.domain.use_cases.auth_use_cae.SignUpUseCase
import com.example.pharmacyapp.domain.use_cases.customer_use_case.CustomerInfoUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.AddPharmacyInfoUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.AddPharmacyUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.GetMedicineListUseCase
import com.example.pharmacyapp.domain.use_cases.pharmacy.GetPharmacyListUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun providerFirebaseFireStore(): FirebaseFirestore = FirebaseFirestore.getInstance()


    @Provides
    @Singleton
    fun provideAuthRemoteDataSource(auth: FirebaseAuth, firestore: FirebaseFirestore): AuthDataSource =
        AuthDataSourceImpl(auth, firestore)

    @Provides
    @Singleton
    fun provideCustomerDataSourceImpl( firestore: FirebaseFirestore): CustomerInfoRemoteDataSource =
        CustomerRemoteDataSourceImpl( firestore)

    @Provides
    @Singleton
    fun provideRemotePharmacyDataSource( firestore: FirebaseFirestore): PharmacyRemoteDataSource =
        PharmacyRemoteDataSourceImpl( firestore)

    @Provides
    @Singleton
    fun provideAuthRepository(remoteDataSource: AuthDataSource): AuthRepository =
        AuthRepositoryImpl(remoteDataSource)


    @Provides
    @Singleton
    fun provideCustomerInfoRepository(remoteDataSource: CustomerInfoRemoteDataSource): CustomerInfoRepository =
        CustomerInfoRepositoryImpl(remoteDataSource)

    @Provides
    @Singleton
    fun providePharmacyRepository(remoteDataSource: PharmacyRemoteDataSource): PharmacyRepository =
        PharmacyRepositoryImpl(remoteDataSource)

    @Provides
    @Singleton
    fun provideLoginUseCase(repository: AuthRepository) = LoginUseCase(repository)

    @Provides @Singleton
    fun provideSignupUseCase(repository: AuthRepository) = SignUpUseCase(repository)

    @Provides
    @Singleton
    fun provideCustomerInfoUseCase(repository: CustomerInfoRepository) = CustomerInfoUseCase(repository)

    @Provides @Singleton
    fun provideAddPharmacyUseCase(repository: PharmacyRepository) = AddPharmacyUseCase(repository)

    @Provides @Singleton
    fun provideAddPharmacyInfoUseCase(repository: PharmacyRepository) = AddPharmacyInfoUseCase(repository)

    @Provides
    @Singleton
    fun provideGetPharmacyUseCase(repository: PharmacyRepository) = GetPharmacyListUseCase(repository)
    fun provideGetMedicineUseCase(repository: PharmacyRepository) = GetMedicineListUseCase(repository)
}