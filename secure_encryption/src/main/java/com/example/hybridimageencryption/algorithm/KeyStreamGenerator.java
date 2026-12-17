package com.example.hybridimageencryption.algorithm;

import org.springframework.stereotype.Component;

/**
 * Hybrid Fibonacci + Tribonacci keystream generator.
 *
 * <p>Ported verbatim from the original {@code service.KeyStreamGenerator}.
 * Do not change the formula:</p>
 *
 * <pre>
 * key[i] = (fib[i] + tri[i] + (fib[i] * tri[i])) % 256
 * </pre>
 */
@Component
public class KeyStreamGenerator {

    public int[] generateKey(int[] fib, int[] tri) {

        int[] key = new int[fib.length];

        for (int i = 0; i < fib.length; i++) {
            key[i] = (fib[i] + tri[i] + (fib[i] * tri[i])) % 256;
        }

        return key;
    }
}
