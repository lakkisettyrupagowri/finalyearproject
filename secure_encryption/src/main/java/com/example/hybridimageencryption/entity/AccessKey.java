package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

/**
 * Maps the existing {@code access_keys} table (MySQL 5.0).
 *
 * <pre>
 * key_id         int auto_increment PK
 * request_id     int FK -> image_requests(request_id) NOT NULL
 * access_key     varchar(50) NOT NULL
 * key_status     varchar(20) NOT NULL DEFAULT 'ACTIVE'
 * generated_date timestamp NULL
 * </pre>
 */
@Entity
@Table(name = "access_keys", uniqueConstraints = {
        @javax.persistence.UniqueConstraint(name = "uk_access_keys_request", columnNames = "request_id")
})
public class AccessKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "key_id")
    private Integer keyId;

    @Column(name = "request_id", nullable = false)
    private Integer requestId;

    @Column(name = "access_key", nullable = false)
    private String accessKey;

    @Column(name = "key_status", nullable = false)
    private String keyStatus;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "generated_date")
    private Date generatedDate;

    @Column(name = "email_sent")
    private boolean emailSent;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "email_sent_at")
    private Date emailSentAt;

    public AccessKey() {
    }

    public Integer getKeyId() {
        return keyId;
    }

    public void setKeyId(Integer keyId) {
        this.keyId = keyId;
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getKeyStatus() {
        return keyStatus;
    }

    public void setKeyStatus(String keyStatus) {
        this.keyStatus = keyStatus;
    }

    public Date getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(Date generatedDate) {
        this.generatedDate = generatedDate;
    }

    public boolean isEmailSent() {
        return emailSent;
    }

    public void setEmailSent(boolean emailSent) {
        this.emailSent = emailSent;
    }

    public Date getEmailSentAt() {
        return emailSentAt;
    }

    public void setEmailSentAt(Date emailSentAt) {
        this.emailSentAt = emailSentAt;
    }
}
