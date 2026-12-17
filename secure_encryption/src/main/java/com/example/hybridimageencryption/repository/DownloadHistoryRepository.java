package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.DownloadHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DownloadHistoryRepository extends JpaRepository<DownloadHistory, Integer> {

    List<DownloadHistory> findAllByOrderByIdDesc();

    long countByRequesterId(Integer requesterId);

    List<DownloadHistory> findByRequesterIdOrderByIdDesc(Integer requesterId);

    /** Used to locate the per-image report row when updating decryption time. */
    List<DownloadHistory> findByImageId(Integer imageId);
}
