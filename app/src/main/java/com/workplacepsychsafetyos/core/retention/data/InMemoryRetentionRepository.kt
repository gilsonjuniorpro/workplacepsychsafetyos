package com.workplacepsychsafetyos.core.retention.data

import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.retention.domain.PurgeResult
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

interface RetentionRepository {
    suspend fun purgeClosedCase(tenantId: String, caseId: String): PurgeResult
}

@Singleton
class InMemoryRetentionRepository @Inject constructor(
    private val caseRepository: CaseRepository,
) : RetentionRepository {
    override suspend fun purgeClosedCase(tenantId: String, caseId: String): PurgeResult {
        val safetyCase = caseRepository.observeCase(tenantId, caseId).first() ?: return PurgeResult.NotEligible
        if (safetyCase.legalHold) return PurgeResult.LegalHoldActive
        if (safetyCase.status != CaseStatus.CLOSED) return PurgeResult.NotEligible
        return PurgeResult.Purged
    }
}
