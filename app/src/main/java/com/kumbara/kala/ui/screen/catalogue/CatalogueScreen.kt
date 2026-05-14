package com.kumbara.kala.ui.screen.catalogue

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
import com.kumbara.kala.domain.model.Product
import com.kumbara.kala.domain.model.ProductCategory
import com.kumbara.kala.ui.components.*
import com.kumbara.kala.ui.theme.*
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogueScreen(
    viewModel: CatalogueViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToAddProduct: () -> Unit,
    onNavigateToEditProduct: (Long) -> Unit,
    onNavigateToBenefit: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Product Catalogue") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } },
                actions = { IconButton(onClick = onNavigateToAddProduct) { Icon(Icons.Default.Add, "Add") } }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Search
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = viewModel::updateSearchQuery,
                placeholder = { Text("Search products...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                singleLine = true
            )

            // Category Filter Chips
            ScrollableTabRow(selectedTabIndex = (uiState.selectedCategory?.ordinal?.plus(1)) ?: 0, edgePadding = 16.dp, divider = {}) {
                FilterChip(selected = uiState.selectedCategory == null, onClick = { viewModel.selectCategory(null) }, label = { Text("All") }, modifier = Modifier.padding(end = 8.dp))
                ProductCategory.entries.forEach { cat ->
                    FilterChip(selected = uiState.selectedCategory == cat, onClick = { viewModel.selectCategory(cat) }, label = { Text(cat.displayNameEn) }, modifier = Modifier.padding(end = 8.dp))
                }
            }

            Spacer(Modifier.height(8.dp))

            if (uiState.isLoading) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            } else if (uiState.filteredProducts.isEmpty()) {
                EmptyState(title = "No products found", message = "Add your first product or try different filters",
                    action = { KumbaraButton(text = "Add Product", onClick = onNavigateToAddProduct, modifier = Modifier.width(200.dp)) })
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.filteredProducts, key = { it.id }) { product ->
                        ProductGridItem(product, onEdit = { onNavigateToEditProduct(product.id) }, onGenerate = { onNavigateToBenefit(product.id) }, onDelete = { viewModel.deleteProduct(product.id) })
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductGridItem(product: Product, onEdit: () -> Unit, onGenerate: () -> Unit, onDelete: () -> Unit) {
    var showMenu by remember { mutableStateOf(false) }

    Card(onClick = onGenerate, shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp)) {
        Column {
            Box {
                AsyncImage(model = File(product.imagePath), contentDescription = product.name,
                    modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                    contentScale = ContentScale.Crop)
                Box(modifier = Modifier.align(Alignment.TopEnd)) {
                    IconButton(onClick = { showMenu = true }) { Icon(Icons.Default.MoreVert, null, tint = EarthCream) }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        DropdownMenuItem(text = { Text("Edit") }, onClick = { showMenu = false; onEdit() }, leadingIcon = { Icon(Icons.Default.Edit, null) })
                        DropdownMenuItem(text = { Text("Generate Card") }, onClick = { showMenu = false; onGenerate() }, leadingIcon = { Icon(Icons.Default.AutoAwesome, null) })
                        DropdownMenuItem(text = { Text("Delete") }, onClick = { showMenu = false; onDelete() }, leadingIcon = { Icon(Icons.Default.Delete, null, tint = ErrorRed) })
                    }
                }
            }
            Column(Modifier.padding(12.dp)) {
                Text(product.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Text(product.category.displayNameEn, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
