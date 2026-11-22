package com.workplacepsychsafetyos.feature.legal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun LegalQueueRoute(onSwitchProfile: () -> Unit, viewModel: LegalQueueViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LegalQueueScreen(uiState, onSwitchProfile, viewModel::toggleHold)
}

@Composable
fun LegalQueueScreen(
    uiState: LegalQueueUiState,
    onSwitchProfile: () -> Unit,
    onToggleHold: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().padding(24.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.legal_hub_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.legal_queue_supporting), style = MaterialTheme.typography.bodyLarge)
        if (uiState.cases.isEmpty()) {
            Text(stringResource(R.string.legal_queue_empty))
        } else {
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.cases, key = { it.id }) { safetyCase ->
                    Text(stringResource(R.string.legal_case_row, safetyCase.title, safetyCase.legalHold.toString()))
                    Button(onClick = { onToggleHold(safetyCase.id, !safetyCase.legalHold) }, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(if (safetyCase.legalHold) R.string.action_release_legal_hold else R.string.action_apply_legal_hold))
                    }
                }
            }
        }
        OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_switch_demo_profile))
        }
    }
}
