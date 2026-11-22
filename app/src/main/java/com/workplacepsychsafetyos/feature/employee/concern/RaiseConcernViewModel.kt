package com.workplacepsychsafetyos.feature.employee.concern

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.concern.domain.ConcernCategory
import com.workplacepsychsafetyos.core.concern.domain.ConcernRepository
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.pulse.domain.PulseMode
import com.workplacepsychsafetyos.feature.employee.DEMO_EMPLOYEE_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RaiseConcernUiState(
    val category: ConcernCategory = ConcernCategory.OTHER,
    val narrative: String = "",
    val submittedId: String? = null,
)

@HiltViewModel
class RaiseConcernViewModel @Inject constructor(
    private val demoSessionRepository: DemoSessionRepository,
    private val concernRepository: ConcernRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(RaiseConcernUiState())
    val uiState: StateFlow<RaiseConcernUiState> = _uiState.asStateFlow()

    fun onNarrative(value: String) = _uiState.update { it.copy(narrative = value) }
    fun onCategory(value: ConcernCategory) = _uiState.update { it.copy(category = value) }

    fun submit() {
        viewModelScope.launch {
            val binding = demoSessionRepository.orgBinding.first()
            val created = concernRepository.raiseConcern(
                tenantId = binding.tenantId,
                employeeId = DEMO_EMPLOYEE_ID,
                mode = PulseMode.ANONYMOUS,
                category = _uiState.value.category,
                narrative = _uiState.value.narrative,
            )
            _uiState.update { it.copy(submittedId = created.id) }
        }
    }
}
