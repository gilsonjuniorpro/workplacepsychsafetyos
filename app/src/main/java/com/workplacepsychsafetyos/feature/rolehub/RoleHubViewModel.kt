package com.workplacepsychsafetyos.feature.rolehub

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.demo.domain.DemoOrgBinding
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.tenant.domain.DemoTeam
import com.workplacepsychsafetyos.core.tenant.domain.DemoTenant
import com.workplacepsychsafetyos.core.tenant.domain.TenantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RoleHubUiState(
    val isLoading: Boolean = true,
    val tenant: DemoTenant? = null,
    val team: DemoTeam? = null,
    val availableTenants: List<DemoTenant> = emptyList(),
    val teamsByTenant: Map<String, DemoTeam> = emptyMap(),
)

@HiltViewModel
class RoleHubViewModel @Inject constructor(
    private val demoSessionRepository: DemoSessionRepository,
    tenantRepository: TenantRepository,
) : ViewModel() {

    val uiState: StateFlow<RoleHubUiState> = combine(
        demoSessionRepository.orgBinding,
        tenantRepository.tenants,
        tenantRepository.teams,
    ) { binding, tenants, teams ->
        val teamsByTenant = teams.associateBy { it.tenantId }
        RoleHubUiState(
            isLoading = false,
            tenant = tenants.firstOrNull { it.id == binding.tenantId },
            team = teams.firstOrNull { it.tenantId == binding.tenantId && it.id == binding.teamId },
            availableTenants = tenants,
            teamsByTenant = teamsByTenant,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = RoleHubUiState(),
    )

    fun cycleTenant() {
        viewModelScope.launch {
            val current = uiState.value
            val tenants = current.availableTenants
            if (tenants.isEmpty()) return@launch
            val currentIndex = tenants.indexOfFirst { it.id == current.tenant?.id }.coerceAtLeast(0)
            val nextTenant = tenants[(currentIndex + 1) % tenants.size]
            val nextTeam = current.teamsByTenant[nextTenant.id] ?: return@launch
            demoSessionRepository.selectOrgBinding(
                DemoOrgBinding(tenantId = nextTenant.id, teamId = nextTeam.id),
            )
        }
    }
}
