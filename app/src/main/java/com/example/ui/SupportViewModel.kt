package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CaregiverContact
import com.example.data.Medication
import com.example.data.SymptomLog
import com.example.data.SupportRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import android.content.Context
import com.example.ui.notifications.NotificationHelper

class SupportViewModel(private val repository: SupportRepository) : ViewModel() {

    // Medications Flow
    val medicationsState: StateFlow<List<Medication>> = repository.allMedications
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Symptom Logs Flow
    val symptomLogsState: StateFlow<List<SymptomLog>> = repository.allLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Contacts Flow
    val contactsState: StateFlow<List<CaregiverContact>> = repository.allContacts
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Medication Actions
    fun addMedication(context: Context, name: String, dosage: String, time: String) {
        viewModelScope.launch {
            val med = Medication(
                name = name.trim(),
                dosage = dosage.trim(),
                time = time.trim(),
                isEnabled = true
            )
            val insertedId = repository.insertMedication(med)
            val scheduledMed = med.copy(id = insertedId.toInt())
            NotificationHelper.scheduleMedicationAlarm(context.applicationContext, scheduledMed)
        }
    }

    fun markMedicationTaken(medication: Medication) {
        viewModelScope.launch {
            repository.updateMedication(
                medication.copy(lastTakenTimestamp = System.currentTimeMillis())
            )
        }
    }

    fun toggleMedicationActive(context: Context, medication: Medication, isEnabled: Boolean) {
        viewModelScope.launch {
            val updatedMed = medication.copy(isEnabled = isEnabled)
            repository.updateMedication(updatedMed)
            if (isEnabled) {
                NotificationHelper.scheduleMedicationAlarm(context.applicationContext, updatedMed)
            } else {
                NotificationHelper.cancelMedicationAlarm(context.applicationContext, updatedMed.id)
            }
        }
    }

    fun deleteMedication(context: Context, id: Int) {
        viewModelScope.launch {
            repository.deleteMedicationById(id)
            NotificationHelper.cancelMedicationAlarm(context.applicationContext, id)
        }
    }

    // Symptom Log Actions
    fun addSymptomLog(anxiety: Int, hallucinations: Int, sleepQuality: Int, notes: String) {
        viewModelScope.launch {
            repository.insertLog(
                SymptomLog(
                    anxiety = anxiety,
                    hallucinations = hallucinations,
                    sleepQuality = sleepQuality,
                    notes = notes.trim()
                )
            )
        }
    }

    fun deleteSymptomLog(id: Int) {
        viewModelScope.launch {
            repository.deleteLogById(id)
        }
    }

    // Contact Actions
    fun addContact(name: String, relation: String, phone: String, notes: String, isEmergency: Boolean) {
        viewModelScope.launch {
            repository.insertContact(
                CaregiverContact(
                    name = name.trim(),
                    relation = relation.trim(),
                    phoneNumber = phone.trim(),
                    notes = notes.trim(),
                    isEmergency = isEmergency
                )
            )
        }
    }

    fun deleteContact(id: Int) {
        viewModelScope.launch {
            repository.deleteContactById(id)
        }
    }
}

class SupportViewModelFactory(private val repository: SupportRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SupportViewModel::class.java)) {
            return SupportViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
