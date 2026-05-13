package com.example.nallanudi.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "saved_words",
    foreignKeys = [
        ForeignKey(
            entity = Term::class,
            parentColumns = ["id"],
            childColumns = ["termId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["termId"], unique = true)]
)
data class SavedWord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val termId: Int,
    val dateSaved: Long = System.currentTimeMillis()
)
