package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.entity.EncryptionReport;
import com.example.hybridimageencryption.repository.EncryptionReportRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.util.List;

/**
 * Security report PDF generation.
 *
 * <p>Faithful port of {@code GenerateSecurityReportServlet}: same title, same 10-column
 * table, same row order ({@code order by report_id desc}) and the same metric-explanation
 * paragraphs, produced as an in-memory PDF document.</p>
 */
@Service
public class PdfReportService {

    private final EncryptionReportRepository reportRepository;

    public PdfReportService(EncryptionReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Transactional(readOnly = true)
    public byte[] generateSecurityReport() throws Exception {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        Document document = new Document();

        PdfWriter.getInstance(document, out);

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);

        Paragraph title = new Paragraph("IMAGE ENCRYPTION SECURITY REPORT", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph(" "));

        List<EncryptionReport> reports = reportRepository.findAllByOrderByReportIdDesc();

        PdfPTable table = new PdfPTable(10);
        table.setWidthPercentage(100);

        table.addCell("Image ID");
        table.addCell("Entropy");
        table.addCell("NPCR");
        table.addCell("UACI");
        table.addCell("MSE");
        table.addCell("PSNR");
        table.addCell("H Corr");
        table.addCell("V Corr");
        table.addCell("Enc Time");
        table.addCell("Dec Time");

        for (EncryptionReport r : reports) {

            table.addCell(String.valueOf(r.getImageId()));
            table.addCell(String.valueOf(r.getEntropy()));
            table.addCell(String.valueOf(r.getNpcr()));
            table.addCell(String.valueOf(r.getUaci()));
            table.addCell(String.valueOf(r.getMse()));
            table.addCell(String.valueOf(r.getPsnr()));
            table.addCell(String.valueOf(r.getCorrelationHorizontal()));
            table.addCell(String.valueOf(r.getCorrelationVertical()));
            table.addCell(String.valueOf(r.getEncryptionTime()));
            table.addCell(String.valueOf(r.getDecryptionTime()));
        }

        document.add(table);

        document.add(new Paragraph(" "));

        document.add(new Paragraph("Entropy : Measures randomness of encrypted image."));
        document.add(new Paragraph("NPCR : Measures percentage of changed pixels."));
        document.add(new Paragraph("UACI : Measures average intensity change."));
        document.add(new Paragraph("MSE : Measures difference between original and encrypted image."));
        document.add(new Paragraph("PSNR : Measures image quality after encryption."));
        document.add(new Paragraph("Correlation : Measures relationship between adjacent pixels."));
        document.add(new Paragraph("Encryption Time : Time required for encryption."));
        document.add(new Paragraph("Decryption Time : Time required for decryption."));

        document.close();

        return out.toByteArray();
    }
}
