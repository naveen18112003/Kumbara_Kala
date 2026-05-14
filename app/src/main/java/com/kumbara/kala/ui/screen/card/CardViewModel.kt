package com.kumbara.kala.ui.screen.card

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.data.local.file.FileStorageManager
import com.kumbara.kala.domain.model.*
import com.kumbara.kala.domain.repository.*
import com.kumbara.kala.util.ShareUtils
import com.kumbara.kala.util.StoryCardRenderer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CardUiState(
    val card: StoryCard? = null,
    val product: Product? = null,
    val isExporting: Boolean = false,
    val isSharing: Boolean = false,
    val exportedPath: String? = null,
    val shareSuccess: Boolean? = null,
    val error: String? = null,
    // Editor state
    val editedText: String = "",
    val fontScale: Float = 1.0f,
    val textPositionY: Float = 0.65f,
    val selectedTemplate: String = "default",
    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)

@HiltViewModel
class CardViewModel @Inject constructor(
    application: Application,
    private val storyCardRepository: StoryCardRepository,
    private val productRepository: ProductRepository,
    private val analyticsRepository: AnalyticsRepository,
    private val fileStorageManager: FileStorageManager,
    private val storyCardRenderer: StoryCardRenderer,
    private val shareUtils: ShareUtils,
    private val preferencesManager: PreferencesManager
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(CardUiState())
    val uiState: StateFlow<CardUiState> = _uiState.asStateFlow()

    fun loadCard(cardId: Long) {
        viewModelScope.launch {
            storyCardRepository.getCardByIdOnce(cardId)?.let { card ->
                val product = productRepository.getProductByIdOnce(card.productId)
                _uiState.update {
                    it.copy(card = card, product = product, editedText = card.benefitText,
                        fontScale = card.fontScale, textPositionY = card.textPositionY,
                        selectedTemplate = card.templateId)
                }
            }
        }
    }

    fun exportCard() {
        val card = _uiState.value.card ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isExporting = true) }
            try {
                val product = _uiState.value.product ?: return@launch
                val quality = preferencesManager.exportQuality.first()
                val bitmap = storyCardRenderer.renderCard(
                    productImagePath = product.imagePath, benefitText = card.benefitText,
                    artisanName = card.artisanName, artisanPhone = card.artisanPhone,
                    templateId = card.templateId, fontScale = card.fontScale, textPositionY = card.textPositionY
                )
                val path = fileStorageManager.exportCard(bitmap, quality)
                bitmap.recycle()
                storyCardRepository.updateCard(card.copy(exportedImagePath = path))
                analyticsRepository.trackEvent(AnalyticsEvent(eventType = EventType.CARD_EXPORTED, productId = card.productId))
                _uiState.update { it.copy(isExporting = false, exportedPath = path) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isExporting = false, error = "Export failed: ${e.message}") }
            }
        }
    }

    fun shareCard() {
        val card = _uiState.value.card ?: return
        val imagePath = _uiState.value.exportedPath ?: card.cardImagePath ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSharing = true) }
            val caption = shareUtils.buildShareCaption(card.artisanName, _uiState.value.product?.name ?: "", card.benefitText, card.artisanPhone)
            val success = shareUtils.shareToWhatsApp(getApplication(), imagePath, caption)
            if (success) analyticsRepository.trackEvent(AnalyticsEvent(eventType = EventType.CARD_SHARED, productId = card.productId))
            _uiState.update { it.copy(isSharing = false, shareSuccess = success) }
        }
    }

    fun updateEditedText(text: String) { _uiState.update { it.copy(editedText = text) } }
    fun updateFontScale(scale: Float) { _uiState.update { it.copy(fontScale = scale.coerceIn(0.5f, 2.0f)) } }
    fun updateTextPositionY(y: Float) { _uiState.update { it.copy(textPositionY = y.coerceIn(0.3f, 0.85f)) } }
    fun updateTemplate(templateId: String) { _uiState.update { it.copy(selectedTemplate = templateId) } }

    fun saveEdits() {
        val card = _uiState.value.card ?: return
        val state = _uiState.value
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            try {
                val product = _uiState.value.product ?: return@launch
                val bitmap = storyCardRenderer.renderCard(
                    productImagePath = product.imagePath, benefitText = state.editedText,
                    artisanName = card.artisanName, artisanPhone = card.artisanPhone,
                    templateId = state.selectedTemplate, fontScale = state.fontScale, textPositionY = state.textPositionY
                )
                val cardPath = fileStorageManager.saveCardImage(bitmap)
                bitmap.recycle()

                val updatedCard = card.copy(benefitText = state.editedText, fontScale = state.fontScale,
                    textPositionY = state.textPositionY, templateId = state.selectedTemplate,
                    cardImagePath = cardPath, isEdited = true)
                storyCardRepository.updateCard(updatedCard)
                _uiState.update { it.copy(isSaving = false, isSaved = true, card = updatedCard) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSaving = false, error = "Save failed: ${e.message}") }
            }
        }
    }

    fun clearError() { _uiState.update { it.copy(error = null) } }
}
