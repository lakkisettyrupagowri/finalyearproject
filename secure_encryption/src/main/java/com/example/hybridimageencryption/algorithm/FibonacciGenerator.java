package com.example.hybridimageencryption.algorithm;

import org.springframework.stereotype.Component;

/**
 * Generates a Fibonacci keystream modulo 256.
 *
 * <p>Ported verbatim from the original {@code service.FibonacciGenerator}.
 * The recurrence and the modulo-256 reduction are intentionally unchanged.</p>
 *
 * <pre>
 * fib[0] = seed1
 * fib[1] = seed2
 * fib[i] = (fib[i-1] + fib[i-2]) % 256
 * </pre>
 */
@Component
public class FibonacciGenerator {

    public int[] generate(int seed1, int seed2, int size) {

        int[] fib = new int[size];

        fib[0] = seed1;
        fib[1] = seed2;

        for (int i = 2; i < size; i++) {
            fib[i] = (fib[i - 1] + fib[i - 2]) % 256;
        }

        return fib;
    }
}
