package com.workplacepsychsafetyos.core.risk.domain

import kotlinx.coroutines.flow.Flow

interface RiskSignalRepository {
    fun observeTeamSignals(tenantId: String, teamId: String): Flow<List<RiskSignal>>
}
