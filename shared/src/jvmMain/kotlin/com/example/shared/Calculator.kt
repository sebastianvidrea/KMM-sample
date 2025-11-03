package com.example.shared

import com.example.javalib.MathUtils

/**
 * JVM implementation that wraps the Java MathUtils library.
 * This demonstrates how to wrap Java libraries in Kotlin for cross-platform use.
 */
actual object Calculator {
    actual fun factorial(n: Int): Long {
        return MathUtils.factorial(n)
    }

    actual fun isPrime(n: Int): Boolean {
        return MathUtils.isPrime(n)
    }

    actual fun fibonacci(n: Int): List<Long> {
        return MathUtils.fibonacci(n)
    }

    actual fun gcd(a: Int, b: Int): Int {
        return MathUtils.gcd(a, b)
    }
}
