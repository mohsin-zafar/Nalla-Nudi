package com.example.nallanudi.data.repository

import com.example.nallanudi.data.local.SavedWordDao
import com.example.nallanudi.data.local.TermDao
import com.example.nallanudi.data.model.SavedWord
import com.example.nallanudi.data.model.Term
import kotlinx.coroutines.flow.Flow

class TermRepository(
    private val termDao: TermDao,
    private val savedWordDao: SavedWordDao
) {
    fun getAllTerms(): Flow<List<Term>> = termDao.getAllTerms()

    fun searchTerms(query: String): Flow<List<Term>> = termDao.searchTerms(query)

    suspend fun saveWord(termId: Int) {
        savedWordDao.insert(SavedWord(termId = termId))
    }

    suspend fun removeSavedWord(termId: Int) {
        savedWordDao.deleteByTermId(termId)
    }

    fun getAllSavedWords(): Flow<List<SavedWord>> = savedWordDao.getAllSaved()
    
    fun isSaved(termId: Int): Flow<Boolean> = savedWordDao.isSaved(termId)
}
