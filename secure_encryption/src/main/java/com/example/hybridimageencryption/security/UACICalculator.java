package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

/**
 * Unified Average Changing Intensity (percentage).
 *
 * <p>Ported verbatim from the original {@code security.UACICalculator}.</p>
 */
@Component
public class UACICalculator {

    public double calculate(BufferedImage img1, BufferedImage img2) {

        double sum = 0;

        int width = img1.getWidth();

        int height = img1.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int p1 = img1.getRGB(x, y) & 0xff;

                int p2 = img2.getRGB(x, y) & 0xff;

                sum += Math.abs(p1 - p2);
            }
        }

        return (sum / (width * height * 255)) * 100;
    }
}
