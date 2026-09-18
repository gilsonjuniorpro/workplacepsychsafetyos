package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.directory.data.DirectorySyncRepository
import com.workplacepsychsafetyos.core.directory.data.InMemoryDirectorySyncRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DirectoryBindingsModule {
    @Binds
    @Singleton
    abstract fun bindDirectorySyncRepository(impl: InMemoryDirectorySyncRepository): DirectorySyncRepository
}
