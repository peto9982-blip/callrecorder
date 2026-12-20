package com.example.callrecorder

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.io.File

class MainActivity : AppCompatActivity() {

    private val requiredPermissions = mutableListOf(
        Manifest.permission.RECORD_AUDIO,
        Manifest.permission.READ_PHONE_STATE,
        Manifest.permission.READ_CALL_LOG,
        Manifest.permission.PROCESS_OUTGOING_CALLS
    ).apply {
        if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.POST_NOTIFICATIONS)
    }

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            updateStatusText()
        }

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)

        findViewById<Button>(R.id.btnGrantPermissions).setOnClickListener {
            permissionLauncher.launch(requiredPermissions.toTypedArray())
        }

        findViewById<Button>(R.id.btnOpenRecordings).setOnClickListener {
            openRecordingsFolder()
        }

        findViewById<Button>(R.id.btnBatterySettings).setOnClickListener {
            val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.fromParts("package", packageName, null)
            }
            startActivity(intent)
        }

        updateStatusText()
    }

    override fun onResume() {
        super.onResume()
        updateStatusText()
    }

    private fun allPermissionsGranted() = requiredPermissions.all {
        ContextCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED
    }

    private fun updateStatusText() {
        statusText.text = if (allPermissionsGranted()) {
            "✅ Všetky povolenia udelené.\n\nAppka teraz automaticky nahráva hovory " +
                "na pozadí. Nezabudnite v nastaveniach telefónu povoliť Autostart " +
                "a vypnúť obmedzenia batérie, inak HyperOS appku počas hovoru uspí."
        } else {
            "⚠️ Appka ešte nemá potrebné povolenia.\nStlačte tlačidlo nižšie a povoľte ich."
        }
    }

    private fun openRecordingsFolder() {
        val dir = File(getExternalFilesDir(null), "CallRecordings")
        statusText.text = if (dir.exists()) {
            "Nahrávky sú uložené tu:\n${dir.absolutePath}\n\n" +
                "Počet súborov: ${dir.listFiles()?.size ?: 0}"
        } else {
            "Zatiaľ žiadne nahrávky. Priečinok sa vytvorí po prvom hovore:\n${dir.absolutePath}"
        }
    }
}
