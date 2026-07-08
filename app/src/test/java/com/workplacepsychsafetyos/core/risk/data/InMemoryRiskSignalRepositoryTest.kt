package com.workplacepsychsafetyos.core.risk.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.pulse.data.InMemoryPulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import com.workplacepsychsafetyos.core.risk.domain.RiskType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class InMemoryRiskSignalRepositoryTest {
    @Test
    fun highBurnoutAndRetaliation_createSignals() = runTest {
        val pulse = InMemoryPulseRepository()
        val risk = InMemoryRiskSignalRepository(pulse)
        pulse.submitPulse(
            PulseSubmissionDraft(
                tenantId = "tenant-tech-scaleup",
                teamId = "team-platform",
                campaignId = "campaign-tech-weekly",
                employeeId = "e1",
                mode = PulseMode.ANONYMOUS,
                scores = PulseTopic.entries.associateWith { topic ->
                    LikertScore(
                        when (topic) {
                            PulseTopic.WORKLOAD_BURNOUT, PulseTopic.RETALIATION_FEAR -> 5
                            else -> 2
                        },
                    )
                },
            ),
        )
        val signals = risk.observeTeamSignals("tenant-tech-scaleup", "team-platform").first()
        assertThat(signals.map { it.type }).containsAtLeast(
            RiskType.BURNOUT,
            RiskType.RETALIATION_FEAR,
        )
    }
}
