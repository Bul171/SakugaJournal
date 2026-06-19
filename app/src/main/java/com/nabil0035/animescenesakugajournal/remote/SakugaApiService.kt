package com.nabil0035.animescenesakugajournal.remote

import com.nabil0035.animescenesakugajournal.model.SakugaEntry
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.*

interface SakugaApiService {
    @GET("sakuga.php")
    suspend fun getEntries(@Header("Authorization") email: String): List<SakugaEntry>

    @Multipart
    @POST("sakuga.php")
    suspend fun addEntry(
        @Header("Authorization") email: String,
        @Part("judul") judul: RequestBody,
        @Part("komentar") komentar: RequestBody,
        @Part image: MultipartBody.Part
    ): okhttp3.ResponseBody

    @DELETE("sakuga.php")
    suspend fun deleteEntry(
        @Header("Authorization") email: String,
        @Query("id") id: Int
    ): okhttp3.ResponseBody
}