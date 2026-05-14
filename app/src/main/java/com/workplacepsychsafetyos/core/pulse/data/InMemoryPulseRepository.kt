package com.workplacepsychsafetyos.core.pulse.data

import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaign
import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaignStatus
import com.workplacepsychsafetyos.core.pulse.domain.PulseDue
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryPulseRepository @Inject constructor() : PulseRepository {

    private val campaigns = MutableStateFlow(PulseSeeds.campaigns)
    private val submissions = MutableStateFlow(emptySet<String>())

    override fun observePulseDue(
        tenantId: String,
        teamId: String,
        employeeId: String,
    ): Flow<PulseDue?> =
        combine(campaigns, submissions) { all, submitted ->
            val open = all.firstOrNull {
                it.tenantId == tenantId &&
                    it.teamId == teamId &&
                    it.status == PulseCampaignStatus.OPEN
            } ?: return@combine null
            val key = submissionKey(employeeId, open.id)
            PulseDue(
                campaign = open,
                alreadySubmitted = key in submitted,
            )
        }

    internal fun markSubmitted(employeeId: String, campaignId: String) {
        submissions.value = submissions.value + submissionKey(employeeId, campaignId)
    }

    private fun submissionKey(employeeId: String, campaignId: String): String =
        "$employeeId::$campaignId"
}

internal object PulseSeeds {
    val campaigns: List<PulseCampaign> = listOf(
        PulseCampaign(
            id = "campaign-tech-weekly",
            tenantId = "tenant-tech-scaleup",
            teamId = "team-platform",
            title = "Weekly psychological safety pulse",
            status = PulseCampaignStatus.OPEN,
            dueLabel = "Due this Friday",
        ),
        PulseCampaign(
            id = "campaign-warehouse-shift",
            tenantId = "tenant-warehouse-ops",
            teamId = "team-night-shift",
            title = "Shift climate check-in",
            status = PulseCampaignStatus.OPEN,
            dueLabel = "Due end of shift",
        ),
        PulseCampaign(
            id = "campaign-support-weekly",
            tenantId = "tenant-support-desk",
            teamId = "team-tier1",
            title = "Support desk speak-up pulse",
            status = PulseCampaignStatus.OPEN,
            dueLabel = "Due Wednesday",
        ),
    )
}
