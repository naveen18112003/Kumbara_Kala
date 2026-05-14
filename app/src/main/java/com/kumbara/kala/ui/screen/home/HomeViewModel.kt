package com.kumbara.kala.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.domain.model.Artisan
import com.kumbara.kala.domain.model.Product
import com.kumbara.kala.domain.repository.ArtisanRepository
import com.kumbara.kala.domain.repository.ProductRepository
import com.kumbara.kala.domain.repository.StoryCardRepository
import com.kumbara.kala.domain.repository.AnalyticsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val artisan: Artisan? = null,
    val recentProducts: List<Product> = emptyList(),
    val productCount: Int = 0,
    val cardCount: Int = 0,
    val cardsShared: Int = 0,
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val artisanRepository: ArtisanRepository,
    private val productRepository: ProductRepository,
    private val storyCardRepository: StoryCardRepository,
    private val analyticsRepository: AnalyticsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { loadDashboard() }

    private fun loadDashboard() {
        viewModelScope.launch {
            artisanRepository.getArtisan().collect { artisan ->
                _uiState.update { it.copy(artisan = artisan) }
            }
        }
        viewModelScope.launch {
            productRepository.getAllProducts().collect { products ->
                _uiState.update { it.copy(recentProducts = products.take(4), productCount = products.size, isLoading = false) }
            }
        }
        viewModelScope.launch {
            storyCardRepository.getCardCount().collect { count ->
                _uiState.update { it.copy(cardCount = count) }
            }
        }
        viewModelScope.launch {
            analyticsRepository.getCardsSharedCount().collect { count ->
                _uiState.update { it.copy(cardsShared = count) }
            }
        }
    }
}
