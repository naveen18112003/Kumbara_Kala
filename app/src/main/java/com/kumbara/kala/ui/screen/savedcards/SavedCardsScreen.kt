package com.kumbara.kala.ui.screen.savedcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.kumbara.kala.ui.components.EmptyState
import com.kumbara.kala.ui.theme.*
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedCardsScreen(
    viewModel: SavedCardsViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToCardPreview: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Saved Cards") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } })
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else if (uiState.cards.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding)) {
                EmptyState(title = "No saved cards", message = "Generate a story card from your products to see it here",
                    icon = { Icon(Icons.Default.Collections, null, Modifier.size(64.dp), tint = Terracotta300) })
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize().padding(padding)
            ) {
                items(uiState.cards, key = { it.id }) { card ->
                    Card(onClick = { onNavigateToCardPreview(card.id) }, shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(2.dp)) {
                        Column {
                            card.cardImagePath?.let { path ->
                                AsyncImage(model = File(path), contentDescription = null,
                                    modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                                    contentScale = ContentScale.Crop)
                            }
                            Column(Modifier.padding(12.dp)) {
                                Text(card.artisanName, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                Text(card.benefitText, style = MaterialTheme.typography.bodySmall, maxLines = 2,
                                    overflow = TextOverflow.Ellipsis, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(card.createdAt)),
                                    style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}
