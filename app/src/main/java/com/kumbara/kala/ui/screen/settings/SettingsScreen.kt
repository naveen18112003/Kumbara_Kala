package com.kumbara.kala.ui.screen.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kumbara.kala.ui.components.KumbaraTextField
import com.kumbara.kala.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Settings") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } })
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            // Language
            SettingsSection("Language / ಭಾಷೆ") {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FilterChip(selected = uiState.language == "en", onClick = { viewModel.setLanguage("en") },
                        label = { Text("English") }, modifier = Modifier.weight(1f))
                    FilterChip(selected = uiState.language == "kn", onClick = { viewModel.setLanguage("kn") },
                        label = { Text("ಕನ್ನಡ") }, modifier = Modifier.weight(1f))
                }
            }

            // Export Quality
            SettingsSection("Export Quality") {
                val qualities = listOf(80 to "Standard", 95 to "High", 100 to "Maximum")
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    qualities.forEach { (q, label) ->
                        FilterChip(selected = uiState.exportQuality == q, onClick = { viewModel.setExportQuality(q) },
                            label = { Text(label) })
                    }
                }
            }

            // API Key
            SettingsSection("Gemini API Key") {
                KumbaraTextField(value = uiState.apiKey, onValueChange = viewModel::setApiKey,
                    label = "API Key", placeholder = "Enter your Gemini API key",
                    leadingIcon = { Icon(Icons.Default.Key, null) })
            }

            // Storage
            SettingsSection("Storage") {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Storage Used: ${uiState.storageUsed}", style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = viewModel::clearCache) { Text("Clear Cache") }
                }
            }

            // About
            SettingsSection("About") {
                Text("Kumbara-Kala v1.0.0", style = MaterialTheme.typography.bodyMedium)
                Text("Empowering traditional clay artisans", style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (uiState.cacheCleared) {
                Spacer(Modifier.height(8.dp))
                Card(colors = CardDefaults.cardColors(containerColor = AccentGreen.copy(alpha = 0.1f)), shape = RoundedCornerShape(12.dp)) {
                    Text("Cache cleared successfully!", Modifier.fillMaxWidth().padding(12.dp), style = MaterialTheme.typography.bodySmall, color = AccentGreen)
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Spacer(Modifier.height(16.dp))
    Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Terracotta600)
    Spacer(Modifier.height(8.dp))
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), content = content)
    }
}
