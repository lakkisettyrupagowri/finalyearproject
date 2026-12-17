package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.AccessKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccessKeyRepository extends JpaRepository<AccessKey, Integer> {

    /** ValidateAccessKeyServlet: request_id + access_key + key_status='ACTIVE'. */
    List<AccessKey> findByRequestIdAndAccessKeyAndKeyStatus(
            Integer requestId, String accessKey, String keyStatus);

    List<AccessKey> findByRequestIdAndKeyStatus(Integer requestId, String keyStatus);

    List<AccessKey> findByAccessKey(String accessKey);

    List<AccessKey> findAllByOrderByKeyIdAsc();
}
