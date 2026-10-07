package com.workplacepsychsafetyos.feature.sso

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.workplacepsychsafetyos.R

@Composable
fun SsoStubScreen(onBack: () -> Unit, modifier: Modifier = Modifier) {
    var message by remember { mutableStateOf<String?>(null) }
    Column(modifier.fillMaxSize().padding(24.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.sso_stub_title), style = MaterialTheme.typography.headlineMedium)
        Text(stringResource(R.string.sso_stub_supporting), style = MaterialTheme.typography.bodyLarge)
        Button(onClick = { message = "success" }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_sso_success))
        }
        Button(onClick = { message = "failure" }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_sso_failure))
        }
        message?.let {
            Text(
                if (it == "success") stringResource(R.string.sso_stub_success)
                else stringResource(R.string.sso_stub_failure),
            )
        }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.action_back))
        }
    }
}
