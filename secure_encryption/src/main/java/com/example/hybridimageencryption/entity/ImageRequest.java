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
 * Maps the existing {@code image_requests} table (MySQL 5.0).
 *
 * <pre>
 * request_id      int auto_increment PK
 * image_id        int FK -> images(image_id)      NOT NULL
 * owner_id        int FK -> users(user_id)        NULL
 * requester_id    int FK -> users(user_id)        NULL
 * request_status  varchar(20) NOT NULL DEFAULT 'PENDING'
 * request_date    timestamp NULL
 * response_date   timestamp NULL
 * </pre>
 *
 * <p>Status values observed: {@code PENDING}, {@code APPROVED}.</p>
 */
@Entity
@Table(name = "image_requests")
public class ImageRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Integer requestId;

    @Column(name = "image_id", nullable = false)
    private Integer imageId;

    @Column(name = "owner_id")
    private Integer ownerId;

    @Column(name = "requester_id")
    private Integer requesterId;

    @Column(name = "request_status", nullable = false)
    private String requestStatus;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "request_date")
    private Date requestDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "response_date")
    private Date responseDate;

    public ImageRequest() {
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }

    public Integer getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(Integer requesterId) {
        this.requesterId = requesterId;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public Date getResponseDate() {
        return responseDate;
    }

    public void setResponseDate(Date responseDate) {
        this.responseDate = responseDate;
    }
}
