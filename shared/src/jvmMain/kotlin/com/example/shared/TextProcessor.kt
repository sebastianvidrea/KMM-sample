package com.example.shared

import com.example.javalib.StringUtils

/**
 * JVM implementation that wraps the Java StringUtils library.
 * This demonstrates how to wrap Java libraries in Kotlin for cross-platform use.
 */
actual object TextProcessor {
    actual fun reverse(input: String): String? {
        return StringUtils.reverse(input)
    }

    actual fun toTitleCase(input: String): String? {
        return StringUtils.toTitleCase(input)
    }

    actual fun countWords(input: String): Int {
        return StringUtils.countWords(input)
    }

    actual fun isPalindrome(input: String): Boolean {
        return StringUtils.isPalindrome(input)
    }
}
