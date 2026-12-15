package com.example.supernotes.repository
import androidx.room.util.query
import com.example.supernotes.data.Note
import com.example.supernotes.data.NoteDao
import kotlinx.coroutines.flow.Flow
class NoteRepository(private val noteDao: NoteDao) {
    val allNotes : Flow<List<Note>> = noteDao.getAllNotes()
// we need repository because any changes we made , we can do it once(if we did not have repository we had to change functions in every were)
    suspend fun deleteNote(note: Note){
        noteDao.deleteNote(note)
    }
    suspend fun insertNote(note: Note){
        noteDao.insertNote(note)
    }
    fun searchNote(query: String) : Flow<List<Note>> {
        return noteDao.searchNote(query)
    }
}