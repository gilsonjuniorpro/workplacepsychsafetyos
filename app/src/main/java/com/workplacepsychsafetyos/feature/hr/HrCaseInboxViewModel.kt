package com.workplacepsychsafetyos.feature.hr

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.workplacepsychsafetyos.core.cases.domain.CaseRepository
import com.workplacepsychsafetyos.core.cases.domain.SafetyCase
import com.workplacepsychsafetyos.core.demo.domain.DemoSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class HrCaseInboxUiState(
    val isLoading: Boolean = true,
    val cases: List<SafetyCase> = emptyList(),
)

@HiltViewModel
class HrCaseInboxViewModel @Inject constructor(
    demoSessionRepository: DemoSessionRepository,
    caseRepository: CaseRepository,
) : ViewModel() {
    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<HrCaseInboxUiState> = demoSessionRepository.orgBinding
        .flatMapLatest { binding ->
            caseRepository.observeCases(binding.tenantId).map {
                HrCaseInboxUiState(isLoading = false, cases = it)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HrCaseInboxUiState())
}
