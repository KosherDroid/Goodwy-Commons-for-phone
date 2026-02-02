package com.goodwy.commons.models

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ai_numbers",
    indices = [Index(value = ["normalizedNumber"], unique = true)]
)
data class AiNumber(
    @PrimaryKey(autoGenerate = true)
    val id: Long? = null,
    val number: String,
    val normalizedNumber: String,
    val description: String,
    val addedAt: Long = System.currentTimeMillis()
)

// For JSON parsing
@kotlinx.serialization.Serializable
data class AiNumbersResponse(
    val version: String,
    val last_updated: String,
    val numbers: List<RemoteAiNumber>,
    val patterns: List<String> = emptyList()
)

@kotlinx.serialization.Serializable
data class RemoteAiNumber(
    val number: String,
    val description: String
)
