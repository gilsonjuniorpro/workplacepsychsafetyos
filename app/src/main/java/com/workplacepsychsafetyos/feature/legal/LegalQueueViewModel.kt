package com.workplacepsychsafetyos.feature.legal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.CaseStatus
import com.workplacepsychsafetyos.core.cases.domain.SafetyCase
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LegalQueueUiState(val isLoading: Boolean = true, val cases: List<SafetyCase> = emptyList())

@HiltViewModel
class LegalQueueViewModel @Inject constructor(
    demoSessionRepository: DemoSessionRepository,
    private val caseRepository: CaseRepository,
) : ViewModel() {
    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<LegalQueueUiState> = demoSessionRepository.orgBinding
        .flatMapLatest { binding ->
            caseRepository.observeCases(binding.tenantId).map { cases ->
                LegalQueueUiState(
                    isLoading = false,
                    cases = cases.filter { it.status == CaseStatus.ESCALATED_LEGAL || it.legalHold },
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LegalQueueUiState())

    fun toggleHold(caseId: String, enabled: Boolean) {
        viewModelScope.launch {
            val tenantId = uiState.value.cases.firstOrNull { it.id == caseId }?.tenantId ?: return@launch
            caseRepository.setLegalHold(tenantId, caseId, enabled)
        }
    }
}
