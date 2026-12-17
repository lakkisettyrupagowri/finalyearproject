package com.example.hybridimageencryption.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EntropyCalculatorTest {

    @Test
    void singleValueHasZeroEntropy() {
        int[] h = new int[256];
        h[5] = 10;
        assertEquals(0.0, new EntropyCalculator().calculate(h, 10), 1e-9);
    }

    @Test
    void twoEqualValuesHasOneBitEntropy() {
        int[] h = new int[256];
        h[0] = 5;
        h[1] = 5;
        assertEquals(1.0, new EntropyCalculator().calculate(h, 10), 1e-9);
    }
}