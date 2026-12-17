package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

/**
 * Number of Pixels Change Rate (percentage).
 *
 * <p>Ported verbatim from the original {@code security.NPCRCalculator}.</p>
 */
@Component
public class NPCRCalculator {

    public double calculate(BufferedImage img1, BufferedImage img2) {

        int changed = 0;

        int width = img1.getWidth();

        int height = img1.getHeight();

        int total = width * height;

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                if (img1.getRGB(x, y) != img2.getRGB(x, y)) {
                    changed++;
                }
            }
        }

        return (changed * 100.0) / total;
    }
}
