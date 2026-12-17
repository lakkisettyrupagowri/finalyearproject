package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

/**
 * Mean Squared Error between two equally sized images.
 *
 * <p>Ported verbatim from the original {@code security.MSECalculator}.</p>
 */
@Component
public class MSECalculator {

    public double calculate(BufferedImage img1, BufferedImage img2) {

        double mse = 0;

        int width = img1.getWidth();

        int height = img1.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int p1 = img1.getRGB(x, y) & 0xff;

                int p2 = img2.getRGB(x, y) & 0xff;

                mse += Math.pow(p1 - p2, 2);
            }
        }

        return mse / (width * height);
    }
}
