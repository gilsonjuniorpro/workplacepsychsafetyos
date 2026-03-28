package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.tenant.data.InMemoryTenantRepository
import com.workplacepsychsafetyos.core.tenant.domain.TenantRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TenantBindingsModule {
    @Binds
    @Singleton
    abstract fun bindTenantRepository(
        impl: InMemoryTenantRepository,
    ): TenantRepository
}
