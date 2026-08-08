package com.tessera.utils;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.tessera.entity.CaseEvidence;
import com.tessera.entity.InvestigationCase;
import com.tessera.entity.TransactionLog;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.List;

public class PdfGeneratorUtil {

    public static byte[] generateSarPdf(InvestigationCase invCase) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter writer = PdfWriter.getInstance(document, baos);
            document.open();

            // Title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            Paragraph title = new Paragraph("Suspicious Activity Report (SAR)", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            // Case Details
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
            
            document.add(new Paragraph("Case Reference: " + invCase.getCaseReference(), headerFont));
            document.add(new Paragraph("Title: " + invCase.getTitle(), normalFont));
            document.add(new Paragraph("Status: " + invCase.getStatus(), normalFont));
            document.add(new Paragraph("Priority: " + invCase.getPriority(), normalFont));
            document.add(new Paragraph("Assigned To: " + invCase.getAssignedUser().getEmail(), normalFont));
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (invCase.getSarApprovedAt() != null) {
                document.add(new Paragraph("Approved At: " + invCase.getSarApprovedAt().format(formatter), normalFont));
            }
            document.add(Chunk.NEWLINE);

            // Evidences and Transactions
            document.add(new Paragraph("Case Evidences:", headerFont));
            document.add(Chunk.NEWLINE);

            for (CaseEvidence evidence : invCase.getEvidences()) {
                document.add(new Paragraph("Evidence Description: " + evidence.getDescription(), normalFont));
                
                // If it's a data URL image (from graph workspace), embed it
                if (evidence.getFileUrl() != null && evidence.getFileUrl().startsWith("data:image")) {
                    try {
                        String base64Image = evidence.getFileUrl().split(",")[1];
                        byte[] imageBytes = Base64.getDecoder().decode(base64Image);
                        Image image = Image.getInstance(imageBytes);
                        image.scaleToFit(500, 500);
                        image.setAlignment(Element.ALIGN_CENTER);
                        document.add(image);
                    } catch (Exception e) {
                        document.add(new Paragraph("[Image could not be rendered]"));
                    }
                } else if (evidence.getFileUrl() != null && !evidence.getFileUrl().isEmpty()) {
                    document.add(new Paragraph("File URL: " + evidence.getFileUrl(), normalFont));
                }

                // Table for tagged transactions
                List<TransactionLog> txs = evidence.getTaggedTransactions();
                if (txs != null && !txs.isEmpty()) {
                    document.add(Chunk.NEWLINE);
                    document.add(new Paragraph("Tagged Transactions for this Evidence:", headerFont));
                    document.add(Chunk.NEWLINE);

                    PdfPTable table = new PdfPTable(4);
                    table.setWidthPercentage(100);
                    
                    table.addCell(new PdfPCell(new Phrase("Date", headerFont)));
                    table.addCell(new PdfPCell(new Phrase("Reference", headerFont)));
                    table.addCell(new PdfPCell(new Phrase("Amount", headerFont)));
                    table.addCell(new PdfPCell(new Phrase("Type", headerFont)));

                    for (TransactionLog tx : txs) {
                        table.addCell(new Phrase(tx.getTxTimestamp().toString(), normalFont));
                        table.addCell(new Phrase(tx.getTransactionReference(), normalFont));
                        table.addCell(new Phrase(tx.getAmount().toString(), normalFont));
                        table.addCell(new Phrase("Transfer", normalFont));
                    }
                    document.add(table);
                }
                document.add(Chunk.NEWLINE);
            }

            document.close();
            
            // Add Hash Footer (we generate the PDF byte array, calculate hash, then we could ideally append it, 
            // but for simplicity we calculate the hash of the generated PDF in the service and send it as a header, 
            // or we generate it twice. Let's just generate it in memory and let the service handle the hash.)
            return baos.toByteArray();

        } catch (DocumentException | IOException e) {
            throw new RuntimeException("Error generating SAR PDF", e);
        }
    }
}
