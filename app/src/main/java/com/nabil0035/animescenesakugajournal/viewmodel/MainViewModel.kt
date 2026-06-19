package com.nabil0035.animescenesakugajournal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nabil0035.animescenesakugajournal.model.OpStatus
import com.nabil0035.animescenesakugajournal.model.SakugaEntry
import com.nabil0035.animescenesakugajournal.repository.SakugaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody

class MainViewModel(private val repository: SakugaRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<OpStatus<List<SakugaEntry>>>(OpStatus.Loading)
    val uiState: StateFlow<OpStatus<List<SakugaEntry>>> = _uiState

    fun loadData(email: String) {
        viewModelScope.launch {
            _uiState.value = OpStatus.Loading
            try {
                repository.refreshData(email)
                repository.allEntries.collect {
                    _uiState.value = OpStatus.Success(it)
                }
            } catch (e: Exception) {
                _uiState.value = OpStatus.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun addEntry(email: String, judul: RequestBody, komentar: RequestBody, image: MultipartBody.Part) {
        viewModelScope.launch {
            try {
                repository.addEntry(email, judul, komentar, image)
            } catch (e: Exception) {
                _uiState.value = OpStatus.Error("Gagal Upload")
            }
        }
    }

    fun deleteEntry(email: String, id: Int) {
        viewModelScope.launch {
            repository.deleteEntry(email, id)
        }
    }
}