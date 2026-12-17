package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.entity.AuditLog;
import com.example.hybridimageencryption.repository.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * Audit-log access.
 *
 * <p>The original project shipped an {@code audit_logs.jsp} page but never populated the
 * table. The migration adds best-effort recording on significant actions so the existing
 * page becomes meaningful. Recording never propagates a failure to the caller.</p>
 *
 * <p>Requires the additive {@code audit_logs} table (see {@code schema-mysql50.sql}).</p>
 */
@Service
public class AuditLogService {

    private static final Logger log = LoggerFactory.getLogger(AuditLogService.class);

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    /** Best-effort append; never throws. */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(String username, String role, String activity) {
        try {
            auditLogRepository.save(new AuditLog(username, role, activity, new Date()));
        } catch (Exception e) {
            log.warn("Audit logging skipped ({}): {}", activity, e.getMessage());
        }
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findAll() {
        try {
            return auditLogRepository.findAllByOrderByLogIdDesc();
        } catch (Exception e) {
            log.warn("Audit logs unavailable: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
