package com.workplacepsychsafetyos.feature.hr

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R

@Composable
fun HrCaseInboxRoute(
    onSwitchProfile: () -> Unit,
    onOpenCase: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HrCaseInboxViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HrCaseInboxScreen(uiState, onSwitchProfile, onOpenCase, modifier)
}

@Composable
fun HrCaseInboxScreen(
    uiState: HrCaseInboxUiState,
    onSwitchProfile: () -> Unit,
    onOpenCase: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().padding(24.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.hr_hub_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.hr_inbox_supporting), style = MaterialTheme.typography.bodyLarge)
        if (uiState.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
        } else if (uiState.cases.isEmpty()) {
            Text(stringResource(R.string.hr_inbox_empty))
        } else {
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.cases, key = { it.id }) { safetyCase ->
                    Text(
                        text = stringResource(
                            R.string.hr_case_row,
                            safetyCase.title,
                            safetyCase.status.name,
                        ),
                        modifier = Modifier.fillMaxWidth().clickable { onOpenCase(safetyCase.id) },
                    )
                }
            }
        }
        OutlinedButton(onClick = onSwitchProfile, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_switch_demo_profile))
        }
    }
}
