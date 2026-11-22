package com.workplacepsychsafetyos.core.cases.domain

import kotlinx.coroutines.flow.Flow

sealed class CaseMutationResult {
    data class Success(val case: SafetyCase) : CaseMutationResult()
    data object InvalidTransition : CaseMutationResult()
    data object NotFound : CaseMutationResult()
    data object LegalHoldActive : CaseMutationResult()
}

interface CaseRepository {
    fun observeCases(tenantId: String): Flow<List<SafetyCase>>
    fun observeCase(tenantId: String, caseId: String): Flow<SafetyCase?>
    suspend fun createFromSignal(
        tenantId: String,
        teamId: String,
        type: CaseType,
        title: String,
    ): CaseMutationResult
    suspend fun transition(tenantId: String, caseId: String, to: CaseStatus, reason: String): CaseMutationResult
    suspend fun setLegalHold(tenantId: String, caseId: String, enabled: Boolean): CaseMutationResult
}
