package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.playbook.data.InMemoryPlaybookRepository
import com.workplacepsychsafetyos.core.playbook.data.PlaybookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PlaybookBindingsModule {
    @Binds
    @Singleton
    abstract fun bindPlaybookRepository(impl: InMemoryPlaybookRepository): PlaybookRepository
}
