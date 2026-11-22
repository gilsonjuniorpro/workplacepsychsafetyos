package com.workplacepsychsafetyos.core.pulse.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmitResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryPulseRepositoryTest {

    private val repository = InMemoryPulseRepository()

    @Test
    fun submitPulse_anonymous_succeedsAndIsIdempotent() = runTest {
        val draft = sampleDraft()

        val first = repository.submitPulse(draft)
        val second = repository.submitPulse(draft)

        assertThat(first).isInstanceOf(PulseSubmitResult.Success::class.java)
        assertThat(second).isInstanceOf(PulseSubmitResult.AlreadySubmitted::class.java)
    }

    @Test
    fun submitPulse_marksPulseDueAsSubmitted() = runTest {
        val draft = sampleDraft()

        repository.submitPulse(draft)

        val due = repository.observePulseDue(
            tenantId = draft.tenantId,
            teamId = draft.teamId,
            employeeId = draft.employeeId,
        ).first()

        assertThat(due).isNotNull()
        assertThat(due!!.alreadySubmitted).isTrue()
    }

    @Test
    fun submitPulse_unknownCampaign_returnsNotFound() = runTest {
        val result = repository.submitPulse(sampleDraft().copy(campaignId = "missing"))

        assertThat(result).isEqualTo(PulseSubmitResult.CampaignNotFound)
    }

    private fun sampleDraft() = PulseSubmissionDraft(
        tenantId = "tenant-tech-scaleup",
        teamId = "team-platform",
        campaignId = "campaign-tech-weekly",
        employeeId = "employee-demo-1",
        mode = PulseMode.ANONYMOUS,
        scores = PulseTopic.entries.associateWith { LikertScore(4) },
        freeText = "secret note",
    )
}
