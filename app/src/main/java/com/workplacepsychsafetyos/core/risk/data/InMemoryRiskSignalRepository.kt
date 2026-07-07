package com.workplacepsychsafetyos.core.risk.data

import com.workplacepsychsafetyos.core.pulse.data.InMemoryPulseRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseTopic
import com.workplacepsychsafetyos.core.risk.domain.RiskSeverity
import com.workplacepsychsafetyos.core.risk.domain.RiskSignal
import com.workplacepsychsafetyos.core.risk.domain.RiskSignalRepository
import com.workplacepsychsafetyos.core.risk.domain.RiskType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryRiskSignalRepository @Inject constructor(
    private val pulseRepository: InMemoryPulseRepository,
) : RiskSignalRepository {
    override fun observeTeamSignals(tenantId: String, teamId: String): Flow<List<RiskSignal>> =
        pulseRepository.observeStoredSubmissions().map { submissions ->
            val team = submissions.filter { it.tenantId == tenantId && it.teamId == teamId }
            if (team.isEmpty()) return@map emptyList()
            val signals = mutableListOf<RiskSignal>()
            fun avg(topic: PulseTopic): Double =
                team.mapNotNull { it.scores[topic]?.value }.average()

            val burnout = avg(PulseTopic.WORKLOAD_BURNOUT)
            if (burnout >= 4.0) {
                signals += RiskSignal(
                    id = "risk-burnout-$teamId",
                    tenantId = tenantId,
                    teamId = teamId,
                    type = RiskType.BURNOUT,
                    severity = if (burnout >= 4.5) RiskSeverity.CRITICAL else RiskSeverity.ELEVATED,
                    summary = "Elevated burnout scores in latest pulse window",
                )
            }
            val retaliation = avg(PulseTopic.RETALIATION_FEAR)
            if (retaliation >= 4.0) {
                signals += RiskSignal(
                    id = "risk-retaliation-$teamId",
                    tenantId = tenantId,
                    teamId = teamId,
                    type = RiskType.RETALIATION_FEAR,
                    severity = RiskSeverity.ELEVATED,
                    summary = "Retaliation fear trending high",
                )
            }
            val harassment = avg(PulseTopic.HARASSMENT_CLIMATE)
            if (harassment >= 4.0) {
                signals += RiskSignal(
                    id = "risk-harassment-$teamId",
                    tenantId = tenantId,
                    teamId = teamId,
                    type = RiskType.HARASSMENT_CLIMATE,
                    severity = RiskSeverity.ELEVATED,
                    summary = "Harassment climate signal from pulse themes",
                )
            }
            signals
        }
}
