package com.kumbara.kala.ui.screen.product

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.file.FileStorageManager
import com.kumbara.kala.domain.model.Product
import com.kumbara.kala.domain.model.ProductCategory
import com.kumbara.kala.domain.repository.ProductRepository
import com.kumbara.kala.domain.model.AnalyticsEvent
import com.kumbara.kala.domain.model.EventType
import com.kumbara.kala.domain.repository.AnalyticsRepository
import com.kumbara.kala.util.ImageCompressor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddEditProductUiState(
    val name: String = "",
    val category: ProductCategory? = null,
    val description: String = "",
    val imageUri: Uri? = null,
    val existingImagePath: String? = null,
    val cameraUri: Uri? = null,
    val nameError: String? = null,
    val isSaving: Boolean = false,
    val isSaved: Boolean = false,
    val error: String? = null,
    val editingProductId: Long? = null
)

@HiltViewModel
class AddEditProductViewModel @Inject constructor(
    application: Application,
    private val productRepository: ProductRepository,
    private val analyticsRepository: AnalyticsRepository,
    private val fileStorageManager: FileStorageManager,
    private val imageCompressor: ImageCompressor
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(AddEditProductUiState())
    val uiState: StateFlow<AddEditProductUiState> = _uiState.asStateFlow()

    fun loadProduct(id: Long) {
        viewModelScope.launch {
            productRepository.getProductByIdOnce(id)?.let { product ->
                _uiState.update {
                    it.copy(name = product.name, category = product.category, description = product.description,
                        existingImagePath = product.imagePath, editingProductId = product.id)
                }
            }
        }
    }

    fun updateName(value: String) { _uiState.update { it.copy(name = value.take(100), nameError = null) } }
    fun updateCategory(value: ProductCategory) { _uiState.update { it.copy(category = value) } }
    fun updateDescription(value: String) { _uiState.update { it.copy(description = value.take(500)) } }
    fun setImageUri(uri: Uri) { _uiState.update { it.copy(imageUri = uri) } }
    fun onCameraImageCaptured() { _uiState.update { it.copy(imageUri = it.cameraUri) } }
    fun clearError() { _uiState.update { it.copy(error = null) } }

    fun saveProduct() {
        val state = _uiState.value
        if (state.name.isBlank()) { _uiState.update { it.copy(nameError = "Product name is required") }; return }
        if (state.imageUri == null && state.existingImagePath == null) { _uiState.update { it.copy(error = "Please add a product photo") }; return }
        if (state.category == null) { _uiState.update { it.copy(error = "Please select a category") }; return }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            try {
                val imagePath = if (state.imageUri != null) {
                    val compressed = imageCompressor.compressImage(getApplication(), state.imageUri)
                        ?: throw Exception("Failed to process image")
                    fileStorageManager.saveProductBitmap(compressed)
                } else {
                    state.existingImagePath!!
                }

                val product = Product(
                    id = state.editingProductId ?: 0,
                    name = state.name.trim(),
                    category = state.category,
                    description = state.description.trim(),
                    imagePath = imagePath
                )

                if (state.editingProductId != null) {
                    productRepository.updateProduct(product)
                } else {
                    productRepository.addProduct(product)
                    analyticsRepository.trackEvent(AnalyticsEvent(eventType = EventType.PRODUCT_ADDED))
                }

                _uiState.update { it.copy(isSaving = false, isSaved = true) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSaving = false, error = "Failed to save: ${e.message}") }
            }
        }
    }
}
