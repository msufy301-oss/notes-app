package com.example.notesapp.data.local

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase


@Database(
    entities = [NoteEntity::class], version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): NoteDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext, AppDatabase::class.java, "notes.db"
                )
                    .build()
                    .also { INSTANCE = it }
            }

        }


    }


}