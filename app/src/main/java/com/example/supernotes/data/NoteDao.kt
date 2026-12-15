package com.example.supernotes.data
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface NoteDao {
    @Delete
    suspend fun deleteNote(note: Note)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes(): Flow<List<Note>>
    @Query("SELECT * FROM notes WHERE title LIKE '%'| :searchQuery | '%' ORDER BY id DESC")
    fun searchNote(searchQuery: String) : Flow<List<Note>>
}