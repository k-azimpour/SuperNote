package com.example.supernotes.ViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import androidx.room.util.query
import com.example.supernotes.data.Note
import com.example.supernotes.repository.NoteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
@OptIn(ExperimentalCoroutinesApi::class
)
class NoteViewModel(private val repository: NoteRepository): ViewModel() {
   private val _searchQuery = MutableStateFlow("")
           val notes: StateFlow<List<Note>> = _searchQuery
               .flatMapLatest { query ->
                   if(query.isEmpty()){
                       repository.allNotes
                   } else{
                       repository.searchNote(query)
                   }

               }
               .stateIn(
                   scope = viewModelScope,
                   started = SharingStarted.WhileSubscribed(5000),
                   initialValue = emptyList()
               )
    fun updateSearchQuery(query: String){
        _searchQuery.value = query
    }
    fun addNote(title: String , content: String){
        viewModelScope.launch {
            repository.insertNote(Note(title= title , content = content))
        }
    }
    fun deleteNote(note: Note){
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}