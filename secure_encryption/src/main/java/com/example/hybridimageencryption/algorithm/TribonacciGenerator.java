package com.example.hybridimageencryption.algorithm;

import org.springframework.stereotype.Component;

/**
 * Generates a Tribonacci keystream modulo 256.
 *
 * <p>Ported verbatim from the original {@code service.TribonacciGenerator}.</p>
 *
 * <pre>
 * tri[0] = a
 * tri[1] = b
 * tri[2] = c
 * tri[i] = (tri[i-1] + tri[i-2] + tri[i-3]) % 256
 * </pre>
 */
@Component
public class TribonacciGenerator {

    public int[] generate(int a, int b, int c, int size) {

        int[] tri = new int[size];

        tri[0] = a;
        tri[1] = b;
        tri[2] = c;

        for (int i = 3; i < size; i++) {
            tri[i] = (tri[i - 1] + tri[i - 2] + tri[i - 3]) % 256;
        }

        return tri;
    }
}
