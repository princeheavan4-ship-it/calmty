package com.example.ui.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.Medication

class MedicationAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val medId = intent.getIntExtra("med_id", 0)
        val medName = intent.getStringExtra("med_name") ?: "Medication"
        val medDosage = intent.getStringExtra("med_dosage") ?: ""
        val medTime = intent.getStringExtra("med_time") ?: ""

        // Show push notification
        NotificationHelper.showMedicationNotification(context, medId, medName, medDosage)

        // Reschedule alarm for the next day to keep the schedule active
        if (medTime.isNotEmpty()) {
            val mockMedication = Medication(
                id = medId,
                name = medName,
                dosage = medDosage,
                time = medTime
            )
            NotificationHelper.scheduleMedicationAlarm(context, mockMedication)
        }
    }
}
