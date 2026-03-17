cmake_minimum_required(VERSION 3.22.1)

project("whisperkey")

add_library(
    whisperkey
    SHARED
    whisper-jni.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    whisperkey
    ${log-lib}
)
