package com.example.hybridimageencryption.algorithm;

import Jama.Matrix;
import Jama.SingularValueDecomposition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Derives the diffusion value from the image matrix using Singular Value Decomposition.
 *
 * <p>Ported from the original {@code service.SVDGenerator}. The implementation builds a
 * {@link Matrix} from the grayscale pixel data, computes its SVD through JAMA, and
 * returns the sum of the singular values. On any failure it preserves the original
 * behaviour of returning {@code 0}.</p>
 */
@Component
public class SVDGenerator {

    private static final Logger log = LoggerFactory.getLogger(SVDGenerator.class);

    public double generateDiffusionValue(int[][] pixels) {

        try {

            int rows = pixels.length;

            int cols = pixels[0].length;

            double[][] data = new double[rows][cols];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i][j] = pixels[i][j];
                }
            }

            Matrix matrix = new Matrix(data);

            SingularValueDecomposition svd = new SingularValueDecomposition(matrix);

            double[] singularValues = svd.getSingularValues();

            double sum = 0;

            for (double value : singularValues) {
                sum += value;
            }

            return sum;

        } catch (Exception e) {
            log.error("SVD diffusion computation failed", e);
        }

        return 0;
    }
}
