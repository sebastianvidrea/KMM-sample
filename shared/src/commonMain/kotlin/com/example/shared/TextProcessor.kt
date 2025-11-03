package com.example.shared

/**
 * Common interface for text processing operations.
 * This demonstrates wrapping Java library functionality in Kotlin Multiplatform.
 */
expect object TextProcessor {
    fun reverse(input: String): String?
    fun toTitleCase(input: String): String?
    fun countWords(input: String): Int
    fun isPalindrome(input: String): Boolean
}
