package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Maps the existing {@code images} table (MySQL 5.0).
 *
 * <pre>
 * image_id       int auto_increment PK
 * owner_id       int  FK -> users(user_id)
 * image_name     varchar(255) NOT NULL
 * original_path  varchar(500) NOT NULL
 * encrypted_path varchar(500) NULL
 * </pre>
 */
@Entity
@Table(name = "images")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "image_id")
    private Integer imageId;

    @Column(name = "owner_id")
    private Integer ownerId;

    @Column(name = "image_name", nullable = false)
    private String imageName;

    @Column(name = "original_path", nullable = false)
    private String originalPath;

    @Column(name = "encrypted_path")
    private String encryptedPath;

    public Image() {
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getOriginalPath() {
        return originalPath;
    }

    public void setOriginalPath(String originalPath) {
        this.originalPath = originalPath;
    }

    public String getEncryptedPath() {
        return encryptedPath;
    }

    public void setEncryptedPath(String encryptedPath) {
        this.encryptedPath = encryptedPath;
    }
}
