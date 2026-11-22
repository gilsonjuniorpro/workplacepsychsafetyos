package com.workplacepsychsafetyos.core.cases.domain

enum class CaseType {
    BURNOUT_SUPPORT,
    HARASSMENT_CONCERN,
    RETALIATION_REPORT,
    CLIMATE_INVESTIGATION,
    OTHER,
}

enum class CaseStatus {
    NEW,
    IN_PROGRESS,
    WAITING_ON_MANAGER,
    WAITING_ON_EMPLOYEE,
    ESCALATED_LEGAL,
    CLOSED,
}

data class SafetyCase(
    val id: String,
    val tenantId: String,
    val teamId: String,
    val type: CaseType,
    val status: CaseStatus,
    val title: String,
    val employeeSafeStatus: String,
    val legalHold: Boolean = false,
)
