/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.model;

/**
 *
 * @author Rangel
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DailyPunches {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");
    private static final String MISSING_CLOCK_OUT = "--:--";

    private final User user;
    private final LocalDate date;
    private final List<TimeRecord> punches;
    private final long workedMinutes;

    public DailyPunches(User user, LocalDate date, List<TimeRecord> punches, long workedMinutes) {
        this.user = user;
        this.date = date;
        this.punches = punches;
        this.workedMinutes = workedMinutes;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<TimeRecord> getPunches() {
        return punches;
    }

    public long getWorkedMinutes() {
        return workedMinutes;
    }

    public String getPunchesText() {
        StringBuilder text = new StringBuilder();

        for (int i = 0; i < punches.size(); i++) {
            TimeRecord punch = punches.get(i);
            String time = punch.getRecordedAt().format(TIME_FORMAT);

            if (punch.getType() == RecordType.CLOCK_IN) {
                if (text.length() > 0) {
                    text.append(", ");
                }
                text.append(time).append(" - ");
            } else {
                text.append(time);
            }
        }

        if (!punches.isEmpty()) {
            TimeRecord lastPunch = punches.get(punches.size() - 1);
            if (lastPunch.getType() == RecordType.CLOCK_IN) {
                text.append(MISSING_CLOCK_OUT);
            }
        }
        return text.toString();
    }
}