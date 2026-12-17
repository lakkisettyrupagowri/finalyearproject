package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

/**
 * Adjacent-pixel correlation coefficients (horizontal / vertical / diagonal).
 *
 * <p>Ported verbatim from the original {@code security.CorrelationCalculator}.
 * Formula, iteration order and the {@code &amp; 0xff} pixel extraction are unchanged.</p>
 */
@Component
public class CorrelationCalculator {

    public double horizontal(BufferedImage img) {
        return calculateCorrelation(img, 0);
    }

    public double vertical(BufferedImage img) {
        return calculateCorrelation(img, 1);
    }

    public double diagonal(BufferedImage img) {
        return calculateCorrelation(img, 2);
    }

    private double calculateCorrelation(BufferedImage img, int direction) {

        double sumX = 0;
        double sumY = 0;
        double sumXY = 0;
        double sumX2 = 0;
        double sumY2 = 0;

        int count = 0;

        int width = img.getWidth();

        int height = img.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int p1;
                int p2;

                if (direction == 0) {
                    if (x >= width - 1) {
                        continue;
                    }

                    p1 = img.getRGB(x, y) & 0xff;

                    p2 = img.getRGB(x + 1, y) & 0xff;
                } else if (direction == 1) {
                    if (y >= height - 1) {
                        continue;
                    }

                    p1 = img.getRGB(x, y) & 0xff;

                    p2 = img.getRGB(x, y + 1) & 0xff;
                } else {
                    if (x >= width - 1 || y >= height - 1) {
                        continue;
                    }

                    p1 = img.getRGB(x, y) & 0xff;

                    p2 = img.getRGB(x + 1, y + 1) & 0xff;
                }

                sumX += p1;
                sumY += p2;

                sumXY += p1 * p2;

                sumX2 += p1 * p1;
                sumY2 += p2 * p2;

                count++;
            }
        }

        double numerator = (count * sumXY) - (sumX * sumY);

        double denominator = Math.sqrt(
                (count * sumX2 - sumX * sumX)
                        *
                        (count * sumY2 - sumY * sumY));

        if (denominator == 0) {
            return 0;
        }

        return numerator / denominator;
    }
}
