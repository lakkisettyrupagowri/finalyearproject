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
 * Maps the existing {@code download_history} table (MySQL 5.0).
 *
 * <p><b>VERIFIED SCHEMA NOTE:</b> the real primary-key column is {@code id}, not
 * {@code download_id}. The original JSPs referenced a non-existent
 * {@code download_id} column (latent defect). The entity maps the real column
 * {@code id}; {@link #getDownloadId()} is provided as a JSP-compatibility alias so the
 * existing page markup keeps using the name "downloadId".</p>
 *
 * <pre>
 * id            int auto_increment PK
 * image_id      int FK -> images(image_id) NOT NULL
 * requester_id  int FK -> users(user_id)   NULL
 * download_type varchar(20)  NULL   (ORIGINAL / ENCRYPTED)
 * download_date timestamp NULL
 * </pre>
 */
@Entity
@Table(name = "download_history")
public class DownloadHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "image_id", nullable = false)
    private Integer imageId;

    @Column(name = "requester_id")
    private Integer requesterId;

    @Column(name = "download_type")
    private String downloadType;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "download_date")
    private Date downloadDate;

    public DownloadHistory() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    /** JSP compatibility alias for the historical (non-existent) download_id column. */
    public Integer getDownloadId() {
        return id;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public Integer getRequesterId() {
        return requesterId;
    }

    public void setRequesterId(Integer requesterId) {
        this.requesterId = requesterId;
    }

    public String getDownloadType() {
        return downloadType;
    }

    public void setDownloadType(String downloadType) {
        this.downloadType = downloadType;
    }

    public Date getDownloadDate() {
        return downloadDate;
    }

    public void setDownloadDate(Date downloadDate) {
        this.downloadDate = downloadDate;
    }
}
