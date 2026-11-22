package com.workplacepsychsafetyos.feature.manager

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.cases.data.InMemoryCaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseMutationResult
import com.workplacepsychsafetyos.core.risk.domain.RiskSeverity
import com.workplacepsychsafetyos.core.risk.domain.RiskSignal
import com.workplacepsychsafetyos.core.risk.domain.RiskType
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ManagerEscalateInteractorTest {
    @Test
    fun escalate_createsCaseFromBurnoutSignal() = runTest {
        val interactor = ManagerEscalateInteractor(InMemoryCaseRepository())
        val result = interactor.escalate(
            RiskSignal("r1", "tenant-tech-scaleup", "team-platform", RiskType.BURNOUT, RiskSeverity.ELEVATED, "burnout"),
            reason = "needs HR",
        )
        assertThat(result).isInstanceOf(CaseMutationResult.Success::class.java)
    }
}
