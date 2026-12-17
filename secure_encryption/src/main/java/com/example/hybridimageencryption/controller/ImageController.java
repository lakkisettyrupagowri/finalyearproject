package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.service.AuditLogService;
import com.example.hybridimageencryption.service.DownloadService;
import com.example.hybridimageencryption.service.EncryptionService;
import com.example.hybridimageencryption.service.FileStorageService;
import com.example.hybridimageencryption.service.ImageService;
import com.example.hybridimageencryption.util.SessionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;

/**
 * Image upload, encryption, viewing and download endpoints.
 *
 * <p>Replaces {@code UploadImageServlet}, {@code EncryptImageServlet},
 * {@code ViewImageServlet}, {@code DownloadEncryptedServlet},
 * {@code DownloadOriginalServlet} and {@code DecryptionDownloadServlet}, keeping the
 * original URLs and parameter names.</p>
 */
@Controller
public class ImageController {

    private static final Logger log = LoggerFactory.getLogger(ImageController.class);

    private final ImageService imageService;
    private final EncryptionService encryptionService;
    private final DownloadService downloadService;
    private final FileStorageService fileStorageService;
    private final AuditLogService auditLogService;

    public ImageController(ImageService imageService,
                           EncryptionService encryptionService,
                           DownloadService downloadService,
                           FileStorageService fileStorageService,
                           AuditLogService auditLogService) {
        this.imageService = imageService;
        this.encryptionService = encryptionService;
        this.downloadService = downloadService;
        this.fileStorageService = fileStorageService;
        this.auditLogService = auditLogService;
    }

    /** UploadImageServlet (POST, multipart). */
    @PostMapping("/UploadImageServlet")
    public String upload(@RequestParam("imageName") String imageName,
                         @RequestParam("imageFile") MultipartFile imageFile,
                         HttpServletRequest request) throws Exception {

        User owner = SessionUtil.getOwner(request);
        if (owner == null) {
            return "redirect:/owner_login";
        }

        String original = fileStorageService.sanitizeFileName(imageFile.getOriginalFilename());
        String dbPath = fileStorageService.storeOriginal(imageFile, original);

        imageService.saveUploadedImage(owner.getUserId(), imageName, dbPath);

        auditLogService.record(owner.getUsername(), "OWNER", "Uploaded image '" + imageName + "'");
        return "redirect:/my_images";
    }

    /** EncryptImageServlet (GET) - encrypts the owner's original image. */
    @GetMapping("/EncryptImageServlet")
    public String encrypt(@RequestParam("id") Integer id,
                          HttpServletRequest request) {

        User owner = SessionUtil.getOwner(request);
        if (owner == null) {
            return "redirect:/owner_login";
        }

        Image image = imageService.findById(id);
        if (image == null || image.getOwnerId() == null
                || !image.getOwnerId().equals(owner.getUserId())) {
            return "redirect:/my_images?msg=denied";
        }

        try {
            encryptionService.encryptImage(id);
            auditLogService.record(owner.getUsername(), "OWNER", "Encrypted image id=" + id);
        } catch (Exception e) {
            log.error("Encryption failed for image id={}", id, e);
            return "redirect:/my_images?msg=error";
        }
        return "redirect:/my_images?msg=encrypted";
    }

    /** ViewImageServlet (GET) - streams the original image inline. */
    @GetMapping("/ViewImageServlet")
    public ResponseEntity<byte[]> view(@RequestParam("id") Integer id) throws Exception {

        Image image = imageService.findById(id);
        if (image == null || !fileStorageService.exists(image.getOriginalPath())) {
            return ResponseEntity.notFound().build();
        }

        byte[] bytes = Files.readAllBytes(fileStorageService.resolve(image.getOriginalPath()).toPath());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG);
        return new ResponseEntity<byte[]>(bytes, headers, HttpStatus.OK);
    }

    /**
     * Displays the encrypted PNG preview in the Request User Browse Images page.
     * This endpoint deliberately reads encryptedPath, never originalPath.
     */
    @GetMapping("/ViewEncryptedImageServlet")
    public ResponseEntity<byte[]> viewEncrypted(@RequestParam("id") Integer id) throws Exception {

        Image image = imageService.findById(id);
        if (image == null || !fileStorageService.exists(image.getEncryptedPath())) {
            return ResponseEntity.notFound().build();
        }

        File encryptedFile = fileStorageService.resolve(image.getEncryptedPath());
        byte[] bytes = Files.readAllBytes(encryptedFile.toPath());

        HttpHeaders headers = new HttpHeaders();
        // EncryptionService writes the encrypted pixel data as a valid PNG image.
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.setCacheControl("no-store, no-cache, must-revalidate, max-age=0");
        headers.setPragma("no-cache");
        headers.setExpires(0);

        return new ResponseEntity<byte[]>(bytes, headers, HttpStatus.OK);
    }

    /** DownloadEncryptedServlet (GET). */
    @GetMapping("/DownloadEncryptedServlet")
    public ResponseEntity<byte[]> downloadEncrypted(@RequestParam("imageId") Integer imageId,
                                                    HttpServletRequest request) throws Exception {

        Image image = imageService.findById(imageId);
        if (image == null || !fileStorageService.exists(image.getEncryptedPath())) {
            return ResponseEntity.notFound().build();
        }

        User requestUser = SessionUtil.getRequestUser(request);
        Integer requesterId = requestUser == null ? 0 : requestUser.getUserId();
        downloadService.record(imageId, requesterId, "ENCRYPTED");

        File file = fileStorageService.resolve(image.getEncryptedPath());
        byte[] bytes = Arrays.copyOf(Files.readAllBytes(file.toPath()), (int) file.length());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName());
        return new ResponseEntity<byte[]>(bytes, headers, HttpStatus.OK);
    }

    /** DownloadOriginalServlet (GET). */
    @GetMapping("/DownloadOriginalServlet")
    public ResponseEntity<byte[]> downloadOriginal(@RequestParam("imageId") Integer imageId) throws Exception {

        Image image = imageService.findById(imageId);
        if (image == null || !fileStorageService.exists(image.getOriginalPath())) {
            return ResponseEntity.notFound().build();
        }

        File file = fileStorageService.resolve(image.getOriginalPath());
        byte[] bytes = Files.readAllBytes(file.toPath());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName());
        return new ResponseEntity<byte[]>(bytes, headers, HttpStatus.OK);
    }

    /** DecryptionDownloadServlet (GET) - decrypts and streams the recovered image. */
    @GetMapping("/DecryptionDownloadServlet")
    public ResponseEntity<byte[]> decryptionDownload(@RequestParam("id") Integer id,
                                                     HttpServletRequest request) throws Exception {

        User requestUser = SessionUtil.getRequestUser(request);
        Integer requesterId = requestUser == null ? 0 : requestUser.getUserId();

        byte[] bytes = encryptionService.decryptImageBytes(id, requesterId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_PNG);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=decrypted_image.png");
        return new ResponseEntity<byte[]>(bytes, headers, HttpStatus.OK);
    }
}
