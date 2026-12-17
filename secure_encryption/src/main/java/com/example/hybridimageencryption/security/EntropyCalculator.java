package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

/**
 * Shannon entropy of an 8-bit histogram.
 *
 * <p>Ported verbatim from the original {@code security.EntropyCalculator}.</p>
 */
@Component
public class EntropyCalculator {

    public double calculate(int[] histogram, int totalPixels) {

        double entropy = 0.0;

        for (int i = 0; i < 256; i++) {

            if (histogram[i] != 0) {

                double p = (double) histogram[i] / totalPixels;

                entropy -= p * (Math.log(p) / Math.log(2));
            }
        }

        return entropy;
    }
}
