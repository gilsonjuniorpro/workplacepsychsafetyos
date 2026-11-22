package com.workplacepsychsafetyos.core.pulse.data

import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.core.pulse.domain.CampaignCommandResult
import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmitResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.test.runTest
import org.junit.Test

class CloseCampaignTest {
    @Test
    fun closeCampaign_rejectsLaterSubmit() = runTest {
        val repo = InMemoryPulseRepository()
        assertThat(repo.closeCampaign("campaign-tech-weekly")).isEqualTo(CampaignCommandResult.Success)
        val result = repo.submitPulse(
            PulseSubmissionDraft(
                tenantId = "tenant-tech-scaleup",
                teamId = "team-platform",
                campaignId = "campaign-tech-weekly",
                employeeId = "e1",
                mode = PulseMode.ANONYMOUS,
                scores = PulseTopic.entries.associateWith { LikertScore(3) },
            ),
        )
        assertThat(result).isEqualTo(PulseSubmitResult.CampaignClosed)
    }
}
