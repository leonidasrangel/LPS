/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.export;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.model.DailyPunches;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.DurationFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class CsvExporter {

    private static final String SEPARATOR = ";";
    private static final String LINE_BREAK = "\r\n";
    private static final char BYTE_ORDER_MARK = '\uFEFF';
    private static final String HEADER = "Employee;Department;Date;Day;Punches;Worked";

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("EEE", Locale.ENGLISH);

    public void writeMonthlyPunches(List<DailyPunches> lines, File file) throws IOException {
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            writer.write(BYTE_ORDER_MARK);
            writer.write(HEADER + LINE_BREAK);

            for (int i = 0; i < lines.size(); i++) {
                DailyPunches line = lines.get(i);
                User user = line.getUser();

                writer.write(escape(user.getFirstName() + " " + user.getLastName()) + SEPARATOR
                        + escape(user.getDepartment()) + SEPARATOR
                        + line.getDate().format(DATE_FORMAT) + SEPARATOR
                        + line.getDate().format(DAY_FORMAT) + SEPARATOR
                        + escape(line.getPunchesText()) + SEPARATOR
                        + DurationFormat.formatHours(line.getWorkedMinutes())
                        + LINE_BREAK);
            }
        }
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(SEPARATOR) || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}