package com.example.shared

/**
 * iOS implementation with pure Kotlin code.
 * Provides the same functionality as the Java library but implemented in Kotlin.
 */
actual object Calculator {
    actual fun factorial(n: Int): Long {
        require(n >= 0) { "Factorial is not defined for negative numbers" }
        if (n == 0 || n == 1) return 1

        var result = 1L
        for (i in 2..n) {
            result *= i
        }
        return result
    }

    actual fun isPrime(n: Int): Boolean {
        if (n <= 1) return false
        if (n == 2) return true
        if (n % 2 == 0) return false

        var i = 3
        while (i * i <= n) {
            if (n % i == 0) return false
            i += 2
        }
        return true
    }

    actual fun fibonacci(n: Int): List<Long> {
        val sequence = mutableListOf<Long>()
        if (n <= 0) return sequence

        sequence.add(0L)
        if (n == 1) return sequence

        sequence.add(1L)
        for (i in 2 until n) {
            val next = sequence[i - 1] + sequence[i - 2]
            sequence.add(next)
        }

        return sequence
    }

    actual fun gcd(a: Int, b: Int): Int {
        var x = kotlin.math.abs(a)
        var y = kotlin.math.abs(b)

        while (y != 0) {
            val temp = y
            y = x % y
            x = temp
        }
        return x
    }
}
