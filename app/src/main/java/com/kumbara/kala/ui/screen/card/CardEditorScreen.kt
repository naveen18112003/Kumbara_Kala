package com.kumbara.kala.ui.screen.card

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.kumbara.kala.ui.components.*
import com.kumbara.kala.ui.theme.*
import com.kumbara.kala.util.Constants
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardEditorScreen(
    cardId: Long,
    viewModel: CardViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onSaved: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(cardId) { viewModel.loadCard(cardId) }
    LaunchedEffect(uiState.isSaved) { if (uiState.isSaved) onSaved() }
    uiState.error?.let { ErrorDialog("Error", it, onDismiss = viewModel::clearError) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Edit Card") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } })
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            // Preview
            uiState.card?.cardImagePath?.let { path ->
                Card(shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(4.dp)) {
                    AsyncImage(model = File(path), contentDescription = "Card Preview",
                        modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop)
                }
            }

            Spacer(Modifier.height(20.dp))

            // Edit Text
            Text("Benefit Text", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            KumbaraTextField(value = uiState.editedText, onValueChange = viewModel::updateEditedText,
                label = "Edit benefit text", singleLine = false, maxLines = 6, minLines = 3)

            Spacer(Modifier.height(20.dp))

            // Font Scale
            Text("Font Size: ${"%.1f".format(uiState.fontScale)}x", style = MaterialTheme.typography.titleSmall)
            Slider(value = uiState.fontScale, onValueChange = viewModel::updateFontScale,
                valueRange = 0.5f..2.0f, steps = 5,
                colors = SliderDefaults.colors(thumbColor = Terracotta500, activeTrackColor = Terracotta400))

            // Text Position
            Text("Text Position", style = MaterialTheme.typography.titleSmall)
            Slider(value = uiState.textPositionY, onValueChange = viewModel::updateTextPositionY,
                valueRange = 0.3f..0.85f, steps = 10,
                colors = SliderDefaults.colors(thumbColor = Terracotta500, activeTrackColor = Terracotta400))

            Spacer(Modifier.height(16.dp))

            // Template Selection
            Text("Template", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Constants.CARD_TEMPLATES.forEach { template ->
                    FilterChip(
                        selected = uiState.selectedTemplate == template,
                        onClick = { viewModel.updateTemplate(template) },
                        label = { Text(template.replaceFirstChar { it.uppercase() }, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            KumbaraButton(text = "Save Changes", onClick = viewModel::saveEdits,
                isLoading = uiState.isSaving, icon = Icons.Default.Save)
        }
    }
}
