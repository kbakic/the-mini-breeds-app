package com.example.themini_breedsapp.ui.list

sealed class BreedsUiState {
    object Loading : BreedsUiState()
    data class Success(val breeds: List<String>) : BreedsUiState()
    data class Error(val message: String) : BreedsUiState()
}