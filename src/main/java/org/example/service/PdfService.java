package org.example.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.example.model.Product;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.awt.Color;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    public void exportToA4Pdf(HttpServletResponse response, List<Product> products) throws IOException {

        Document document = new Document(PageSize.A4, 30, 30, 20, 20);
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        BaseFont baseFont = BaseFont.createFont("C:\\Windows\\Fonts\\arial.ttf", "Cp1254", BaseFont.EMBEDDED);

        Font titleFont = new Font(baseFont, 16, Font.BOLD, Color.BLACK);
        Font headerFont = new Font(baseFont, 10, Font.BOLD, Color.BLACK);
        Font bodyFont = new Font(baseFont, 9, Font.NORMAL, Color.BLACK);
        Font footerFont = new Font(baseFont, 9, Font.ITALIC, Color.BLACK);
        Font infoFont = new Font(baseFont, 9, Font.NORMAL, Color.BLACK);


        Paragraph title = new Paragraph("ES EMİN BAHARAT TOPTAN FİYAT LİSTESİ", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(15);
        document.add(title);





        PdfPTable infoTable = new PdfPTable(4);
        infoTable.setWidthPercentage(100);
        infoTable.setWidths(new float[] {4.0f, 2.0f, 2.0f, 2.0f});
        infoTable.setSpacingAfter(20);


        Paragraph addressPara = new Paragraph("Adres: ", infoFont);
        PdfPCell addressCell = new PdfPCell(addressPara);
        addressCell.setBorder(Rectangle.NO_BORDER);
        addressCell.setHorizontalAlignment(Element.ALIGN_LEFT);
        infoTable.addCell(addressCell);


        Paragraph tel1Para = new Paragraph("Telefon 1 : ", infoFont);
        PdfPCell tel1Cell = new PdfPCell(tel1Para);
        tel1Cell.setBorder(Rectangle.NO_BORDER);
        tel1Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        infoTable.addCell(tel1Cell);


        Paragraph tel2Para = new Paragraph("Telefon 2 : ", infoFont);
        PdfPCell tel2Cell = new PdfPCell(tel2Para);
        tel2Cell.setBorder(Rectangle.NO_BORDER);
        tel2Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        infoTable.addCell(tel2Cell);


        Paragraph tel3Para = new Paragraph("Telefon 3 : ", infoFont);
        PdfPCell tel3Cell = new PdfPCell(tel3Para);
        tel3Cell.setBorder(Rectangle.NO_BORDER);
        tel3Cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        infoTable.addCell(tel3Cell);

        document.add(infoTable);



        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new float[] {1.0f, 4.7f, 1.5f, 0.4f, 1.0f, 4.7f, 1.5f});

        Color borderColor = Color.BLACK;


        String[] headers = {"No", "Ürün Adı", "Fiyat", "", "No", "Ürün Adı", "Fiyat"};
        for (int i = 0; i < headers.length; i++) {
            PdfPCell cell = new PdfPCell(new Paragraph(headers[i], headerFont));
            if (i == 3) {
                cell.setBorder(Rectangle.NO_BORDER);
            } else {
                cell.setBorderColor(borderColor);
                cell.setPadding(4);
                cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                if (i == 0 || i == 2 || i == 4 || i == 6) {
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                } else {
                    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
                }
            }
            table.addCell(cell);
        }

        int totalProducts = products.size();
        int mid = (totalProducts + 1) / 2;


        for (int i = 0; i < mid; i++) {

            Product leftProduct = products.get(i);

            PdfPCell idCellLeft = new PdfPCell(new Paragraph(String.valueOf(i + 1), bodyFont));
            styleDataCell(idCellLeft, borderColor, Element.ALIGN_CENTER);
            table.addCell(idCellLeft);

            PdfPCell nameCellLeft = new PdfPCell(new Paragraph(leftProduct.getProductName(), bodyFont));
            styleDataCell(nameCellLeft, borderColor, Element.ALIGN_LEFT);
            table.addCell(nameCellLeft);

            String priceTextLeft = (leftProduct.getPrice() != null) ? leftProduct.getPrice() + " TL" : "—";
            PdfPCell priceCellLeft = new PdfPCell(new Paragraph(priceTextLeft, bodyFont));
            styleDataCell(priceCellLeft, borderColor, Element.ALIGN_CENTER);
            table.addCell(priceCellLeft);


            PdfPCell spacerCell = new PdfPCell(new Paragraph("", bodyFont));
            spacerCell.setBorder(Rectangle.NO_BORDER);
            table.addCell(spacerCell);


            int rightIndex = mid + i;
            if (rightIndex < totalProducts) {
                Product rightProduct = products.get(rightIndex);

                PdfPCell idCellRight = new PdfPCell(new Paragraph(String.valueOf(rightIndex + 1), bodyFont));
                styleDataCell(idCellRight, borderColor, Element.ALIGN_CENTER);
                table.addCell(idCellRight);

                PdfPCell nameCellRight = new PdfPCell(new Paragraph(rightProduct.getProductName(), bodyFont));
                styleDataCell(nameCellRight, borderColor, Element.ALIGN_LEFT);
                table.addCell(nameCellRight);

                String priceTextRight = (rightProduct.getPrice() != null) ? rightProduct.getPrice() + " TL" : "—";
                PdfPCell priceCellRight = new PdfPCell(new Paragraph(priceTextRight, bodyFont));
                styleDataCell(priceCellRight, borderColor, Element.ALIGN_CENTER);
                table.addCell(priceCellRight);
            } else {
                PdfPCell empty1 = new PdfPCell(new Paragraph("", bodyFont)); empty1.setBorder(Rectangle.NO_BORDER); table.addCell(empty1);
                PdfPCell empty2 = new PdfPCell(new Paragraph("", bodyFont)); empty2.setBorder(Rectangle.NO_BORDER); table.addCell(empty2);
                PdfPCell empty3 = new PdfPCell(new Paragraph("", bodyFont)); empty3.setBorder(Rectangle.NO_BORDER); table.addCell(empty3);
            }
        }

        document.add(table);


        Paragraph footer = new Paragraph("\n* Fiyatlarımıza KDV dahildir.", footerFont);
        footer.setAlignment(Element.ALIGN_LEFT);
        document.add(footer);

        document.close();
    }

    private void styleDataCell(PdfPCell cell, Color border, int align) {
        cell.setBorderColor(border);
        cell.setPadding(3);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setHorizontalAlignment(align);
    }
}