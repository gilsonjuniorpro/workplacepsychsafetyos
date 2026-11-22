package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.retention.data.InMemoryRetentionRepository
import com.workplacepsychsafetyos.core.retention.data.RetentionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RetentionBindingsModule {
    @Binds
    @Singleton
    abstract fun bindRetentionRepository(impl: InMemoryRetentionRepository): RetentionRepository
}
