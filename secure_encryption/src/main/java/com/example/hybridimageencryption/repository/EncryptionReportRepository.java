package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.EncryptionReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EncryptionReportRepository extends JpaRepository<EncryptionReport, Integer> {

    List<EncryptionReport> findAllByOrderByReportIdDesc();

    List<EncryptionReport> findByImageId(Integer imageId);

    /** Approximate to the original "order by report_id desc limit 1". */
    EncryptionReport findFirstByOrderByReportIdDesc();
}
