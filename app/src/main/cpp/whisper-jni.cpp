#include <jni.h>
#include <android/log.h>
#include <string>

// This is the "Log Prefix" we'll see in the Android Studio Logcat tab.
#define LOG_TAG "WhisperKeyNative"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)

/**
 * JNI: Java Native Interface
 * This file is the "Border Control" between Kotlin and C++.
 *
 * Function naming convention: Java_Package_Class_Function
 */
extern "C" JNIEXPORT void JNICALL
Java_com_example_whisperkey_WhisperKeyService_processAudio(
        JNIEnv* env,
        jobject thiz,
        jshortArray audioData,
        jint size) {

    // 1. To use the audio in C++, we have to "pin" it so Kotlin doesn't move it.
    jshort* samples = env->GetShortArrayElements(audioData, nullptr);

    // 2. This is the entry point for your FFT math.
    // LOGD is how we print to the Android console from C++.
    LOGD("Received %d samples from Kotlin. Preparing FFT...", size);

    // 3. When finished, "unpin" the memory.
    env->ReleaseShortArrayElements(audioData, samples, JNI_ABORT);
}
