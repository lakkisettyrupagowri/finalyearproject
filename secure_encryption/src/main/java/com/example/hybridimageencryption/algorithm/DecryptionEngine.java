package com.example.hybridimageencryption.algorithm;

import org.springframework.stereotype.Component;

/**
 * Core decryption primitive.
 *
 * <p>Ported verbatim from the original {@code service.DecryptionEngine}.
 * XOR is its own inverse, so the operation is identical to encryption:</p>
 *
 * <pre>
 * decrypted = (pixel ^ key) &amp; 0xff
 * </pre>
 */
@Component
public class DecryptionEngine {

    public int decrypt(int pixel, int key) {
        return (pixel ^ key) & 0xff;
    }
}
