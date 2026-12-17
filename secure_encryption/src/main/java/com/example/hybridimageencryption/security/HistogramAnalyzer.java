package com.example.hybridimageencryption.security;

import org.springframework.stereotype.Component;

import java.awt.image.BufferedImage;

/**
 * 256-bin grayscale histogram of a buffered image.
 *
 * <p>Ported verbatim from the original {@code security.HistogramAnalyzer}.
 * The original samples only the blue channel via {@code getRGB(x,y) &amp; 0xff}; this is
 * preserved.</p>
 */
@Component
public class HistogramAnalyzer {

    public int[] generateHistogram(BufferedImage image) {

        int[] histogram = new int[256];

        int width = image.getWidth();

        int height = image.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int pixel = image.getRGB(x, y) & 0xff;

                histogram[pixel]++;
            }
        }

        return histogram;
    }
}
