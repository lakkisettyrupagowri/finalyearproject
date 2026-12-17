package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Maps the existing {@code encryption_reports} table (MySQL 5.0).
 *
 * <p>Holds the security-analysis metrics computed for every encrypted image.</p>
 *
 * <pre>
 * report_id              int auto_increment PK
 * image_id               int FK -> images(image_id) NOT NULL
 * entropy                double
 * npcr                   double
 * uaci                   double
 * mse                    double
 * psnr                   double
 * correlation_horizontal double
 * correlation_vertical   double
 * correlation_diagonal   double
 * encryption_time        double default 0
 * decryption_time        double default 0
 * </pre>
 */
@Entity
@Table(name = "encryption_reports")
public class EncryptionReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "image_id", nullable = false)
    private Integer imageId;

    @Column(name = "entropy")
    private Double entropy;

    @Column(name = "npcr")
    private Double npcr;

    @Column(name = "uaci")
    private Double uaci;

    @Column(name = "mse")
    private Double mse;

    @Column(name = "psnr")
    private Double psnr;

    @Column(name = "correlation_horizontal")
    private Double correlationHorizontal;

    @Column(name = "correlation_vertical")
    private Double correlationVertical;

    @Column(name = "correlation_diagonal")
    private Double correlationDiagonal;

    @Column(name = "encryption_time")
    private Double encryptionTime;

    @Column(name = "decryption_time")
    private Double decryptionTime;

    public EncryptionReport() {
    }

    public Integer getReportId() {
        return reportId;
    }

    public void setReportId(Integer reportId) {
        this.reportId = reportId;
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public Double getEntropy() {
        return entropy;
    }

    public void setEntropy(Double entropy) {
        this.entropy = entropy;
    }

    public Double getNpcr() {
        return npcr;
    }

    public void setNpcr(Double npcr) {
        this.npcr = npcr;
    }

    public Double getUaci() {
        return uaci;
    }

    public void setUaci(Double uaci) {
        this.uaci = uaci;
    }

    public Double getMse() {
        return mse;
    }

    public void setMse(Double mse) {
        this.mse = mse;
    }

    public Double getPsnr() {
        return psnr;
    }

    public void setPsnr(Double psnr) {
        this.psnr = psnr;
    }

    public Double getCorrelationHorizontal() {
        return correlationHorizontal;
    }

    public void setCorrelationHorizontal(Double correlationHorizontal) {
        this.correlationHorizontal = correlationHorizontal;
    }

    public Double getCorrelationVertical() {
        return correlationVertical;
    }

    public void setCorrelationVertical(Double correlationVertical) {
        this.correlationVertical = correlationVertical;
    }

    public Double getCorrelationDiagonal() {
        return correlationDiagonal;
    }

    public void setCorrelationDiagonal(Double correlationDiagonal) {
        this.correlationDiagonal = correlationDiagonal;
    }

    public Double getEncryptionTime() {
        return encryptionTime;
    }

    public void setEncryptionTime(Double encryptionTime) {
        this.encryptionTime = encryptionTime;
    }

    public Double getDecryptionTime() {
        return decryptionTime;
    }

    public void setDecryptionTime(Double decryptionTime) {
        this.decryptionTime = decryptionTime;
    }
}
