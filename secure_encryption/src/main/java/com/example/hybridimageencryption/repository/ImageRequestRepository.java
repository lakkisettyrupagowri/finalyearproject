package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.ImageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ImageRequestRepository extends JpaRepository<ImageRequest, Integer> {

    /** Duplicate-request check used by SendRequestServlet. */
    List<ImageRequest> findByImageIdAndRequesterId(Integer imageId, Integer requesterId);

    boolean existsByImageIdAndRequesterId(Integer imageId, Integer requesterId);

    List<ImageRequest> findByRequesterIdOrderByRequestIdDesc(Integer requesterId);

    List<ImageRequest> findByOwnerIdOrderByRequestIdDesc(Integer ownerId);

    List<ImageRequest> findByRequesterIdAndRequestStatus(Integer requesterId, String requestStatus);

    List<ImageRequest> findAllByOrderByRequestIdDesc();

    @Modifying
    @Query("update ImageRequest r set r.requestStatus = 'APPROVED', r.responseDate = CURRENT_TIMESTAMP "
            + "where r.requestId = :requestId")
    int approve(@Param("requestId") Integer requestId);
}
