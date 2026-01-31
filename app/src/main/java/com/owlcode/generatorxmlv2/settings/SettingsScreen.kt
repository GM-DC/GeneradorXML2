package com.owlcode.generatorxmlv2.settings

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.owlcode.generatorxmlv2.presentation.settings.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.load()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Configuración de IA", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = state.apiKey,
            onValueChange = { viewModel.onApiKeyChange(it) },
            label = { Text("OPENAI_API_KEY") },
            modifier = Modifier,
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true
        )

        OutlinedTextField(
            value = state.endpoint,
            onValueChange = { viewModel.onEndpointChange(it) },
            label = { Text("IA_ENDPOINT") },
            singleLine = true
        )

        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            viewModel.onSave()
            Toast.makeText(context, "Guardado", Toast.LENGTH_SHORT).show()
        }) {
            Text("Guardar")
        }
    }
}
