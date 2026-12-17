package com.example.hybridimageencryption.dto;

/**
 * Join projection for pages that display an image together with its owner name
 * (originally {@code select i.*, u.full_name from images i join users u on ...}).
 */
public class ImageView {

    private Integer imageId;
    private String ownerName;
    private String imageName;
    private String originalPath;
    private String encryptedPath;

    public ImageView() {
    }

    public ImageView(Integer imageId, String ownerName, String imageName,
                     String originalPath, String encryptedPath) {
        this.imageId = imageId;
        this.ownerName = ownerName;
        this.imageName = imageName;
        this.originalPath = originalPath;
        this.encryptedPath = encryptedPath;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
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
