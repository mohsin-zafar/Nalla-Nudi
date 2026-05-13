package com.example.nallanudi.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "terms")
data class Term(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val englishWord: String,
    val kannadaMeaning: String,
    val explanation: String,
    val kannadaExplanation: String,
    val subject: String
)
