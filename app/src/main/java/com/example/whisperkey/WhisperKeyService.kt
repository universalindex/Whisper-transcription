package com.example.whisperkey // Keep your actual package name

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

/**
 * WhisperKey Service
 * Learning Goal: Using InputConnection to modify text in other apps.
 */
class WhisperKeyService : InputMethodService() {

    override fun onCreateInputView(): View {
        // 1. Create a simple container to hold our button
        val layout = LinearLayout(this)

        // 2. Create the "Magic" button
        val transformButton = Button(this).apply {
            text = "SCAN & SWAP"

            setOnClickListener {
                // 'currentInputConnection' is our bridge to the text field you are typing in
                val ic = currentInputConnection ?: return@setOnClickListener

                // Peek at the last 5 characters before the cursor
                val lastFive = ic.getTextBeforeCursor(5, 0).toString()

                // If the user typed "Apple" (case insensitive)
                if (lastFive.equals("Apple", ignoreCase = true)) {
                    // Delete the 5 letters of "Apple"
                    ic.deleteSurroundingText(5, 0)
                    // Insert the emoji
                    ic.commitText("🍎", 1)
                }
            }
        }

        layout.addView(transformButton)
        return layout
    }
}