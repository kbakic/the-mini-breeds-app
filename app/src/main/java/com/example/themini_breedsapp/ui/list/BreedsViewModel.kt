package com.example.themini_breedsapp.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.themini_breedsapp.data.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BreedsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<BreedsUiState>(BreedsUiState.Loading)
    val uiState: StateFlow<BreedsUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: StateFlow<Set<String>> = _favorites.asStateFlow()


    init {
        loadBreeds();
    }

    fun loadBreeds() {
        viewModelScope.launch {
            _uiState.value = BreedsUiState.Loading
            try {
                val response = RetrofitInstance.api.getAllBreeds()
                val breedNames = response.message.keys.toList().sorted()
                _uiState.value = BreedsUiState.Success(breedNames)
            }
            catch (e: Exception) {
                _uiState.value = BreedsUiState.Error(e.message ?: "Unknown exception")
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun getFilteredBreeds(state: BreedsUiState, query: String): List<String> {
        if (state !is BreedsUiState.Success) return emptyList()
        if (query.isBlank()) return state.breeds
        return state.breeds.filter { it.contains(query, ignoreCase = true) }
    }

    fun toggleFavorite(breedName: String) {
        val current = _favorites.value
        _favorites.value = if (current.contains(breedName)) {
            current - breedName
        }
        else {
            current + breedName
        }
    }

    fun isFavorite(breedName: String): Boolean {
        return _favorites.value.contains(breedName);
    }
}