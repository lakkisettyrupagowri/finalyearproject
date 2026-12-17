package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

/**
 * Peak Signal-to-Noise Ratio derived from MSE.
 *
 * <p>Ported verbatim from the original {@code security.PSNRCalculator}.</p>
 */
@Component
public class PSNRCalculator {

    public double calculate(double mse) {

        if (mse == 0) {
            return Double.POSITIVE_INFINITY;
        }

        return 10 * Math.log10((255 * 255) / mse);
    }
}
