package com.example.whisperkey.audio

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.util.Log

/**
 * AudioRecorder: The raw input for WhisperKey.
 * 
 * WHY:
 * 1. 16000Hz (Sample Rate): Whisper models are trained on 16kHz audio.
 * 2. MONO (Channel): Speech recognition doesn't need spatial data (Stereo).
 * 3. PCM_16BIT (Format): High-fidelity raw data that isn't mangled by compression.
 */
class AudioRecorder {
    private val sampleRate = 16000
    private val channelConfig = AudioFormat.CHANNEL_IN_MONO
    private val audioFormat = AudioFormat.ENCODING_PCM_16BIT

    private var audioRecord: AudioRecord? = null
    private var isRecording = false

    @SuppressLint("MissingPermission")
    fun start() {
        val bufferSize = AudioRecord.getMinBufferSize(sampleRate, channelConfig, audioFormat)
        
        audioRecord = AudioRecord(
            MediaRecorder.AudioSource.MIC,
            sampleRate,
            channelConfig,
            audioFormat,
            bufferSize
        )

        audioRecord?.startRecording()
        isRecording = true
        Log.d("WhisperKeyAudio", "Recording started at 16kHz")
    }

    fun stop() {
        isRecording = false
        audioRecord?.stop()
        audioRecord?.release()
        audioRecord = null
        Log.d("WhisperKeyAudio", "Recording stopped")
    }
}
