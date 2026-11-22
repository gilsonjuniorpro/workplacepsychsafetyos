package com.workplacepsychsafetyos.core.anonymity.domain

import kotlinx.coroutines.flow.Flow

interface AggregationRepository {
    fun observeTeamAggregation(tenantId: String, teamId: String, thresholdK: Int): Flow<AggregationResult>
}
