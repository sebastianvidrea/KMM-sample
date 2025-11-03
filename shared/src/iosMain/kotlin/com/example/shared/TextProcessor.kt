package com.example.shared

/**
 * iOS implementation with pure Kotlin code.
 * Provides the same functionality as the Java library but implemented in Kotlin.
 */
actual object TextProcessor {
    actual fun reverse(input: String): String? {
        return input.reversed()
    }

    actual fun toTitleCase(input: String): String? {
        if (input.isEmpty()) return input

        return input.split(" ").joinToString(" ") { word ->
            if (word.isEmpty()) word
            else word[0].uppercaseChar() + word.substring(1).lowercase()
        }
    }

    actual fun countWords(input: String): Int {
        if (input.trim().isEmpty()) return 0
        return input.trim().split(Regex("\\s+")).size
    }

    actual fun isPalindrome(input: String): Boolean {
        val cleaned = input.replace(Regex("\\s+"), "").lowercase()
        return cleaned == cleaned.reversed()
    }
}
