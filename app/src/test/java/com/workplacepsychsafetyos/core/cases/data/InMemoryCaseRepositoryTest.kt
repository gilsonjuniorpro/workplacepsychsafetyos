package com.workplacepsychsafetyos.core.cases.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.cases.domain.CaseMutationResult
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.cases.domain.CaseType
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryCaseRepositoryTest {
    @Test
    fun transition_rejectsBlankReasonAndInvalidPath() = runTest {
        val repo = InMemoryCaseRepository()
        val created = repo.createFromSignal(
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
            type = CaseType.BURNOUT_SUPPORT,
            title = "Burnout support",
        ) as CaseMutationResult.Success

        val blank = repo.transition(created.case.tenantId, created.case.id, CaseStatus.IN_PROGRESS, "")
        assertThat(blank).isEqualTo(CaseMutationResult.InvalidTransition)

        val ok = repo.transition(created.case.tenantId, created.case.id, CaseStatus.IN_PROGRESS, "triage")
        assertThat(ok).isInstanceOf(CaseMutationResult.Success::class.java)

        val invalid = repo.transition(created.case.tenantId, created.case.id, CaseStatus.NEW, "back")
        assertThat(invalid).isEqualTo(CaseMutationResult.InvalidTransition)
    }
}
