package com.workplacepsychsafetyos.core.anonymity.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationResult
import com.workplacepsychsafetyos.core.pulse.data.InMemoryPulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryAggregationRepositoryTest {
    @Test
    fun belowK_returnsBelowThreshold() = runTest {
        val pulse = InMemoryPulseRepository()
        val aggregation = InMemoryAggregationRepository(pulse)
        pulse.submitPulse(draft("e1"))
        val result = aggregation.observeTeamAggregation(
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
            thresholdK = 5,
        ).first()
        assertThat(result).isInstanceOf(AggregationResult.BelowThreshold::class.java)
    }

    @Test
    fun atK_returnsReadyAverages() = runTest {
        val pulse = InMemoryPulseRepository()
        val aggregation = InMemoryAggregationRepository(pulse)
        repeat(3) { idx -> pulse.submitPulse(draft("e$idx")) }
        val result = aggregation.observeTeamAggregation(
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
            thresholdK = 3,
        ).first()
        assertThat(result).isInstanceOf(AggregationResult.Ready::class.java)
    }

    private fun draft(employeeId: String) = PulseSubmissionDraft(
        tenantId = "tenant-tech-scaleup",
        teamId = "team-platform",
        campaignId = "campaign-tech-weekly",
        employeeId = employeeId,
        mode = PulseMode.ANONYMOUS,
        scores = PulseTopic.entries.associateWith { LikertScore(4) },
    )
}
