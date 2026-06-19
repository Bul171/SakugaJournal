package com.nabil0035.animescenesakugajournal.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Entity(tableName = "sakuga_entries")
@JsonClass(generateAdapter = true)
data class SakugaEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val judul: String,
    val komentar: String,
    @Json(name = "image_path")
    val imagePath: String
)