package com.example.supernotes.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.internal.synchronized

@Database(entities = [Note::class], version = 1 , exportSchema = false)
// we use abstract class because this class inheritance from room database so you can not creat an object from it
abstract class NoteDatabase : RoomDatabase(){
    abstract fun noteDao(): NoteDao // we don't want to implemnet ourself we want room do it for us
    companion object {
        @Volatile
        private var INSTANCE: NoteDatabase? = null

        fun getDataBase(context: Context): NoteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "super_notes_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }

    }
