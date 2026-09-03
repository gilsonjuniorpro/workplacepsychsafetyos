package com.workplacepsychsafetyos.core.di

import com.workplacepsychsafetyos.core.cases.data.InMemoryCaseRepository
import com.workplacepsychsafetyos.core.cases.data.JsonAuditPackExporter
import com.workplacepsychsafetyos.core.cases.domain.AuditPackExporter
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CaseBindingsModule {
    @Binds
    @Singleton
    abstract fun bindCaseRepository(impl: InMemoryCaseRepository): CaseRepository

    @Binds
    @Singleton
    abstract fun bindAuditPackExporter(impl: JsonAuditPackExporter): AuditPackExporter
}
