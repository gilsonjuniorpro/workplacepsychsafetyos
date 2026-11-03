package com.workplacepsychsafetyos.core.pulse.data

import com.workplacepsychsafetyos.core.pulse.domain.LikertScore
import com.workplacepsychsafetyos.core.pulse.domain.PersonalPulseHistoryItem
import com.workplacepsychsafetyos.core.pulse.domain.CampaignCommandResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaign
import com.workplacepsychsafetyos.core.pulse.domain.CampaignCommandResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaignStatus
import com.workplacepsychsafetyos.core.pulse.domain.PulseDue
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmissionDraft
import com.workplacepsychsafetyos.core.pulse.domain.PulseSubmitResult
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryPulseRepository @Inject constructor() : PulseRepository {

    private val campaigns = MutableStateFlow(PulseSeeds.campaigns)
    private val submissionKeys = MutableStateFlow(emptySet<String>())
    private val storedSubmissions = MutableStateFlow<List<StoredPulseSubmission>>(emptyList())

    fun observeStoredSubmissions(): Flow<List<StoredPulseSubmission>> = storedSubmissions

    override fun observePulseDue(
        tenantId: String,
        teamId: String,
        employeeId: String,
    ): Flow<PulseDue?> =
        combine(campaigns, submissionKeys) { all, submitted ->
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

    override fun observePersonalHistory(
        tenantId: String,
        employeeId: String,
    ): Flow<List<PersonalPulseHistoryItem>> =
        combine(campaigns, storedSubmissions) { allCampaigns, submissions ->
            val titles = allCampaigns.associate { it.id to it.title }
            submissions
                .filter {
                    it.tenantId == tenantId && it.submitterEmployeeId == employeeId
                }
                .map { stored ->
                    val avg = stored.scores.values.map { it.value }.average()
                    PersonalPulseHistoryItem(
                        submissionId = stored.id,
                        campaignId = stored.campaignId,
                        campaignTitle = titles[stored.campaignId] ?: stored.campaignId,
                        mode = stored.mode,
                        averageScore = avg,
                    )
                }
                .reversed()
        }

    override suspend fun submitPulse(draft: PulseSubmissionDraft): PulseSubmitResult {
        val campaign = campaigns.value.firstOrNull { it.id == draft.campaignId }
            ?: return PulseSubmitResult.CampaignNotFound
        if (campaign.status != PulseCampaignStatus.OPEN) {
            return PulseSubmitResult.CampaignClosed
        }

        val key = submissionKey(draft.employeeId, draft.campaignId)
        val existing = storedSubmissions.value.firstOrNull {
            it.idempotencyKey == key
        }
        if (existing != null) {
            return PulseSubmitResult.AlreadySubmitted(existing.id)
        }

        val suppressedFreeText =
            if (draft.mode == PulseMode.ANONYMOUS) null else draft.freeText?.takeIf { it.isNotBlank() }
        val submission = StoredPulseSubmission(
            id = "pulse-${storedSubmissions.value.size + 1}",
            idempotencyKey = key,
            tenantId = draft.tenantId,
            teamId = draft.teamId,
            campaignId = draft.campaignId,
            mode = draft.mode,
            // Anonymous submissions omit employee identity from manager projections.
            employeeId = if (draft.mode == PulseMode.ANONYMOUS) null else draft.employeeId,
            // Private submitter key powers personal history only.
            submitterEmployeeId = draft.employeeId,
            scores = draft.scores,
            freeText = suppressedFreeText,
        )
        storedSubmissions.value = storedSubmissions.value + submission
        submissionKeys.value = submissionKeys.value + key
        return PulseSubmitResult.Success(submission.id)
    }

    private fun submissionKey(employeeId: String, campaignId: String): String =
        "$employeeId::$campaignId"

    override suspend fun closeCampaign(campaignId: String): CampaignCommandResult {
        val current = campaigns.value.firstOrNull { it.id == campaignId } ?: return CampaignCommandResult.NotFound
        if (current.status == PulseCampaignStatus.CLOSED) return CampaignCommandResult.AlreadyClosed
        campaigns.value = campaigns.value.map {
            if (it.id == campaignId) it.copy(status = PulseCampaignStatus.CLOSED) else it
        }
        return CampaignCommandResult.Success
    }
}


data class StoredPulseSubmission(
    val id: String,
    val idempotencyKey: String,
    val tenantId: String,
    val teamId: String,
    val campaignId: String,
    val mode: PulseMode,
    val employeeId: String?,
    val submitterEmployeeId: String,
    val scores: Map<PulseTopic, LikertScore>,
    val freeText: String?,
)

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
