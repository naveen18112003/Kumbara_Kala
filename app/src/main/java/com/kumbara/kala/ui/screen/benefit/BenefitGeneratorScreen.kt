package com.kumbara.kala.ui.screen.benefit

import androidx.compose.animation.*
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
fun BenefitGeneratorScreen(
    productId: Long,
    viewModel: BenefitGeneratorViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToCardPreview: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(productId) { viewModel.loadProduct(productId) }
    LaunchedEffect(uiState.generatedCardId) { uiState.generatedCardId?.let { onNavigateToCardPreview(it) } }

    uiState.error?.let { ErrorDialog("Notice", it, onDismiss = viewModel::clearError) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Benefit Generator") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)) {
            // Product Preview
            uiState.product?.let { product ->
                Card(shape = RoundedCornerShape(20.dp)) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(model = File(product.imagePath), contentDescription = product.name,
                            modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop)
                        Spacer(Modifier.width(16.dp))
                        Column(Modifier.weight(1f)) {
                            Text(product.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(product.category.displayNameEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (product.description.isNotBlank()) Text(product.description, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                        }
                    }
                }
            }

            if (uiState.isOffline) {
                Spacer(Modifier.height(8.dp))
                Card(colors = CardDefaults.cardColors(containerColor = AccentAmber.copy(alpha = 0.15f)), shape = RoundedCornerShape(12.dp)) {
                    Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.WifiOff, null, tint = AccentAmber)
                        Spacer(Modifier.width(8.dp))
                        Text("Offline — will use local benefit templates", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            KumbaraButton(
                text = if (uiState.isGenerating) "Generating..." else "✨ Generate AI Benefit",
                onClick = viewModel::generateBenefit,
                isLoading = uiState.isGenerating,
                icon = Icons.Default.AutoAwesome
            )

            if (uiState.isGenerating) {
                Spacer(Modifier.height(8.dp))
                KumbaraOutlinedButton(text = "Cancel", onClick = viewModel::cancelGeneration)
            }

            // Result
            AnimatedVisibility(visible = uiState.benefitResult != null, enter = fadeIn() + expandVertically()) {
                uiState.benefitResult?.let { result ->
                    Column {
                        Spacer(Modifier.height(24.dp))

                        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Terracotta50)) {
                            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Lightbulb, null, tint = EarthOchre)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Benefit (English)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    if (result.isFromFallback) {
                                        Spacer(Modifier.width(8.dp))
                                        AssistChip(onClick = {}, label = { Text("Offline", style = MaterialTheme.typography.labelSmall) })
                                    }
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(result.benefitTextEnglish, style = MaterialTheme.typography.bodyLarge)

                                if (result.benefitTextKannada.isNotBlank()) {
                                    Spacer(Modifier.height(16.dp))
                                    Text("ಲಾಭ (ಕನ್ನಡ)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(4.dp))
                                    Text(result.benefitTextKannada, style = MaterialTheme.typography.bodyLarge)
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            KumbaraOutlinedButton(text = "Regenerate", onClick = viewModel::generateBenefit,
                                icon = Icons.Default.Refresh, modifier = Modifier.weight(1f))
                            KumbaraButton(text = "Create Card", onClick = viewModel::createStoryCard,
                                isLoading = uiState.isCreatingCard, icon = Icons.Default.Style, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}
