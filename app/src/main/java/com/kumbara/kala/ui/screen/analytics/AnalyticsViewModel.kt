package com.kumbara.kala.ui.screen.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.domain.repository.AnalyticsRepository
import com.kumbara.kala.domain.repository.ProductRepository
import com.kumbara.kala.domain.repository.StoryCardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AnalyticsUiState(
    val cardsGenerated: Int = 0,
    val cardsShared: Int = 0,
    val totalProducts: Int = 0,
    val totalCards: Int = 0,
    val isLoading: Boolean = true
)

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val analyticsRepository: AnalyticsRepository,
    private val productRepository: ProductRepository,
    private val storyCardRepository: StoryCardRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(AnalyticsUiState())
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch { analyticsRepository.getCardsGeneratedCount().collect { c -> _uiState.update { it.copy(cardsGenerated = c) } } }
        viewModelScope.launch { analyticsRepository.getCardsSharedCount().collect { c -> _uiState.update { it.copy(cardsShared = c) } } }
        viewModelScope.launch { productRepository.getProductCount().collect { c -> _uiState.update { it.copy(totalProducts = c) } } }
        viewModelScope.launch { storyCardRepository.getCardCount().collect { c -> _uiState.update { it.copy(totalCards = c, isLoading = false) } } }
    }
}
