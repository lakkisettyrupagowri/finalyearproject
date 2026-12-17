package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Maps the existing {@code encryption_keys} table (MySQL 5.0).
 *
 * <p>Stores the seeds used to regenerate the Fibonacci / Tribonacci keystream and
 * the SVD-derived diffusion key for an encrypted image.</p>
 *
 * <pre>
 * key_id     int auto_increment PK
 * image_id   int FK -> images(image_id) NOT NULL
 * fib_seed1  int NOT NULL
 * fib_seed2  int NOT NULL
 * tri_seed1  int NOT NULL
 * tri_seed2  int NOT NULL
 * tri_seed3  int NOT NULL
 * svd_key    int NOT NULL
 * </pre>
 */
@Entity
@Table(name = "encryption_keys")
public class EncryptionKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "key_id")
    private Integer keyId;

    @Column(name = "image_id", nullable = false)
    private Integer imageId;

    @Column(name = "fib_seed1", nullable = false)
    private Integer fibSeed1;

    @Column(name = "fib_seed2", nullable = false)
    private Integer fibSeed2;

    @Column(name = "tri_seed1", nullable = false)
    private Integer triSeed1;

    @Column(name = "tri_seed2", nullable = false)
    private Integer triSeed2;

    @Column(name = "tri_seed3", nullable = false)
    private Integer triSeed3;

    @Column(name = "svd_key", nullable = false)
    private Integer svdKey;

    public EncryptionKey() {
    }

    public Integer getKeyId() {
        return keyId;
    }

    public void setKeyId(Integer keyId) {
        this.keyId = keyId;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public Integer getFibSeed1() {
        return fibSeed1;
    }

    public void setFibSeed1(Integer fibSeed1) {
        this.fibSeed1 = fibSeed1;
    }

    public Integer getFibSeed2() {
        return fibSeed2;
    }

    public void setFibSeed2(Integer fibSeed2) {
        this.fibSeed2 = fibSeed2;
    }

    public Integer getTriSeed1() {
        return triSeed1;
    }

    public void setTriSeed1(Integer triSeed1) {
        this.triSeed1 = triSeed1;
    }

    public Integer getTriSeed2() {
        return triSeed2;
    }

    public void setTriSeed2(Integer triSeed2) {
        this.triSeed2 = triSeed2;
    }

    public Integer getTriSeed3() {
        return triSeed3;
    }

    public void setTriSeed3(Integer triSeed3) {
        this.triSeed3 = triSeed3;
    }

    public Integer getSvdKey() {
        return svdKey;
    }

    public void setSvdKey(Integer svdKey) {
        this.svdKey = svdKey;
    }
}
