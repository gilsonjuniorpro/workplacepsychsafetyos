package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.risk.data.InMemoryRiskSignalRepository
import com.workplacepsychsafetyos.core.risk.domain.RiskSignalRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RiskBindingsModule {
    @Binds
    @Singleton
    abstract fun bindRiskSignalRepository(
        impl: InMemoryRiskSignalRepository,
    ): RiskSignalRepository
}
