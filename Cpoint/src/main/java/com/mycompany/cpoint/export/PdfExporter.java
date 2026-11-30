/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.export;

/**
 *
 * @author Rangel
 */
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.mycompany.cpoint.model.DailyPunches;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.DurationFormat;
import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class PdfExporter {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("EEE", Locale.ENGLISH);
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
    private static final DateTimeFormatter ISSUED_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static final String[] HEADERS = {"Employee", "Date", "Day", "Punches", "Worked"};
    private static final float[] COLUMN_WIDTHS = {3f, 1.6f, 0.9f, 4.2f, 1.2f};
    private static final Color HEADER_COLOR = new Color(220, 220, 220);
    private static final Color TOTAL_COLOR = new Color(242, 242, 242);

    private final Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
    private final Font infoFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
    private final Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
    private final Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 9);
    private final Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);

    public void writeMonthlyPunches(List<DailyPunches> lines, YearMonth month, String employeeLabel,
            File file) throws IOException {
        Document document = new Document(PageSize.A4, 36, 36, 36, 36);

        try (FileOutputStream output = new FileOutputStream(file)) {
            PdfWriter.getInstance(document, output);
            document.open();
            addHeader(document, month, employeeLabel);
            document.add(createTable(lines));
            document.close();
        } catch (DocumentException ex) {
            throw new IOException("Could not create the PDF: " + ex.getMessage(), ex);
        }
    }

    private void addHeader(Document document, YearMonth month, String employeeLabel) {
        Paragraph title = new Paragraph("Cpoint - Monthly punches", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(12);
        document.add(title);

        String firstDay = month.atDay(1).format(DATE_FORMAT);
        String lastDay = month.atEndOfMonth().format(DATE_FORMAT);
        document.add(new Paragraph("Period: " + month.format(MONTH_FORMAT)
                + " (" + firstDay + " to " + lastDay + ")", infoFont));
        document.add(new Paragraph("Employee: " + employeeLabel, infoFont));

        Paragraph issued = new Paragraph("Issued on: " + LocalDateTime.now().format(ISSUED_FORMAT), infoFont);
        issued.setSpacingAfter(12);
        document.add(issued);
    }

    private PdfPTable createTable(List<DailyPunches> lines) {
        PdfPTable table = new PdfPTable(COLUMN_WIDTHS);
        table.setWidthPercentage(100);
        table.setHeaderRows(1);

        for (int i = 0; i < HEADERS.length; i++) {
            PdfPCell cell = new PdfPCell(new Phrase(HEADERS[i], headerFont));
            cell.setBackgroundColor(HEADER_COLOR);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setPadding(5);
            table.addCell(cell);
        }

        long employeeTotal = 0;
        for (int i = 0; i < lines.size(); i++) {
            DailyPunches line = lines.get(i);
            User user = line.getUser();
            String employeeName = user.getFirstName() + " " + user.getLastName();

            addCell(table, employeeName, Element.ALIGN_LEFT);
            addCell(table, line.getDate().format(DATE_FORMAT), Element.ALIGN_CENTER);
            addCell(table, line.getDate().format(DAY_FORMAT), Element.ALIGN_CENTER);
            addCell(table, line.getPunchesText(), Element.ALIGN_LEFT);
            addCell(table, DurationFormat.formatHours(line.getWorkedMinutes()), Element.ALIGN_CENTER);
            employeeTotal = employeeTotal + line.getWorkedMinutes();

            boolean lastLineOfEmployee = i == lines.size() - 1
                    || lines.get(i + 1).getUser().getId() != user.getId();
            if (lastLineOfEmployee) {
                addTotalRow(table, "Total worked - " + employeeName, employeeTotal);
                employeeTotal = 0;
            }
        }
        return table;
    }

    private void addCell(PdfPTable table, String text, int alignment) {
        PdfPCell cell = new PdfPCell(new Phrase(text, cellFont));
        cell.setHorizontalAlignment(alignment);
        cell.setPadding(4);
        table.addCell(cell);
    }

    private void addTotalRow(PdfPTable table, String label, long minutes) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, totalFont));
        labelCell.setColspan(HEADERS.length - 1);
        labelCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        labelCell.setBackgroundColor(TOTAL_COLOR);
        labelCell.setPadding(5);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(DurationFormat.formatHours(minutes), totalFont));
        valueCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        valueCell.setBackgroundColor(TOTAL_COLOR);
        valueCell.setPadding(5);
        table.addCell(valueCell);
    }
}
