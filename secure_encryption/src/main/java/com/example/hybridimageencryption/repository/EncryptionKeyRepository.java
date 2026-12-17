package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.EncryptionKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EncryptionKeyRepository extends JpaRepository<EncryptionKey, Integer> {

    /** Original: select * from encryption_keys where image_id=? order by key_id desc limit 1 */
    List<EncryptionKey> findByImageIdOrderByKeyIdDesc(Integer imageId);
}
