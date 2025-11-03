package com.example.shared

/**
 * Common interface for mathematical operations.
 * This demonstrates wrapping Java library functionality in Kotlin Multiplatform.
 */
expect object Calculator {
    fun factorial(n: Int): Long
    fun isPrime(n: Int): Boolean
    fun fibonacci(n: Int): List<Long>
    fun gcd(a: Int, b: Int): Int
}
