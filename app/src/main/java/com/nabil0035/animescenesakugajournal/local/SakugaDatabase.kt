package com.nabil0035.animescenesakugajournal.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nabil0035.animescenesakugajournal.model.SakugaEntry
import com.nabil0035.animescenesakugajournal.local.SakugaDao

@Database(entities = [SakugaEntry::class], version = 1, exportSchema = false)
abstract class SakugaDatabase : RoomDatabase() {
    abstract fun sakugaDao(): SakugaDao

    companion object {
        @Volatile
        private var INSTANCE: SakugaDatabase? = null

        fun getDatabase(context: Context): SakugaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SakugaDatabase::class.java,
                    "sakuga_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}