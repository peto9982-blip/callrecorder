package com.example.callrecorder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat

class CallReceiver : BroadcastReceiver() {

    companion object {
        private var isRecordingStarted = false

        private fun detectSimSlot(intent: Intent): String {
            val candidateKeys = listOf(
                "slot", "simSlot", "slot_id", "simId", "sim_id",
                "subscription", "subscription_id", "android.telephony.extra.SLOT_INDEX"
            )
            for (key in candidateKeys) {
                val value = intent.extras?.get(key)
                if (value != null) {
                    val slotIndex = value.toString().toIntOrNull()
                    if (slotIndex != null) {
                        return "SIM${slotIndex + 1}"
                    }
                }
            }
            return "SIM?"
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) ?: return
        val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

        when (state) {
            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                if (!isRecordingStarted) {
                    if (!PrefsHelper.shouldRecord(context, incomingNumber)) {
                        return
                    }
                    isRecordingStarted = true
                    val simSlot = detectSimSlot(intent)
                    val serviceIntent = Intent(context, RecordingService::class.java).apply {
                        action = RecordingService.ACTION_START
                        putExtra(RecordingService.EXTRA_NUMBER, incomingNumber ?: "neznáme číslo")
                        putExtra(RecordingService.EXTRA_SIM_SLOT, simSlot)
                    }
                    ContextCompat.startForegroundService(context, serviceIntent)
                }
            }

            TelephonyManager.EXTRA_STATE_IDLE -> {
                if (isRecordingStarted) {
                    isRecordingStarted = false
                    val serviceIntent = Intent(context, RecordingService::class.java).apply {
                        action = RecordingService.ACTION_STOP
                    }
                    context.startService(serviceIntent)
                }
            }
        }
    }
}
