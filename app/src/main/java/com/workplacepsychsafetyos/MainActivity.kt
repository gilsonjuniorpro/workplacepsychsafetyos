package com.workplacepsychsafetyos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WorkplacePsychSafetyOSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShellPlaceholder(
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}

@Composable
fun ShellPlaceholder(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.shell_placeholder_title),
        style = MaterialTheme.typography.headlineMedium,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun ShellPlaceholderPreview() {
    WorkplacePsychSafetyOSTheme {
        ShellPlaceholder()
    }
}
