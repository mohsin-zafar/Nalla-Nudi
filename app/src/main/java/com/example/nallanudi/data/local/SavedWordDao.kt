package com.example.nallanudi.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.nallanudi.data.model.SavedWord
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedWordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(savedWord: SavedWord)

    @Query("DELETE FROM saved_words WHERE termId = :termId")
    suspend fun deleteByTermId(termId: Int)

    @Query("SELECT * FROM saved_words ORDER BY dateSaved DESC")
    fun getAllSaved(): Flow<List<SavedWord>>
    
    @Query("SELECT EXISTS(SELECT 1 FROM saved_words WHERE termId = :termId)")
    fun isSaved(termId: Int): Flow<Boolean>
}
