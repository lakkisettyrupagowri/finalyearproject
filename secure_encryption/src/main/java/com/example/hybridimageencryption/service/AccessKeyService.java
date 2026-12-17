package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.entity.AccessKey;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.ImageRequest;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.AccessKeyRepository;
import com.example.hybridimageencryption.repository.ImageRepository;
import com.example.hybridimageencryption.repository.ImageRequestRepository;
import com.example.hybridimageencryption.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class AccessKeyService {

    private static final Logger log = LoggerFactory.getLogger(AccessKeyService.class);
    private static final String ACTIVE = "ACTIVE";

    private final AccessKeyRepository accessKeyRepository;
    private final ImageRequestRepository imageRequestRepository;
    private final ImageRepository imageRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public AccessKeyService(AccessKeyRepository accessKeyRepository,
                            ImageRequestRepository imageRequestRepository,
                            ImageRepository imageRepository,
                            UserRepository userRepository,
                            EmailService emailService) {
        this.accessKeyRepository = accessKeyRepository;
        this.imageRequestRepository = imageRequestRepository;
        this.imageRepository = imageRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    /**
     * Generates at most one ACTIVE access key for an approved request.
     * If a key already exists, the existing key is returned and no replacement
     * is created. An email is sent only when delivery has not already succeeded.
     */
    @Transactional
    public String generate(Integer requestId) {
        List<AccessKey> existingKeys = accessKeyRepository.findByRequestIdAndKeyStatus(requestId, ACTIVE);
        if (!existingKeys.isEmpty()) {
            AccessKey existing = existingKeys.get(0);
            if (!existing.isEmailSent()) {
                attemptEmail(existing);
            }
            return existing.getAccessKey();
        }

        ImageRequest imageRequest = imageRequestRepository.findById(requestId).orElse(null);
        if (imageRequest == null || !"APPROVED".equalsIgnoreCase(imageRequest.getRequestStatus())) {
            throw new IllegalStateException("Access key can only be generated for an approved request.");
        }

        String accessKey = generateUniqueAccessKey();
        AccessKey key = new AccessKey();
        key.setRequestId(requestId);
        key.setAccessKey(accessKey);
        key.setKeyStatus(ACTIVE);
        key.setGeneratedDate(new Date());
        key.setEmailSent(false);
        accessKeyRepository.save(key);

        attemptEmail(key);
        accessKeyRepository.save(key);
        return accessKey;
    }

    /**
     * Safe retry mechanism: sends the same valid key to the same authorized
     * request user's registered email address.
     */
    @Transactional
    public boolean retryEmail(Integer requestId) {
        List<AccessKey> existingKeys = accessKeyRepository.findByRequestIdAndKeyStatus(requestId, ACTIVE);
        if (existingKeys.isEmpty()) {
            return false;
        }
        AccessKey key = existingKeys.get(0);
        boolean sent = attemptEmail(key);
        if (sent) {
            key.setEmailSent(true);
            key.setEmailSentAt(new Date());
        }
        accessKeyRepository.save(key);
        return sent;
    }

    private boolean attemptEmail(AccessKey key) {
        try {
            ImageRequest req = imageRequestRepository.findById(key.getRequestId()).orElse(null);
            if (req == null) {
                return false;
            }
            User user = userRepository.findById(req.getRequesterId()).orElse(null);
            Image image = imageRepository.findById(req.getImageId()).orElse(null);
            String recipient = (user == null) ? null : user.getEmail();
            String recipientName = (user == null) ? null : user.getFullName();
            String imageName = (image == null) ? null : image.getImageName();

            boolean sent = emailService.sendAccessKeyEmail(recipient, recipientName, imageName, key.getAccessKey());
            if (sent) {
                key.setEmailSent(true);
                key.setEmailSentAt(new Date());
            } else {
                key.setEmailSent(false);
            }
            return sent;
        } catch (Exception e) {
            log.error("Access-key email attempt failed: {}", e.getMessage());
            key.setEmailSent(false);
            return false;
        }
    }

    private String generateUniqueAccessKey() {
        String candidate;
        do {
            candidate = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (!accessKeyRepository.findByAccessKey(candidate).isEmpty());
        return candidate;
    }

    @Transactional(readOnly = true)
    public boolean validate(Integer requestId, String accessKey) {
        return !accessKeyRepository
                .findByRequestIdAndAccessKeyAndKeyStatus(requestId, accessKey, ACTIVE)
                .isEmpty();
    }

    @Transactional(readOnly = true)
    public List<AccessKey> findAll() {
        return accessKeyRepository.findAllByOrderByKeyIdAsc();
    }
}