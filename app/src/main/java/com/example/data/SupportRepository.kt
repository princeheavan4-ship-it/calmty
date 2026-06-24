package com.example.data

import kotlinx.coroutines.flow.Flow

class SupportRepository(private val database: AppDatabase) {
    private val medicationDao = database.medicationDao()
    private val symptomLogDao = database.symptomLogDao()
    private val caregiverContactDao = database.caregiverContactDao()

    // Medications
    val allMedications: Flow<List<Medication>> = medicationDao.getAllMedications()

    suspend fun insertMedication(medication: Medication): Long {
        return medicationDao.insertMedication(medication)
    }

    suspend fun updateMedication(medication: Medication) {
        medicationDao.updateMedication(medication)
    }

    suspend fun deleteMedication(medication: Medication) {
        medicationDao.deleteMedication(medication)
    }

    suspend fun deleteMedicationById(id: Int) {
        medicationDao.deleteMedicationById(id)
    }

    // Symptom Logs
    val allLogs: Flow<List<SymptomLog>> = symptomLogDao.getAllLogs()

    suspend fun insertLog(log: SymptomLog) {
        symptomLogDao.insertLog(log)
    }

    suspend fun deleteLogById(id: Int) {
        symptomLogDao.deleteLogById(id)
    }

    // Caregiver Contacts
    val allContacts: Flow<List<CaregiverContact>> = caregiverContactDao.getAllContacts()

    suspend fun insertContact(contact: CaregiverContact) {
        caregiverContactDao.insertContact(contact)
    }

    suspend fun updateContact(contact: CaregiverContact) {
        caregiverContactDao.updateContact(contact)
    }

    suspend fun deleteContactById(id: Int) {
        caregiverContactDao.deleteContactById(id)
    }
}
