package com.workplacepsychsafetyos.core.risk.domain

enum class RiskType {
    BURNOUT,
    HARASSMENT_CLIMATE,
    RETALIATION_FEAR,
    SPEAK_UP_COLLAPSE,
    WORKLOAD_OVERLOAD,
    ATTRITION_RISK,
}

enum class RiskSeverity {
    INFO,
    WATCH,
    ELEVATED,
    CRITICAL,
}

data class RiskSignal(
    val id: String,
    val tenantId: String,
    val teamId: String,
    val type: RiskType,
    val severity: RiskSeverity,
    val summary: String,
)
