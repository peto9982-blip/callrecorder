package com.example.callrecorder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat

class CallReceiver : BroadcastReceiver() {

    companion object {
        private var wasRinging = false
        private var isRecordingStarted = false
    }

    override fun onReceive(context: Context, intent: Intent) {
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) ?: return
        val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                wasRinging = true
            }

            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                if (!isRecordingStarted) {
                    isRecordingStarted = true
                    val serviceIntent = Intent(context, RecordingService::class.java).apply {
                        action = RecordingService.ACTION_START
                        putExtra(RecordingService.EXTRA_NUMBER, incomingNumber ?: "neznáme číslo")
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
                wasRinging = false
            }
        }
    }
}
