package com.example.whisperkey

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * MainActivity: The "Setup" screen for WhisperKey.
 * 
 * WHY:
 * 1. Services (Keyboards) cannot show permission dialogs.
 * 2. We use this Activity to ask the user for "RECORD_AUDIO" permission once.
 */
class MainActivity : AppCompatActivity() {

    private val RECORD_AUDIO_REQUEST_CODE = 101
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 50, 50, 50)
        }

        statusTextView = TextView(this).apply {
            textSize = 24f
        }
        layout.addView(statusTextView)

        val permissionButton = Button(this).apply {
            text = "Grant Microphone Permission"
            setOnClickListener {
                checkAndRequestPermission()
            }
        }
        layout.addView(permissionButton)

        setContentView(layout)
        
        updateStatus()
    }

    private fun checkAndRequestPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) 
            != PackageManager.PERMISSION_GRANTED) {
            
            ActivityCompat.requestPermissions(
                this, 
                arrayOf(Manifest.permission.RECORD_AUDIO), 
                RECORD_AUDIO_REQUEST_CODE
            )
        }
    }

    private fun updateStatus() {
        val isGranted = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        statusTextView.text = if (isGranted) "Permission: GRANTED ✅" else "Permission: REQUIRED ❌"
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == RECORD_AUDIO_REQUEST_CODE) {
            updateStatus()
        }
    }
}
