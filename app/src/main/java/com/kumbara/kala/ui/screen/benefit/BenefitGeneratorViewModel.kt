package com.kumbara.kala.ui.screen.benefit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.data.local.datastore.PreferencesManager
import com.kumbara.kala.data.local.file.FileStorageManager
import com.kumbara.kala.domain.model.*
import com.kumbara.kala.domain.repository.*
import com.kumbara.kala.util.NetworkMonitor
import com.kumbara.kala.util.StoryCardRenderer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BenefitUiState(
    val product: Product? = null,
    val artisan: Artisan? = null,
    val benefitResult: BenefitResult? = null,
    val isGenerating: Boolean = false,
    val isCreatingCard: Boolean = false,
    val isOffline: Boolean = false,
    val generatedCardId: Long? = null,
    val error: String? = null
)

@HiltViewModel
class BenefitGeneratorViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val artisanRepository: ArtisanRepository,
    private val aiBenefitRepository: AiBenefitRepository,
    private val storyCardRepository: StoryCardRepository,
    private val analyticsRepository: AnalyticsRepository,
    private val storyCardRenderer: StoryCardRenderer,
    private val fileStorageManager: FileStorageManager,
    private val networkMonitor: NetworkMonitor,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(BenefitUiState())
    val uiState: StateFlow<BenefitUiState> = _uiState.asStateFlow()
    private var generationJob: Job? = null

    init {
        viewModelScope.launch {
            networkMonitor.isConnected.collect { connected ->
                _uiState.update { it.copy(isOffline = !connected) }
            }
        }
    }

    fun loadProduct(productId: Long) {
        viewModelScope.launch {
            val product = productRepository.getProductByIdOnce(productId)
            val artisan = artisanRepository.getArtisanOnce()
            _uiState.update { it.copy(product = product, artisan = artisan) }
        }
    }

    fun generateBenefit() {
        val product = _uiState.value.product ?: return
        generationJob?.cancel()
        generationJob = viewModelScope.launch {
            _uiState.update { it.copy(isGenerating = true, error = null) }
            try {
                val lang = preferencesManager.language.first()
                val result = aiBenefitRepository.generateBenefit(
                    productName = product.name,
                    category = product.category.name,
                    description = product.description,
                    language = lang
                )
                _uiState.update { it.copy(benefitResult = result, isGenerating = false) }
                analyticsRepository.trackEvent(AnalyticsEvent(eventType = EventType.BENEFIT_GENERATED, productId = product.id))
            } catch (e: Exception) {
                val fallback = aiBenefitRepository.getFallbackBenefit(product.category.name, "en")
                _uiState.update { it.copy(benefitResult = fallback, isGenerating = false, error = "Used offline benefit: ${e.message}") }
            }
        }
    }

    fun cancelGeneration() { generationJob?.cancel(); _uiState.update { it.copy(isGenerating = false) } }

    fun createStoryCard() {
        val state = _uiState.value
        val product = state.product ?: return
        val artisan = state.artisan ?: return
        val benefit = state.benefitResult ?: return

        viewModelScope.launch {
            _uiState.update { it.copy(isCreatingCard = true) }
            try {
                val bitmap = storyCardRenderer.renderCard(
                    productImagePath = product.imagePath,
                    benefitText = benefit.benefitTextEnglish,
                    artisanName = artisan.name,
                    artisanPhone = artisan.phoneNumber
                )
                val cardPath = fileStorageManager.saveCardImage(bitmap)
                bitmap.recycle()

                val card = StoryCard(
                    productId = product.id,
                    benefitText = benefit.benefitTextEnglish,
                    benefitTextKannada = benefit.benefitTextKannada,
                    artisanName = artisan.name,
                    artisanPhone = artisan.phoneNumber,
                    cardImagePath = cardPath
                )
                val cardId = storyCardRepository.saveCard(card)
                analyticsRepository.trackEvent(AnalyticsEvent(eventType = EventType.CARD_GENERATED, productId = product.id))
                _uiState.update { it.copy(isCreatingCard = false, generatedCardId = cardId) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isCreatingCard = false, error = "Failed to create card: ${e.message}") }
            }
        }
    }

    fun clearError() { _uiState.update { it.copy(error = null) } }
}
