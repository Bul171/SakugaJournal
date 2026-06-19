package com.nabil0035.animescenesakugajournal.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nabil0035.animescenesakugajournal.model.SakugaEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface SakugaDao {
    @Query("SELECT * FROM sakuga_entries ORDER BY id DESC")
    fun getAllEntries(): Flow<List<SakugaEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<SakugaEntry>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: SakugaEntry)

    @Query("DELETE FROM sakuga_entries WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM sakuga_entries")
    suspend fun clearAll()
}