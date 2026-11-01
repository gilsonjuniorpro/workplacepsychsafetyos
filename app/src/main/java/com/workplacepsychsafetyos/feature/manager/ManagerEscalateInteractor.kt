package com.workplacepsychsafetyos.feature.manager

import com.workplacepsychsafetyos.core.cases.domain.CaseMutationResult
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseType
import com.workplacepsychsafetyos.core.risk.domain.RiskSignal
import com.workplacepsychsafetyos.core.risk.domain.RiskType
import javax.inject.Inject

class ManagerEscalateInteractor @Inject constructor(
    private val caseRepository: CaseRepository,
) {
    suspend fun escalate(signal: RiskSignal, reason: String): CaseMutationResult {
        if (reason.isBlank()) return CaseMutationResult.InvalidTransition
        val type = when (signal.type) {
            RiskType.BURNOUT, RiskType.WORKLOAD_OVERLOAD, RiskType.ATTRITION_RISK -> CaseType.BURNOUT_SUPPORT
            RiskType.HARASSMENT_CLIMATE -> CaseType.HARASSMENT_CONCERN
            RiskType.RETALIATION_FEAR -> CaseType.RETALIATION_REPORT
            RiskType.SPEAK_UP_COLLAPSE -> CaseType.CLIMATE_INVESTIGATION
        }
        return caseRepository.createFromSignal(
            tenantId = signal.tenantId,
            teamId = signal.teamId,
            type = type,
            title = "Escalated: ${signal.summary}",
        )
    }
}
