package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.entity.User;
import com.skillforge.skillgap_analyzer.repository.UserRepository;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/certificate")
@CrossOrigin("*")
public class CertificateController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/download/{email}")
    public ResponseEntity<byte[]> downloadCertificate(
            @PathVariable String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (user.getCoins() < 500) {
            return ResponseEntity.badRequest().body(null);
        }

        try {

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            Document document =
                    new Document(PageSize.A4, 40, 40, 40, 40);

            PdfWriter writer =
                    PdfWriter.getInstance(document, out);

            document.open();

            // ================= BORDER =================
            PdfContentByte canvas =
                    writer.getDirectContent();

            Rectangle rect =
                    new Rectangle(36, 36, 559, 806);

            rect.setBorder(Rectangle.BOX);
            rect.setBorderWidth(3);

            canvas.rectangle(rect);

            // ================= FONTS =================
            Font titleFont =
                    new Font(Font.FontFamily.HELVETICA,
                            32, Font.BOLD);

            Font nameFont =
                    new Font(Font.FontFamily.HELVETICA,
                            26, Font.BOLD);

            Font bodyFont =
                    new Font(Font.FontFamily.HELVETICA,
                            16);

            Font footerFont =
                    new Font(Font.FontFamily.HELVETICA,
                            12, Font.ITALIC);

            // ================= BRAND =================
            Paragraph brand =
                    new Paragraph("SkillGap Analyzer",
                            new Font(Font.FontFamily.HELVETICA,
                                    20, Font.BOLD));

            brand.setAlignment(Element.ALIGN_CENTER);
            brand.setSpacingAfter(20);

            document.add(brand);

            // ================= TITLE =================
            Paragraph title =
                    new Paragraph("Certificate of Achievement",
                            titleFont);

            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(25);

            document.add(title);

            // ================= BODY =================
            Paragraph p1 =
                    new Paragraph("This certificate is proudly presented to",
                            bodyFont);

            p1.setAlignment(Element.ALIGN_CENTER);
            p1.setSpacingAfter(12);

            document.add(p1);

            // ================= NAME =================
            Paragraph name =
                    new Paragraph(user.getName(), nameFont);

            name.setAlignment(Element.ALIGN_CENTER);
            name.setSpacingAfter(20);

            document.add(name);

            // ================= CONTENT =================
            Paragraph p2 =
                    new Paragraph(
                            "For successfully completing the\n"
                                    + "SkillGap Analyzer Coding Arena Program\n"
                                    + "and earning "
                                    + user.getCoins()
                                    + " coins",
                            bodyFont
                    );

            p2.setAlignment(Element.ALIGN_CENTER);
            p2.setSpacingAfter(35);

            document.add(p2);

            // ================= DATE =================
            Paragraph date =
                    new Paragraph(
                            "Issued On: " + LocalDate.now(),
                            bodyFont
                    );

            date.setAlignment(Element.ALIGN_CENTER);
            date.setSpacingAfter(40);

            document.add(date);

            // ================= SIGNATURE =================
            PdfPTable table =
                    new PdfPTable(2);

            table.setWidthPercentage(80);
            table.setSpacingBefore(40);

            PdfPCell c1 =
                    new PdfPCell(
                            new Phrase("____________________\nInstructor",
                                    bodyFont));

            PdfPCell c2 =
                    new PdfPCell(
                            new Phrase("____________________\nDirector",
                                    bodyFont));

            c1.setBorder(Rectangle.NO_BORDER);
            c2.setBorder(Rectangle.NO_BORDER);

            c1.setHorizontalAlignment(Element.ALIGN_CENTER);
            c2.setHorizontalAlignment(Element.ALIGN_CENTER);

            table.addCell(c1);
            table.addCell(c2);

            document.add(table);

            // ================= FOOTER =================
            Paragraph footer =
                    new Paragraph(
                            "SkillGap Analyzer Learning Platform © 2026",
                            footerFont);

            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(30);

            document.add(footer);

            document.close();

            byte[] pdf = out.toByteArray();

            HttpHeaders headers = new HttpHeaders();

            headers.setContentType(MediaType.APPLICATION_PDF);

            headers.setContentDisposition(
                    ContentDisposition
                            .builder("attachment")
                            .filename("SkillGapAnalyzer-Certificate.pdf")
                            .build()
            );

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdf);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body(null);
        }
    }
}