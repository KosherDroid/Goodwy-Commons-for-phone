package com.goodwy.commons.interfaces

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.goodwy.commons.models.AiNumber

@Dao
interface AiNumberDao {
    @Query("SELECT * FROM ai_numbers")
    fun getAll(): List<AiNumber>

    @Query("SELECT normalizedNumber FROM ai_numbers")
    fun getAllNormalizedNumbers(): List<String>

    @Query("SELECT * FROM ai_numbers WHERE normalizedNumber = :normalizedNumber LIMIT 1")
    fun findByNormalizedNumber(normalizedNumber: String): AiNumber?

    @Query("SELECT * FROM ai_numbers WHERE normalizedNumber = :normalizedNumber LIMIT 1")
    fun findByNumber(normalizedNumber: String): AiNumber?

    @Query("SELECT COUNT(*) FROM ai_numbers")
    fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertOrUpdate(aiNumber: AiNumber): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertOrUpdateAll(numbers: List<AiNumber>)

    @Query("DELETE FROM ai_numbers")
    fun clearAll()

    @Transaction
    fun replaceAll(numbers: List<AiNumber>) {
        clearAll()
        insertOrUpdateAll(numbers)
    }
}
