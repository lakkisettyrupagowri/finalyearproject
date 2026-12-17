package com.example.hybridimageencryption.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Binds the {@code app.storage.*} properties.
 *
 * <p>The default values reproduce the original project convention:
 * {@code ${user.home}/Downloads/HybridImageEncryption/{original,encrypted}}.</p>
 */
@Component
@ConfigurationProperties(prefix = "app.storage")
public class StorageProperties {

    private String base;
    private String original;
    private String encrypted;

    public String getBase() {
        return base;
    }

    public void setBase(String base) {
        this.base = base;
    }

    public String getOriginal() {
        return original;
    }

    public void setOriginal(String original) {
        this.original = original;
    }

    public String getEncrypted() {
        return encrypted;
    }

    public void setEncrypted(String encrypted) {
        this.encrypted = encrypted;
    }
}
