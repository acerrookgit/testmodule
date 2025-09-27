package com.example.facturation.controllers;

import com.example.facturation.services.FactureExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/factures/export")
public class FactureExportController {

    @Autowired
    private FactureExportService factureExportService;

    @GetMapping("/{id}/export/pdf")
    public ResponseEntity<byte[]> exportFacturePdf(@PathVariable Long id) throws IOException {
        byte[] pdfData = factureExportService.generatePdf(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=facture_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfData);
    }

    @GetMapping("/{id}/export/word")
    public ResponseEntity<byte[]> exportFactureWord(@PathVariable Long id) throws IOException {
        byte[] wordData = factureExportService.generateWord(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=facture_" + id + ".docx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(wordData);
    }
}

