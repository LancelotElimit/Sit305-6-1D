package com.sit305.myapplication3.data.model

sealed interface AiState<out T> {
    data object Idle : AiState<Nothing>
    data object Loading : AiState<Nothing>
    data class Success<T>(val prompt: String, val response: T) : AiState<T>
    data class Error(val prompt: String, val message: String) : AiState<Nothing>
}
