package com.workplacepsychsafetyos.core.pulse.domain

/**
 * Org/team pulse campaign that employees can submit into during an open window.
 */
data class PulseCampaign(
    val id: String,
    val tenantId: String,
    val teamId: String,
    val title: String,
    val status: PulseCampaignStatus,
    val dueLabel: String,
)

enum class PulseCampaignStatus {
    OPEN,
    CLOSED,
}

enum class PulseMode {
    ANONYMOUS,
    CONFIDENTIAL,
    IDENTIFIED,
}

enum class PulseTopic {
    INCLUSION,
    SPEAK_UP_SAFETY,
    WORKLOAD_BURNOUT,
    MANAGER_SUPPORT,
    HARASSMENT_CLIMATE,
    RETALIATION_FEAR,
}

/**
 * Likert score constrained to 1–5 for pulse topics.
 */
@JvmInline
value class LikertScore(val value: Int) {
    init {
        require(value in 1..5) { "Likert score must be between 1 and 5" }
    }
}

data class PulseSubmissionDraft(
    val tenantId: String,
    val teamId: String,
    val campaignId: String,
    val employeeId: String,
    val mode: PulseMode,
    val scores: Map<PulseTopic, LikertScore>,
    val freeText: String? = null,
)

sealed class PulseSubmitResult {
    data class Success(val submissionId: String) : PulseSubmitResult()
    data class AlreadySubmitted(val submissionId: String) : PulseSubmitResult()
    data object CampaignClosed : PulseSubmitResult()
    data object CampaignNotFound : PulseSubmitResult()
}

/**
 * Personal due-pulse projection for the employee home card.
 */
data class PulseDue(
    val campaign: PulseCampaign,
    val alreadySubmitted: Boolean,
)

/**
 * Employee-only history row. Never includes peer identities.
 */
data class PersonalPulseHistoryItem(
    val submissionId: String,
    val campaignId: String,
    val campaignTitle: String,
    val mode: PulseMode,
    val averageScore: Double,
)
