package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image, Integer> {

    List<Image> findByOwnerIdOrderByImageIdDesc(Integer ownerId);

    @Modifying
    @Query("update Image i set i.encryptedPath = :path where i.imageId = :imageId")
    int updateEncryptedPath(@Param("imageId") Integer imageId,
                            @Param("path") String path);
}
