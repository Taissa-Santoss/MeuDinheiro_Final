package com.exemplo.meudinheiro.models

sealed class SuspendState<out SuccessDataType> {

    data class Success<out T>(val data: T) : SuspendState<T>()

    data class Error(val message: String) : SuspendState<Nothing>()

    data object Loading : SuspendState<Nothing>()
}
