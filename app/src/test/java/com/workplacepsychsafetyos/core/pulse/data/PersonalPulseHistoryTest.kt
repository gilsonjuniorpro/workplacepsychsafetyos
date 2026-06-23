package com.workplacepsychsafetyos.core.pulse.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class PersonalPulseHistoryTest {
    private val repository = InMemoryPulseRepository()

    @Test
    fun history_includesOnlySubmitterRows() = runTest {
        repository.submitPulse(draft("employee-demo-1"))
        repository.submitPulse(draft("employee-demo-2").copy(campaignId = "campaign-tech-weekly"))

        // second employee same campaign should be AlreadySubmitted for same campaign only if same id;
        // use different employee for peer isolation
        val history = repository.observePersonalHistory(
            tenantId = "tenant-tech-scaleup",
            employeeId = "employee-demo-1",
        ).first()

        assertThat(history).hasSize(1)
        assertThat(history[0].campaignId).isEqualTo("campaign-tech-weekly")
    }

    private fun draft(employeeId: String) = PulseSubmissionDraft(
        tenantId = "tenant-tech-scaleup",
        teamId = "team-platform",
        campaignId = "campaign-tech-weekly",
        employeeId = employeeId,
        mode = PulseMode.ANONYMOUS,
        scores = PulseTopic.entries.associateWith { LikertScore(3) },
    )
}
