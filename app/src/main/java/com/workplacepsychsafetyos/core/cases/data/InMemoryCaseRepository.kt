package com.workplacepsychsafetyos.core.cases.data

import com.workplacepsychsafetyos.core.cases.domain.CaseMutationResult
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.cases.domain.CaseType
import com.workplacepsychsafetyos.core.cases.domain.SafetyCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryCaseRepository @Inject constructor() : CaseRepository {
    private val cases = MutableStateFlow(CaseSeeds.cases)

    override fun observeCases(tenantId: String): Flow<List<SafetyCase>> =
        cases.map { all -> all.filter { it.tenantId == tenantId } }

    override fun observeCase(tenantId: String, caseId: String): Flow<SafetyCase?> =
        cases.map { all -> all.firstOrNull { it.tenantId == tenantId && it.id == caseId } }

    override suspend fun createFromSignal(
        tenantId: String,
        teamId: String,
        type: CaseType,
        title: String,
    ): CaseMutationResult {
        val created = SafetyCase(
            id = "case-${cases.value.size + 1}",
            tenantId = tenantId,
            teamId = teamId,
            type = type,
            status = CaseStatus.NEW,
            title = title,
            employeeSafeStatus = "Received by HR",
        )
        cases.value = cases.value + created
        return CaseMutationResult.Success(created)
    }

    override suspend fun transition(
        tenantId: String,
        caseId: String,
        to: CaseStatus,
        reason: String,
    ): CaseMutationResult {
        if (reason.isBlank()) return CaseMutationResult.InvalidTransition
        val current = cases.value.firstOrNull { it.tenantId == tenantId && it.id == caseId }
            ?: return CaseMutationResult.NotFound
        if (!isValidTransition(current.status, to)) return CaseMutationResult.InvalidTransition
        val updated = current.copy(
            status = to,
            employeeSafeStatus = employeeSafeLabel(to),
        )
        cases.value = cases.value.map { if (it.id == caseId) updated else it }
        return CaseMutationResult.Success(updated)
    }

    override suspend fun setLegalHold(
        tenantId: String,
        caseId: String,
        enabled: Boolean,
    ): CaseMutationResult {
        val current = cases.value.firstOrNull { it.tenantId == tenantId && it.id == caseId }
            ?: return CaseMutationResult.NotFound
        val updated = current.copy(legalHold = enabled)
        cases.value = cases.value.map { if (it.id == caseId) updated else it }
        return CaseMutationResult.Success(updated)
    }

    private fun isValidTransition(from: CaseStatus, to: CaseStatus): Boolean = when (from) {
        CaseStatus.NEW -> to in setOf(CaseStatus.IN_PROGRESS, CaseStatus.CLOSED)
        CaseStatus.IN_PROGRESS -> to in setOf(
            CaseStatus.WAITING_ON_MANAGER,
            CaseStatus.WAITING_ON_EMPLOYEE,
            CaseStatus.ESCALATED_LEGAL,
            CaseStatus.CLOSED,
        )
        CaseStatus.WAITING_ON_MANAGER, CaseStatus.WAITING_ON_EMPLOYEE -> to in setOf(
            CaseStatus.IN_PROGRESS,
            CaseStatus.ESCALATED_LEGAL,
            CaseStatus.CLOSED,
        )
        CaseStatus.ESCALATED_LEGAL -> to in setOf(CaseStatus.IN_PROGRESS, CaseStatus.CLOSED)
        CaseStatus.CLOSED -> false
    }

    private fun employeeSafeLabel(status: CaseStatus): String = when (status) {
        CaseStatus.NEW -> "Received by HR"
        CaseStatus.IN_PROGRESS -> "HR is reviewing"
        CaseStatus.WAITING_ON_MANAGER -> "Waiting on manager follow-up"
        CaseStatus.WAITING_ON_EMPLOYEE -> "Waiting on your response"
        CaseStatus.ESCALATED_LEGAL -> "Under additional review"
        CaseStatus.CLOSED -> "Closed"
    }
}

internal object CaseSeeds {
    val cases: List<SafetyCase> = listOf(
        SafetyCase(
            id = "case-northwind-1",
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
            type = CaseType.CLIMATE_INVESTIGATION,
            status = CaseStatus.NEW,
            title = "Platform speak-up risk follow-up",
            employeeSafeStatus = "Received by HR",
        ),
        SafetyCase(
            id = "case-support-1",
            tenantId = "tenant-support-desk",
            teamId = "team-tier1",
            type = CaseType.HARASSMENT_CONCERN,
            status = CaseStatus.IN_PROGRESS,
            title = "Support desk climate concern",
            employeeSafeStatus = "HR is reviewing",
        ),
    )
}
