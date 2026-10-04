package com.workplacepsychsafetyos.core.retention.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.cases.data.InMemoryCaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseMutationResult
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.cases.domain.CaseType
import com.workplacepsychsafetyos.core.retention.domain.PurgeResult
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryRetentionRepositoryTest {
    @Test
    fun legalHold_blocksPurge() = runTest {
        val cases = InMemoryCaseRepository()
        val retention = InMemoryRetentionRepository(cases)
        val created = cases.createFromSignal("tenant-tech-scaleup", "team-platform", CaseType.OTHER, "Hold me") as CaseMutationResult.Success
        cases.transition(created.case.tenantId, created.case.id, CaseStatus.IN_PROGRESS, "start")
        cases.transition(created.case.tenantId, created.case.id, CaseStatus.CLOSED, "done")
        cases.setLegalHold(created.case.tenantId, created.case.id, true)
        assertThat(retention.purgeClosedCase(created.case.tenantId, created.case.id)).isEqualTo(PurgeResult.LegalHoldActive)
    }
}
