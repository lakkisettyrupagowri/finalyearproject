package com.example.hybridimageencryption.security;

import com.example.hybridimageencryption.entity.EncryptionReport;
import com.example.hybridimageencryption.repository.EncryptionReportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Persists an {@link EncryptionReport} row.
 *
 * <p>Ported from the original {@code security.ReportGenerator}. The original performed a
 * raw JDBC {@code INSERT into encryption_reports(...)}; the migrated version preserves the
 * exact same column set and ordering through Spring Data JPA. Method signature and value
 * semantics are unchanged.</p>
 */
@Service
public class ReportGenerator {

    private final EncryptionReportRepository reportRepository;

    public ReportGenerator(EncryptionReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Transactional
    public void saveReport(int imageId,
                           double entropy,
                           double npcr,
                           double uaci,
                           double mse,
                           double psnr,
                           double hCorr,
                           double vCorr,
                           double dCorr,
                           double encryptionTime,
                           double decryptionTime) {

        EncryptionReport report = new EncryptionReport();
        report.setImageId(imageId);
        report.setEntropy(entropy);
        report.setNpcr(npcr);
        report.setUaci(uaci);
        report.setMse(mse);
        report.setPsnr(psnr);
        report.setCorrelationHorizontal(hCorr);
        report.setCorrelationVertical(vCorr);
        report.setCorrelationDiagonal(dCorr);
        report.setEncryptionTime(encryptionTime);
        report.setDecryptionTime(decryptionTime);

        reportRepository.save(report);
    }
}
