package com.example.shared

actual fun getPlatformName(): String {
    return "JVM (wrapping Java library)"
}
