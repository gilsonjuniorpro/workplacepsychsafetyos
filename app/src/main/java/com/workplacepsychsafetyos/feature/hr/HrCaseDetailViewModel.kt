package com.workplacepsychsafetyos.feature.hr

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.cases.domain.SafetyCase
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import com.workplacepsychsafetyos.core.navigation.HrCaseDetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HrCaseDetailUiState(
    val isLoading: Boolean = true,
    val safetyCase: SafetyCase? = null,
    val message: String? = null,
)

@HiltViewModel
class HrCaseDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    demoSessionRepository: DemoSessionRepository,
    private val caseRepository: CaseRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<HrCaseDetailRoute>()

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<HrCaseDetailUiState> = demoSessionRepository.orgBinding
        .flatMapLatest { binding ->
            caseRepository.observeCase(binding.tenantId, route.caseId).map {
                HrCaseDetailUiState(isLoading = false, safetyCase = it)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HrCaseDetailUiState())

    fun escalateToLegal() {
        viewModelScope.launch {
            val c = uiState.value.safetyCase ?: return@launch
            caseRepository.transition(c.tenantId, c.id, CaseStatus.ESCALATED_LEGAL, "escalate to legal")
        }
    }

    fun markInProgress() {
        viewModelScope.launch {
            val c = uiState.value.safetyCase ?: return@launch
            caseRepository.transition(c.tenantId, c.id, CaseStatus.IN_PROGRESS, "start work")
        }
    }
}
