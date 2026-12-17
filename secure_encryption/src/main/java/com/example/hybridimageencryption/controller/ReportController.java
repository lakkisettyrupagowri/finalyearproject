package com.example.hybridimageencryption.controller;

import com.example.hybridimageencryption.service.PdfReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Replaces {@code GenerateSecurityReportServlet}: produces the security-report PDF
 * attachment from the stored encryption reports.
 */
@Controller
public class ReportController {

    private final PdfReportService pdfReportService;

    public ReportController(PdfReportService pdfReportService) {
        this.pdfReportService = pdfReportService;
    }

    @GetMapping("/GenerateSecurityReportServlet")
    public ResponseEntity<byte[]> generate() throws Exception {

        byte[] pdf = pdfReportService.generateSecurityReport();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Security_Report.pdf");
        return new ResponseEntity<byte[]>(pdf, headers, HttpStatus.OK);
    }
}
