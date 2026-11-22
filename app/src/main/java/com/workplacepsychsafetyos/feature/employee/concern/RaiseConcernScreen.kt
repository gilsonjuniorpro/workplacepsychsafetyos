package com.workplacepsychsafetyos.feature.employee.concern

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.workplacepsychsafetyos.R
import com.workplacepsychsafetyos.core.concern.domain.ConcernCategory

@Composable
fun RaiseConcernRoute(onFinished: () -> Unit, onBack: () -> Unit, viewModel: RaiseConcernViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState.submittedId) { if (uiState.submittedId != null) onFinished() }
    RaiseConcernScreen(uiState, viewModel::onNarrative, viewModel::onCategory, viewModel::submit, onBack)
}

@Composable
fun RaiseConcernScreen(
    uiState: RaiseConcernUiState,
    onNarrative: (String) -> Unit,
    onCategory: (ConcernCategory) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize().padding(24.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.concern_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.concern_supporting), style = MaterialTheme.typography.bodyLarge)
        ConcernCategory.entries.forEach { category ->
            OutlinedButton(onClick = { onCategory(category) }, modifier = Modifier.fillMaxWidth()) {
                Text(category.name)
            }
        }
        OutlinedTextField(
            value = uiState.narrative,
            onValueChange = onNarrative,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.concern_narrative_label)) },
        )
        Button(onClick = onSubmit, enabled = uiState.narrative.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_submit_concern))
        }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_back))
        }
    }
}
