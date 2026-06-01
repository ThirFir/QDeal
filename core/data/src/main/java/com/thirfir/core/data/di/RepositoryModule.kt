package com.thirfir.core.data.di

import com.thirfir.core.data.repository.DealRepository
import com.thirfir.core.data.repository.DealRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindsDealRepository(
        dealRepositoryImpl: DealRepositoryImpl
    ): DealRepository
}