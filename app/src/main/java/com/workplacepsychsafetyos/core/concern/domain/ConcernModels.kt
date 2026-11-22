package com.workplacepsychsafetyos.core.concern.domain

import com.workplacepsychsafetyos.core.pulse.domain.PulseMode

enum class ConcernCategory { BURNOUT, HARASSMENT, RETALIATION, OTHER }

data class ConcernStatusEvent(val label: String, val atLabel: String)

data class EmployeeConcern(
    val id: String,
    val tenantId: String,
    val employeeId: String,
    val mode: PulseMode,
    val category: ConcernCategory,
    val narrative: String,
    val timeline: List<ConcernStatusEvent>,
)
