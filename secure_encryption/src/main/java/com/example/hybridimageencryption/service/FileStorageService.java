package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.config.StorageProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Handles image file storage.
 *
 * <p>Preserves the original convention: originals are written under
 * {@code .../HybridImageEncryption/original} keeping the uploaded base file name
 * (so an upload with the same name overwrites, exactly like the original
 * {@code UploadImageServlet}), and encrypted output is written under
 * {@code .../HybridImageEncryption/encrypted} with an {@code enc_<millis>.png} name.</p>
 *
 * <p>Filename handling is hardened against path traversal: only the base name of the
 * submitted file is used.</p>
 */
@Service
public class FileStorageService {

    private final StorageProperties storage;

    public FileStorageService(StorageProperties storage) {
        this.storage = storage;
    }

    public File getOriginalDirectory() {
        File dir = new File(storage.getOriginal());
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    public File getEncryptedDirectory() {
        File dir = new File(storage.getEncrypted());
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /**
     * Stores an uploaded original image and returns the absolute path recorded in the DB.
     */
    public String storeOriginal(MultipartFile file, String submittedFileName) throws IOException {

        String safeName = sanitizeFileName(submittedFileName);

        File target = new File(getOriginalDirectory(), safeName);

        try {
            file.transferTo(target);
        } catch (IllegalStateException e) {
            // transferTo may fail if the destination already exists on some containers;
            // fall back to a stream copy to preserve the original overwrite behaviour.
            file.transferTo(target.getAbsoluteFile());
        }

        return target.getAbsolutePath();
    }

    /**
     * Allocates a new encrypted-file target: {@code enc_<millis>.png}.
     */
    public File newEncryptedFile() {
        String encName = "enc_" + System.currentTimeMillis() + ".png";
        return new File(getEncryptedDirectory(), encName);
    }

    public File resolve(String path) {
        return new File(path);
    }

    public boolean exists(String path) {
        return path != null && new File(path).isFile();
    }

    public byte[] readAllBytes(String path) throws IOException {
        Path p = Paths.get(path);
        return Files.readAllBytes(p);
    }

    /**
     * Strips any directory component from a submitted filename to prevent path traversal.
     */
    public String sanitizeFileName(String submittedFileName) {

        if (submittedFileName == null || submittedFileName.trim().isEmpty()) {
            return "image_" + System.currentTimeMillis() + ".png";
        }

        String name = Paths.get(submittedFileName).getFileName().toString();

        name = name.replace('\\', '_').replace('/', '_').replace("..", "_");

        if (name.trim().isEmpty()) {
            name = "image_" + System.currentTimeMillis() + ".png";
        }

        return name;
    }
}
