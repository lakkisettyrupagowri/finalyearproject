package com.example.hybridimageencryption.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PSNRCalculatorTest {

    @Test
    void zeroMseGivesInfinity() {
        assertTrue(Double.isInfinite(new PSNRCalculator().calculate(0)));
    }

    @Test
    void positiveMseGivesFinitePsnr() {
        double psnr = new PSNRCalculator().calculate(1.0);
        assertTrue(psnr > 0 && Double.isFinite(psnr));
    }
}