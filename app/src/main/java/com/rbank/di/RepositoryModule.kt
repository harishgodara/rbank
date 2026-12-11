package com.rbank.di

import com.rbank.feature.home.data.HomeRepository
import com.rbank.feature.home.data.HomeRepositoryImpl
import com.rbank.feature.login.data.AuthRepository
import com.rbank.feature.login.data.AuthRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindHomeRepository(impl: HomeRepositoryImpl): HomeRepository

    @Binds
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}
