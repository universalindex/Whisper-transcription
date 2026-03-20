package com.example.whisperkey

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

/**
 * MainActivity: The "Setup" screen for WhisperKey.
 * 
 * WHY:
 * 1. Logic vs UI: We now use activity_main.xml to define the "Face" (UI).
 * 2. This Kotlin file handles the "Brain" (Logic).
 */
class MainActivity : AppCompatActivity() {

    private val RECORD_AUDIO_REQUEST_CODE = 101
    
    // We'll use these to interact with the UI elements defined in XML
    private lateinit var statusText: TextView
    private lateinit var permissionButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // This is the "Magic Connection": It loads the XML layout
        setContentView(R.layout.activity_main)

        // Find the views by their ID (defined in activity_main.xml)
        statusText = findViewById(R.id.statusText)
        permissionButton = findViewById(R.id.permissionButton)

        permissionButton.setOnClickListener {
            checkAndRequestPermission()
        }
        
        updateStatusUI()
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

    private fun updateStatusUI() {
        val isGranted = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        
        if (isGranted) {
            statusText.text = "Permission: GRANTED ✅"
            permissionButton.isEnabled = false
            permissionButton.text = "Permission already granted!"
        } else {
            statusText.text = "Permission: REQUIRED ❌"
            permissionButton.isEnabled = true
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == RECORD_AUDIO_REQUEST_CODE) {
            updateStatusUI()
        }
    }
}
