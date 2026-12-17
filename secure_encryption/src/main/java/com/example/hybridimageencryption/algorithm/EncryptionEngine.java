package com.example.hybridimageencryption.algorithm;

import org.springframework.stereotype.Component;

/**
 * Core encryption primitive.
 *
 * <p>Ported verbatim from the original {@code service.EncryptionEngine}.
 * The algorithm is a per-channel XOR against the hybrid keystream, reduced to a byte:</p>
 *
 * <pre>
 * encrypted = (pixel ^ key) &amp; 0xff
 * </pre>
 *
 * <p>Do NOT replace this with AES/DES or any third-party cipher. It is the custom
 * algorithm of this project and must stay bit-for-bit identical.</p>
 */
@Component
public class EncryptionEngine {

    public int encrypt(int pixel, int key) {
        return (pixel ^ key) & 0xff;
    }
}
