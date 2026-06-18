package com.workplacepsychsafetyos.feature.employee.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.pulse.domain.PersonalPulseHistoryItem
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import com.workplacepsychsafetyos.feature.employee.DEMO_EMPLOYEE_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class PulseHistoryUiState(
    val isLoading: Boolean = true,
    val items: List<PersonalPulseHistoryItem> = emptyList(),
)

@HiltViewModel
class PulseHistoryViewModel @Inject constructor(
    demoSessionRepository: DemoSessionRepository,
    pulseRepository: PulseRepository,
) : ViewModel() {

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<PulseHistoryUiState> = demoSessionRepository.orgBinding
        .flatMapLatest { binding ->
            pulseRepository.observePersonalHistory(
                tenantId = binding.tenantId,
                employeeId = DEMO_EMPLOYEE_ID,
            ).map { items ->
                PulseHistoryUiState(isLoading = false, items = items)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PulseHistoryUiState(),
        )
}
