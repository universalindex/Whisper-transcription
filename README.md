# Whisper-transcription
WhisperKey: Local-First Voice IME

WhisperKey is a high-performance, 100% offline Android Input Method Editor (IME) that brings OpenAI’s Whisper models directly to the system keyboard. Designed for 2026-era hardware, it prioritizes absolute privacy, zero-latency inference, and independence from cloud APIs.
🚀 The Vision

In an era of ubiquitous cloud processing, WhisperKey treats voice data as a private local asset. By leveraging on-device NPUs (Neural Processing Units), it enables professional-grade transcription even in Airplane Mode, ensuring your voice never leaves the device.
🏗️ Technical Architecture
Core Stack

    OS: Android (Target SDK 34+)

    System Engine: InputMethodService

    Inference Engine: LiteRT (formerly TensorFlow Lite)

    Hardware Acceleration: NPU Delegate for specialized AI silicon.

    Signal Processing: C++/JNI for Real-time FFT.

The Pipeline

    Audio Capture: 16kHz Mono PCM via AudioRecord.

    Pre-Processing (C++/JNI): Efficient Log-Mel Spectrogram generation (80x3000) using custom FFT logic to minimize overhead.

    Inference: Quantized Whisper (Tiny/Medium) INT8 models executed via LiteRT.

    Text Injection: Bridging the transcription to the target application via the InputConnection handshake.

🛠️ Current Development Status
Active Phase: The Handshake

We are currently focusing on the Android InputConnection bridge. This involves managing the lifecycle of the IME and ensuring reliable text delivery across the bridge from the background service to the active text buffer.

Current Sprint:

    [ ] Implementing robust commitText and setComposingText logic.

    [ ] Handling cursor position and batch edits within the InputConnection.

    [ ] Next: Integrating the C++ pre-processor layer with the Kotlin service layer via JNI.

⚖️ Guiding Principles

    Zero Vibe-Coding: Every implementation detail is grounded in a deep understanding of the Android Lifecycle and memory management.

    Offline-Only: The codebase contains zero network permission requests.

    Thermal Efficiency: Direct NPU utilization is mandatory to prevent battery drain and thermal throttling during long transcriptions.

📦 Optimization Features

    Dynamic Feature Delivery: Smaller initial APK footprint; models are downloaded based on detected hardware capabilities (RAM/NPU).

    Kernel Serialization: Caching compiled NPU graphs to disk for near-instant model warm-up times.
