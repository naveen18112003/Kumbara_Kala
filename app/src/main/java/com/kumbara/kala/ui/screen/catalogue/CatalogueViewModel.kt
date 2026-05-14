package com.kumbara.kala.ui.screen.catalogue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kumbara.kala.domain.model.Product
import com.kumbara.kala.domain.model.ProductCategory
import com.kumbara.kala.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CatalogueUiState(
    val products: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: ProductCategory? = null,
    val sortBy: String = "date",
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class CatalogueViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogueUiState())
    val uiState: StateFlow<CatalogueUiState> = _uiState.asStateFlow()

    init { loadProducts() }

    private fun loadProducts() {
        viewModelScope.launch {
            productRepository.getAllProducts().collect { products ->
                _uiState.update { state ->
                    state.copy(products = products, filteredProducts = filterProducts(products, state.searchQuery, state.selectedCategory), isLoading = false)
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(searchQuery = query, filteredProducts = filterProducts(state.products, query, state.selectedCategory))
        }
    }

    fun selectCategory(category: ProductCategory?) {
        _uiState.update { state ->
            state.copy(selectedCategory = category, filteredProducts = filterProducts(state.products, state.searchQuery, category))
        }
    }

    fun deleteProduct(id: Long) {
        viewModelScope.launch {
            try { productRepository.deleteProduct(id) } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to delete product") }
            }
        }
    }

    fun clearError() { _uiState.update { it.copy(error = null) } }

    private fun filterProducts(products: List<Product>, query: String, category: ProductCategory?): List<Product> {
        return products.filter { product ->
            val matchesQuery = query.isBlank() || product.name.contains(query, ignoreCase = true) || product.description.contains(query, ignoreCase = true)
            val matchesCategory = category == null || product.category == category
            matchesQuery && matchesCategory
        }
    }
}
