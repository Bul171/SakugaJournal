package com.nabil0035.animescenesakugajournal.repository

import com.nabil0035.animescenesakugajournal.local.SakugaDao
import com.nabil0035.animescenesakugajournal.model.SakugaEntry
import com.nabil0035.animescenesakugajournal.remote.SakugaApiService
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody
import okhttp3.RequestBody

class SakugaRepository(
    private val dao: SakugaDao,
    private val api: SakugaApiService
) {
    val allEntries: Flow<List<SakugaEntry>> = dao.getAllEntries()

    suspend fun refreshData(email: String) {
        try {
            val remoteData = api.getEntries(email)
            dao.clearAll()
            dao.insertAll(remoteData)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun addEntry(email: String, judul: RequestBody, komentar: RequestBody, image: MultipartBody.Part) {
        api.addEntry(email, judul, komentar, image)
        refreshData(email)
    }

    suspend fun deleteEntry(email: String, id: Int) {
        api.deleteEntry(email, id)
        dao.deleteById(id)
    }
}