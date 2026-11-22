package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.concern.data.InMemoryConcernRepository
import com.workplacepsychsafetyos.core.concern.domain.ConcernRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ConcernBindingsModule {
    @Binds
    @Singleton
    abstract fun bindConcernRepository(impl: InMemoryConcernRepository): ConcernRepository
}
