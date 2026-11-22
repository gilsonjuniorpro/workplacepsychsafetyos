package com.workplacepsychsafetyos.feature.hr

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R

@Composable
fun HrCaseDetailRoute(
    onBack: () -> Unit,
    viewModel: HrCaseDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HrCaseDetailScreen(
        uiState = uiState,
        onBack = onBack,
        onMarkInProgress = viewModel::markInProgress,
        onEscalate = viewModel::escalateToLegal,
    )
}

@Composable
fun HrCaseDetailScreen(
    uiState: HrCaseDetailUiState,
    onBack: () -> Unit,
    onMarkInProgress: () -> Unit,
    onEscalate: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().padding(24.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.hr_case_detail_title), style = MaterialTheme.typography.headlineMedium)
        val safetyCase = uiState.safetyCase
        if (safetyCase == null) {
            Text(stringResource(R.string.hr_case_detail_missing))
        } else {
            Text(safetyCase.title, style = MaterialTheme.typography.headlineSmall)
            Text(stringResource(R.string.hr_case_detail_status, safetyCase.status.name, safetyCase.employeeSafeStatus))
            Button(onClick = onMarkInProgress, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.action_case_in_progress))
            }
            Button(onClick = onEscalate, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.action_escalate_legal))
            }
        }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_back))
        }
    }
}
