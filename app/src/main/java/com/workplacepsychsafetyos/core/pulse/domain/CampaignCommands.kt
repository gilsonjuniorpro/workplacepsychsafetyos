package com.workplacepsychsafetyos.core.pulse.domain

sealed class CampaignCommandResult {
    data object Success : CampaignCommandResult()
    data object NotFound : CampaignCommandResult()
    data object AlreadyClosed : CampaignCommandResult()
}
