package com.workplacepsychsafetyos.feature.manager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationRepository
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationResult
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.risk.domain.RiskSignal
import com.workplacepsychsafetyos.core.risk.domain.RiskSignalRepository
import com.workplacepsychsafetyos.core.tenant.domain.TenantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class ManagerDashboardUiState(
    val isLoading: Boolean = true,
    val aggregation: AggregationResult? = null,
    val signals: List<RiskSignal> = emptyList(),
)

@HiltViewModel
class ManagerDashboardViewModel @Inject constructor(
    demoSessionRepository: DemoSessionRepository,
    tenantRepository: TenantRepository,
    aggregationRepository: AggregationRepository,
    riskSignalRepository: RiskSignalRepository,
) : ViewModel() {
    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<ManagerDashboardUiState> = combine(
        demoSessionRepository.orgBinding,
        tenantRepository.tenants,
    ) { binding, tenants -> binding to tenants }
        .flatMapLatest { (binding, tenants) ->
            val k = tenants.firstOrNull { it.id == binding.tenantId }?.anonymityThresholdK ?: 5
            combine(
                aggregationRepository.observeTeamAggregation(binding.tenantId, binding.teamId, k),
                riskSignalRepository.observeTeamSignals(binding.tenantId, binding.teamId),
            ) { aggregation, signals ->
                ManagerDashboardUiState(
                    isLoading = false,
                    aggregation = aggregation,
                    signals = signals,
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ManagerDashboardUiState())
}
