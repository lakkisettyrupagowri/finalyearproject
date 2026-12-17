package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.dto.ImageView;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.ImageRepository;
import com.example.hybridimageencryption.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Image metadata operations.
 *
 * <p>Replaces the {@code images} SQL previously spread across
 * {@code UploadImageServlet}, {@code my_images.jsp}, {@code browse_images.jsp},
 * {@code admin_view_images.jsp} and the image download servlets.</p>
 */
@Service
public class ImageService {

    private final ImageRepository imageRepository;
    private final UserRepository userRepository;

    public ImageService(ImageRepository imageRepository, UserRepository userRepository) {
        this.imageRepository = imageRepository;
        this.userRepository = userRepository;
    }

    /** Original UploadImageServlet: insert into images(owner_id,image_name,original_path). */
    @Transactional
    public Image saveUploadedImage(Integer ownerId, String imageName, String originalPath) {
        Image image = new Image();
        image.setOwnerId(ownerId);
        image.setImageName(imageName);
        image.setOriginalPath(originalPath);
        return imageRepository.save(image);
    }

    @Transactional(readOnly = true)
    public List<Image> findByOwner(Integer ownerId) {
        return imageRepository.findByOwnerIdOrderByImageIdDesc(ownerId);
    }

    @Transactional(readOnly = true)
    public List<Image> findAll() {
        return imageRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Image findById(Integer imageId) {
        return imageRepository.findById(imageId).orElse(null);
    }

    /** Original EncryptImageServlet: update images set encrypted_path=? where image_id=? */
    @Transactional
    public void updateEncryptedPath(Integer imageId, String path) {
        imageRepository.updateEncryptedPath(imageId, path);
    }

    /**
     * Equivalent of:
     * {@code select i.*, u.full_name from images i join users u on i.owner_id = u.user_id}.
     */
    @Transactional(readOnly = true)
    public List<ImageView> findAllWithOwner() {

        List<Image> images = imageRepository.findAll();

        Map<Integer, String> ownerNames = new HashMap<Integer, String>();
        for (User user : userRepository.findAll()) {
            ownerNames.put(user.getUserId(), user.getFullName());
        }

        List<ImageView> result = new ArrayList<ImageView>();
        for (Image image : images) {
            String ownerName = image.getOwnerId() == null ? null : ownerNames.get(image.getOwnerId());
            result.add(new ImageView(
                    image.getImageId(),
                    ownerName,
                    image.getImageName(),
                    image.getOriginalPath(),
                    image.getEncryptedPath()));
        }
        return result;
    }
}
