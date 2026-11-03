package com.workplacepsychsafetyos.core.pulse.domain

import kotlinx.coroutines.flow.Flow

/**
 * Pulse campaigns and personal due-state for the offline demo mock.
 */
interface PulseRepository {
    fun observePulseDue(tenantId: String, teamId: String, employeeId: String): Flow<PulseDue?>

    fun observePersonalHistory(
        tenantId: String,
        employeeId: String,
    ): Flow<List<PersonalPulseHistoryItem>>

    suspend fun submitPulse(draft: PulseSubmissionDraft): PulseSubmitResult
}

    suspend fun closeCampaign(campaignId: String): CampaignCommandResult
