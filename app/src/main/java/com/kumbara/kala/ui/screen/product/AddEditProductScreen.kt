package com.kumbara.kala.ui.screen.product

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.kumbara.kala.domain.model.ProductCategory
import com.kumbara.kala.ui.components.*
import com.kumbara.kala.ui.theme.*
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditProductScreen(
    productId: Long?,
    onNavigateBack: () -> Unit,
    onProductSaved: () -> Unit,
    viewModel: AddEditProductViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isEditing = productId != null

    LaunchedEffect(productId) { productId?.let { viewModel.loadProduct(it) } }
    LaunchedEffect(uiState.isSaved) { if (uiState.isSaved) onProductSaved() }

    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { viewModel.setImageUri(it) }
    }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) viewModel.onCameraImageCaptured()
    }

    uiState.error?.let { ErrorDialog("Error", it, onDismiss = viewModel::clearError) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Product" else "Add Product") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Default.ArrowBack, "Back") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // Image Section
            Card(
                onClick = { galleryLauncher.launch("image/*") },
                modifier = Modifier.fillMaxWidth().height(220.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Terracotta50)
            ) {
                if (uiState.imageUri != null || uiState.existingImagePath != null) {
                    AsyncImage(
                        model = uiState.imageUri ?: File(uiState.existingImagePath ?: ""),
                        contentDescription = "Product",
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(20.dp)),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.AddPhotoAlternate, null, modifier = Modifier.size(48.dp), tint = Terracotta400)
                        Spacer(Modifier.height(8.dp))
                        Text("Tap to add product photo", style = MaterialTheme.typography.bodyMedium, color = TextSecondaryLight)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            KumbaraTextField(value = uiState.name, onValueChange = viewModel::updateName, label = "Product Name / ಉತ್ಪನ್ನದ ಹೆಸರು",
                isError = uiState.nameError != null, errorMessage = uiState.nameError,
                leadingIcon = { Icon(Icons.Default.Inventory2, null) })

            Spacer(Modifier.height(16.dp))

            // Category Dropdown
            var expanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                OutlinedTextField(
                    value = uiState.category?.displayNameEn ?: "Select Category",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category / ವರ್ಗ") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(14.dp)
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    ProductCategory.entries.forEach { cat ->
                        DropdownMenuItem(text = { Text("${cat.displayNameEn} / ${cat.displayNameKn}") },
                            onClick = { viewModel.updateCategory(cat); expanded = false })
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            KumbaraTextField(value = uiState.description, onValueChange = viewModel::updateDescription,
                label = "Description / ವಿವರಣೆ", singleLine = false, maxLines = 4, minLines = 2,
                leadingIcon = { Icon(Icons.Default.Description, null) })

            Spacer(Modifier.height(32.dp))

            KumbaraButton(text = if (isEditing) "Update Product" else "Save Product", onClick = viewModel::saveProduct,
                isLoading = uiState.isSaving, icon = Icons.Default.Save)
        }
    }
}
