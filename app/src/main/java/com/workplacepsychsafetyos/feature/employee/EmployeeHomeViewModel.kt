package com.workplacepsychsafetyos.feature.employee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseDue
import com.workplacepsychsafetyos.core.pulse.domain.PulseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class EmployeeHomeUiState(
    val isLoading: Boolean = true,
    val pulseDue: PulseDue? = null,
)

/**
 * Demo employee identity until directory sync seeds land.
 */
internal const val DEMO_EMPLOYEE_ID = "employee-demo-1"

@HiltViewModel
class EmployeeHomeViewModel @Inject constructor(
    demoSessionRepository: DemoSessionRepository,
    private val pulseRepository: PulseRepository,
) : ViewModel() {

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<EmployeeHomeUiState> = demoSessionRepository.orgBinding
        .flatMapLatest { binding ->
            pulseRepository.observePulseDue(
                tenantId = binding.tenantId,
                teamId = binding.teamId,
                employeeId = DEMO_EMPLOYEE_ID,
            ).map { due ->
                EmployeeHomeUiState(
                    isLoading = false,
                    pulseDue = due,
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = EmployeeHomeUiState(),
        )
}
