package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.anonymity.data.InMemoryAggregationRepository
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AggregationBindingsModule {
    @Binds
    @Singleton
    abstract fun bindAggregationRepository(
        impl: InMemoryAggregationRepository,
    ): AggregationRepository
}
