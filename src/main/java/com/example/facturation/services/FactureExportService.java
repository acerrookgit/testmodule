package com.example.facturation.services;

import com.example.facturation.models.Facture;
import com.example.facturation.repositories.FactureRepository;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.apache.poi.xwpf.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Optional;

@Service
public class FactureExportService {

    @Autowired
    private FactureRepository factureRepository;

    public byte[] generatePdf(Long factureId) throws IOException {
        Optional<Facture> optionalFacture = factureRepository.findById(factureId);
        if (optionalFacture.isEmpty()) {
            throw new RuntimeException("Facture non trouvée");
        }

        Facture facture = optionalFacture.get();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(outputStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);


        document.add(new Paragraph("Client: " + facture.getClient().getNom()));
        document.add(new Paragraph("Montant: " + facture.getMontant() + " €"));
        document.add(new Paragraph("Date: " + facture.getDateEmission()));

        document.close();
        return outputStream.toByteArray();
    }

    public byte[] generateWord(Long factureId) throws IOException {
        Optional<Facture> optionalFacture = factureRepository.findById(factureId);
        if (optionalFacture.isEmpty()) {
            throw new RuntimeException("Facture non trouvée");
        }

        Facture facture = optionalFacture.get();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        XWPFDocument document = new XWPFDocument();

        XWPFParagraph paragraph = document.createParagraph();
        XWPFRun run = paragraph.createRun();

        run.setText("Client: " + facture.getClient().getNom());
        run.addBreak();
        run.setText("Montant: " + facture.getMontant() + " €");
        run.addBreak();
        run.setText("Date: " + facture.getDateEmission());

        document.write(outputStream);
        document.close();
        return outputStream.toByteArray();
    }
}
