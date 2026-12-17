package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Integer> {

    List<AuditLog> findAllByOrderByLogIdDesc();
}
