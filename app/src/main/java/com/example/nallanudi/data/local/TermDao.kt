package com.example.nallanudi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.nallanudi.data.model.Term
import kotlinx.coroutines.flow.Flow

@Dao
interface TermDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(terms: List<Term>)

    @Query("SELECT * FROM terms ORDER BY englishWord ASC")
    fun getAllTerms(): Flow<List<Term>>

    @Query("SELECT * FROM terms WHERE englishWord LIKE '%' || :query || '%' OR kannadaMeaning LIKE '%' || :query || '%'")
    fun searchTerms(query: String): Flow<List<Term>>
}
