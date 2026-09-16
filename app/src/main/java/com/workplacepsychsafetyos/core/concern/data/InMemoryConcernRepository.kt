package com.workplacepsychsafetyos.core.concern.data

import com.workplacepsychsafetyos.core.concern.domain.ConcernCategory
import com.workplacepsychsafetyos.core.concern.domain.ConcernRepository
import com.workplacepsychsafetyos.core.concern.domain.ConcernStatusEvent
import com.workplacepsychsafetyos.core.concern.domain.EmployeeConcern
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryConcernRepository @Inject constructor() : ConcernRepository {
    private val concerns = MutableStateFlow<List<EmployeeConcern>>(emptyList())

    override fun observeConcerns(tenantId: String, employeeId: String): Flow<List<EmployeeConcern>> =
        concerns.map { all -> all.filter { it.tenantId == tenantId && it.employeeId == employeeId } }

    override suspend fun raiseConcern(
        tenantId: String,
        employeeId: String,
        mode: PulseMode,
        category: ConcernCategory,
        narrative: String,
    ): EmployeeConcern {
        val created = EmployeeConcern(
            id = "concern-${concerns.value.size + 1}",
            tenantId = tenantId,
            employeeId = employeeId,
            mode = mode,
            category = category,
            narrative = narrative,
            timeline = listOf(
                ConcernStatusEvent(label = "Submitted", atLabel = "Just now"),
                ConcernStatusEvent(label = "Received by HR", atLabel = "Pending review"),
            ),
        )
        concerns.value = concerns.value + created
        return created
    }
}
