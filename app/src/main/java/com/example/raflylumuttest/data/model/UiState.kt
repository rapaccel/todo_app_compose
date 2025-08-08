package com.example.raflylumuttest.data.model

sealed class UiState<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data: T) : UiState<T>(data)
    object Loading : UiState<Nothing>()
    class Error<T>(message: String, data: T? = null) : UiState<T>(data, message)
}