package com.kumbara.kala.ui.screen.card

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.kumbara.kala.ui.components.*
import com.kumbara.kala.ui.theme.*
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardPreviewScreen(
    cardId: Long,
    viewModel: CardViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToEditor: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    LaunchedEffect(cardId) { viewModel.loadCard(cardId) }
    uiState.error?.let { ErrorDialog("Error", it, onDismiss = viewModel::clearError) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Story Card Preview") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } })
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            // Card Image
            uiState.card?.cardImagePath?.let { path ->
                Card(shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(8.dp)) {
                    AsyncImage(model = File(path), contentDescription = "Story Card",
                        modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(20.dp)),
                        contentScale = ContentScale.Crop)
                }
            }

            Spacer(Modifier.height(16.dp))

            // Info
            uiState.card?.let { card ->
                Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Terracotta50)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("Benefit Text", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(card.benefitText, style = MaterialTheme.typography.bodyMedium)
                        if (card.benefitTextKannada.isNotBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Text(card.benefitTextKannada, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Actions
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                KumbaraOutlinedButton(text = "Edit", onClick = onNavigateToEditor, icon = Icons.Default.Edit,
                    modifier = Modifier.weight(1f))
                KumbaraButton(text = "Export", onClick = viewModel::exportCard, isLoading = uiState.isExporting,
                    icon = Icons.Default.Download, modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            KumbaraButton(
                text = "Share to WhatsApp", onClick = viewModel::shareCard,
                isLoading = uiState.isSharing, icon = Icons.Default.Share,
                containerColor = AccentGreen
            )

            Spacer(Modifier.height(12.dp))

            TextButton(onClick = onNavigateToHome, modifier = Modifier.fillMaxWidth()) {
                Text("Back to Home")
            }
        }
    }
}
