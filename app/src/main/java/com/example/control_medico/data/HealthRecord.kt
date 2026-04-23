package com.example.control_medico.data

//import androidx.room.Entity
//import androidx.room.PrimaryKey
import androidx.room.Entity
import androidx.room.PrimaryKey
//import androidx.room3.Entity
//import androidx.room3.PrimaryKey
import java.util.Date

@Entity(tableName = "health_records")
data class HealthRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fullName: String,
    val age: Int,
    val weight: Double,
    val height: Double,
    val bloodPressure: String,
    val comment: String,
    val bmi: Double,
    val recordDate: Date
)