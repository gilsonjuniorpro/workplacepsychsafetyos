package com.workplacepsychsafetyos.core.concern.domain

import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import kotlinx.coroutines.flow.Flow

interface ConcernRepository {
    fun observeConcerns(tenantId: String, employeeId: String): Flow<List<EmployeeConcern>>
    suspend fun raiseConcern(
        tenantId: String,
        employeeId: String,
        mode: PulseMode,
        category: ConcernCategory,
        narrative: String,
    ): EmployeeConcern
}
