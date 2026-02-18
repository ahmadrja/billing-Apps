package com.premiumbilling.core.di

import com.premiumbilling.data.repository.OfflineFirstBillingRepository
import com.premiumbilling.domain.repository.BillingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindBillingRepository(impl: OfflineFirstBillingRepository): BillingRepository
}
