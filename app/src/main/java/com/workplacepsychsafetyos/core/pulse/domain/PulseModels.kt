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

/**
 * Personal due-pulse projection for the employee home card.
 */
data class PulseDue(
    val campaign: PulseCampaign,
    val alreadySubmitted: Boolean,
)
