package com.example.javalib;

import java.util.List;
import java.util.ArrayList;

/**
 * Simple Java utility library for math operations.
 */
public class MathUtils {

    /**
     * Calculates the factorial of a number.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        if (n == 0 || n == 1) {
            return 1;
        }

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Checks if a number is prime.
     */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Generates Fibonacci sequence up to n terms.
     */
    public static List<Long> fibonacci(int n) {
        List<Long> sequence = new ArrayList<>();
        if (n <= 0) {
            return sequence;
        }

        sequence.add(0L);
        if (n == 1) {
            return sequence;
        }

        sequence.add(1L);
        for (int i = 2; i < n; i++) {
            long next = sequence.get(i - 1) + sequence.get(i - 2);
            sequence.add(next);
        }

        return sequence;
    }

    /**
     * Calculates the greatest common divisor (GCD) of two numbers.
     */
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
