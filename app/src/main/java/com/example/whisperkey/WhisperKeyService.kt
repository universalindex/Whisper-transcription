package com.example.whisperkey

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.FrameLayout
import android.view.ViewGroup
import com.example.whisperkey.audio.AudioRecorder

/**
 * WhisperKey Service: The Orchestrator
 */
class WhisperKeyService : InputMethodService() {

    private lateinit var audioRecorder: AudioRecorder
    private var isRecording = false
    
    private var keyboardView: View? = null // Made keyboardView a member variable
    private var micButton: ImageButton? = null
    private var loader: ProgressBar? = null
    private var statusText: TextView? = null // This refers to R.id.keyboardStatus

    override fun onCreate() {
        super.onCreate()
        audioRecorder = AudioRecorder()
    }

    override fun onCreateInputView(): View {
        // 1. Inflate our custom XML (The "Inner Doll")
        val inflatedView = layoutInflater.inflate(R.layout.keyboard_layout, null)
        keyboardView = inflatedView // Assign to member variable
        
        // 2. Fetch our desired height from dimens.xml (400dp)
        val desiredHeight = resources.getDimensionPixelSize(R.dimen.keyboard_height)
        
        // 3. THE FIX: Force the view to be AT LEAST this tall. 
        // This makes the view push outward, forcing the hidden OS containers to expand to fit it.
        keyboardView?.minimumHeight = desiredHeight

        // 4. We still apply LayoutParams so the view knows to fill the width of the screen.
        // The Keyboard framework uses a FrameLayout internally, so we use FrameLayout.LayoutParams.
        keyboardView?.layoutParams = FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            desiredHeight
        )

        micButton = keyboardView?.findViewById(R.id.micButton)
        loader = keyboardView?.findViewById(R.id.processingLoader)
        statusText = keyboardView?.findViewById(R.id.keyboardStatus)

        // WHY: Set the top TextView (statusText) to "WhisperKey" once here.
        // Since we're removing subsequent updates, this will make it static.
        statusText?.text = "WhisperKey"

        micButton?.setOnClickListener {
            if (isRecording) stopRecording() else startRecording()
        }

        return keyboardView!! // Return the inflated view
    }

    /**
     * By returning false, we prevent the keyboard from extracting the whole screen in landscape mode.
     */
    override fun onEvaluateFullscreenMode(): Boolean = false

    private fun startRecording() {
        isRecording = true
        val currentStatusMessage = "LISTENING..."
        // Removed: statusText?.text = currentStatusMessage (to keep it static)
        // Find instructionText and update its text directly using the member keyboardView
        keyboardView?.findViewById<TextView>(R.id.instructionText)?.text = currentStatusMessage
        loader?.visibility = View.GONE
        micButton?.visibility = View.VISIBLE
        audioRecorder.start()
    }

    private fun stopRecording() {
        isRecording = false
        val currentStatusMessage = "THINKING..."
        // Removed: statusText?.text = currentStatusMessage (to keep it static)
        // Find instructionText and update its text directly using the member keyboardView
        keyboardView?.findViewById<TextView>(R.id.instructionText)?.text = currentStatusMessage
        micButton?.visibility = View.GONE
        loader?.visibility = View.VISIBLE
        audioRecorder.stop()
        
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            finishProcessing()
        }, 2000)
    }

    private fun finishProcessing() {
        val currentStatusMessage = "WHISPER READY"
        // Removed: statusText?.text = currentStatusMessage (to keep it static)
        // Find instructionText and update its text directly using the member keyboardView
        keyboardView?.findViewById<TextView>(R.id.instructionText)?.text = currentStatusMessage
        loader?.visibility = View.GONE
        micButton?.visibility = View.VISIBLE
        currentInputConnection?.commitText("Voice captured!", 1)
    }
}
