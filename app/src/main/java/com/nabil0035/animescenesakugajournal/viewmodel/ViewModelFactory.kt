package com.nabil0035.animescenesakugajournal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nabil0035.animescenesakugajournal.repository.SakugaRepository
import com.nabil0035.animescenesakugajournal.viewmodel.MainViewModel

class ViewModelFactory(private val repository: SakugaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}