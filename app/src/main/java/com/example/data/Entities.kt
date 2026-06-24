package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medications")
data class Medication(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val dosage: String,
    val time: String, // e.g. "08:00"
    val lastTakenTimestamp: Long = 0L, // Milliseconds of the last time this was marked taken
    val isEnabled: Boolean = true
)

@Entity(tableName = "symptom_logs")
data class SymptomLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val anxiety: Int, // 0 to 10 scale
    val hallucinations: Int, // 0 to 10 scale
    val sleepQuality: Int, // 0 to 10 scale
    val notes: String = ""
)

@Entity(tableName = "caregiver_contacts")
data class CaregiverContact(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val relation: String, // e.g., "Psychiatrist", "Guardian", "Sibling"
    val phoneNumber: String,
    val notes: String = "",
    val isEmergency: Boolean = false
)
