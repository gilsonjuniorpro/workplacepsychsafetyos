package com.workplacepsychsafetyos.core.anonymity.domain

data class TeamAggregation(
    val tenantId: String,
    val teamId: String,
    val responseCount: Int,
    val thresholdK: Int,
    val averageScores: Map<String, Double>,
)

sealed class AggregationResult {
    data class Ready(val aggregation: TeamAggregation) : AggregationResult()
    data class BelowThreshold(val responseCount: Int, val thresholdK: Int) : AggregationResult()
}
