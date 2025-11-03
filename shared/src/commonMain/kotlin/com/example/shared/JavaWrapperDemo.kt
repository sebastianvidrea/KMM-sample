package com.example.shared

/**
 * Main class demonstrating the wrapped Java library functionality.
 * This can be used from both Android/JVM and iOS.
 */
class JavaWrapperDemo {

    fun demonstrateTextProcessing(input: String): String {
        val reversed = TextProcessor.reverse(input) ?: "null"
        val titleCase = TextProcessor.toTitleCase(input) ?: "null"
        val wordCount = TextProcessor.countWords(input)
        val isPalindrome = TextProcessor.isPalindrome(input)

        return buildString {
            appendLine("Text Processing Demo:")
            appendLine("Original: $input")
            appendLine("Reversed: $reversed")
            appendLine("Title Case: $titleCase")
            appendLine("Word Count: $wordCount")
            appendLine("Is Palindrome: $isPalindrome")
        }
    }

    fun demonstrateMathOperations(number: Int): String {
        return buildString {
            appendLine("Math Operations Demo for number: $number")

            try {
                val fact = Calculator.factorial(number)
                appendLine("Factorial: $fact")
            } catch (e: Exception) {
                appendLine("Factorial: Error - ${e.message}")
            }

            val prime = Calculator.isPrime(number)
            appendLine("Is Prime: $prime")

            val fib = Calculator.fibonacci(number)
            appendLine("Fibonacci sequence ($number terms): $fib")

            if (number > 1) {
                val gcdResult = Calculator.gcd(number, number - 1)
                appendLine("GCD($number, ${number - 1}): $gcdResult")
            }
        }
    }

    companion object {
        fun getPlatformInfo(): String {
            return "Running on: ${getPlatformName()}"
        }
    }
}

expect fun getPlatformName(): String
