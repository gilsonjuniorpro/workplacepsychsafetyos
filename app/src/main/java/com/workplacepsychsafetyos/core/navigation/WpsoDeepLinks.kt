package com.workplacepsychsafetyos.core.navigation

object WpsoDeepLinks {
    const val SCHEME = "wpso"

    fun case(caseId: String): String = "$SCHEME://case/$caseId"
    fun campaign(campaignId: String): String = "$SCHEME://campaign/$campaignId"
    fun signal(signalId: String): String = "$SCHEME://signal/$signalId"
}
