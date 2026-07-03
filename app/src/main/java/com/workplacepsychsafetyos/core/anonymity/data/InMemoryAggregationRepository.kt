package com.workplacepsychsafetyos.core.anonymity.data

import com.workplacepsychsafetyos.core.anonymity.domain.AggregationRepository
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationResult
import com.workplacepsychsafetyos.core.anonymity.domain.TeamAggregation
import com.workplacepsychsafetyos.core.pulse.data.InMemoryPulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryAggregationRepository @Inject constructor(
    private val pulseRepository: InMemoryPulseRepository,
) : AggregationRepository {
    override fun observeTeamAggregation(
        tenantId: String,
        teamId: String,
        thresholdK: Int,
    ): Flow<AggregationResult> = pulseRepository.observeStoredSubmissions().map { submissions ->
        val team = submissions.filter { it.tenantId == tenantId && it.teamId == teamId }
        val count = team.size
        if (count < thresholdK) {
            AggregationResult.BelowThreshold(responseCount = count, thresholdK = thresholdK)
        } else {
            val averages = PulseTopic.entries.associate { topic ->
                topic.name to team.mapNotNull { it.scores[topic]?.value }.average()
            }
            AggregationResult.Ready(
                TeamAggregation(
                    tenantId = tenantId,
                    teamId = teamId,
                    responseCount = count,
                    thresholdK = thresholdK,
                    averageScores = averages,
                ),
            )
        }
    }
}
