package com.nabil0035.animescenesakugajournal.model

sealed class OpStatus<out T> {
    object Loading : OpStatus<Nothing>()
    data class Success<out T>(val data: T) : OpStatus<T>()
    data class Error(val message: String) : OpStatus<Nothing>()
}