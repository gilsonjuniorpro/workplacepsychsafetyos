package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.pulse.data.InMemoryPulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PulseBindingsModule {
    @Binds
    @Singleton
    abstract fun bindPulseRepository(
        impl: InMemoryPulseRepository,
    ): PulseRepository
}
