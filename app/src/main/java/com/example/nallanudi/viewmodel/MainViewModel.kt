package com.example.nallanudi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.nallanudi.data.model.SavedWord
import com.example.nallanudi.data.model.Term
import com.example.nallanudi.data.repository.TermRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(private val repository: TermRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val termList: StateFlow<List<Term>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.getAllTerms()
            } else {
                repository.searchTerms(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val savedWords: StateFlow<List<SavedWord>> = repository.getAllSavedWords()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun toggleSaveTerm(termId: Int, isCurrentlySaved: Boolean) {
        viewModelScope.launch {
            if (isCurrentlySaved) {
                repository.removeSavedWord(termId)
            } else {
                repository.saveWord(termId)
            }
        }
    }
    
    fun isSaved(termId: Int): Flow<Boolean> = repository.isSaved(termId)

    class Factory(private val repository: TermRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return MainViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
