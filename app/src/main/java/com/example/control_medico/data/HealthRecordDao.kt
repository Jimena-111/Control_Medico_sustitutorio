package com.example.control_medico.data

//import androidx.room.*
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
//import androidx.room3.Dao
//import androidx.room3.Delete
//import androidx.room3.Insert
//import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthRecordDao {
    @Insert
    suspend fun insert(record: HealthRecord)

    @Query("SELECT * FROM health_records ORDER BY recordDate DESC")
    fun getAllRecords(): Flow<List<HealthRecord>>

    @Query("SELECT * FROM health_records WHERE id = :id")
    suspend fun getRecordById(id: Int): HealthRecord?

    @Delete
    suspend fun delete(record: HealthRecord)
}