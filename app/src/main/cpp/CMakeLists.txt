cmake_minimum_required(VERSION 3.22.1)

project("whisperkey")

# The NDK uses this file to coordinate the C++ build.
# We are creating a library called 'whisperkey'.
add_library(
    whisperkey
    SHARED
    whisper-jni.cpp
)

# Find the Android 'log' library so we can debug C++ code in Logcat.
find_library(
    log-lib
    log
)

# Link the libraries together.
target_link_libraries(
    whisperkey
    ${log-lib}
)
