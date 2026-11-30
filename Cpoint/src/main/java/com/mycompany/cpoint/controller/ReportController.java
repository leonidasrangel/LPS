/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.controller;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.dao.ProjectDAO;
import com.mycompany.cpoint.dao.TaskDAO;
import com.mycompany.cpoint.dao.TimeRecordDAO;
import com.mycompany.cpoint.dao.UserDAO;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.export.CsvExporter;
import com.mycompany.cpoint.export.PdfExporter;
import com.mycompany.cpoint.model.DailyPunches;
import com.mycompany.cpoint.model.EmployeeTaskSummary;
import com.mycompany.cpoint.model.HoursSummary;
import com.mycompany.cpoint.model.Project;
import com.mycompany.cpoint.model.ProjectStatusSummary;
import com.mycompany.cpoint.model.RecordType;
import com.mycompany.cpoint.model.Task;
import com.mycompany.cpoint.model.TimeRecord;
import com.mycompany.cpoint.model.User;
import java.io.File;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class ReportController {

    private static final int WORKDAYS_PER_WEEK = 5;
    private static final int MINUTES_PER_HOUR = 60;

    private static final String NOT_STARTED = "Not started";
    private static final String IN_PROGRESS = "In progress";
    private static final String COMPLETED = "Completed";

    private final UserDAO userDAO = new UserDAO();
    private final TimeRecordDAO timeRecordDAO = new TimeRecordDAO();
    private final TaskDAO taskDAO = new TaskDAO();
    private final ProjectDAO projectDAO = new ProjectDAO();
    private final CsvExporter csvExporter = new CsvExporter();
    private final PdfExporter pdfExporter = new PdfExporter();

    public List<User> listEmployees() throws DatabaseException {
        return userDAO.findAll();
    }

    public List<HoursSummary> buildMonthlyHoursReport(YearMonth month) throws DatabaseException {
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        List<User> users = userDAO.findAll();
        List<TimeRecord> records = timeRecordDAO.findInPeriodOldestFirst(start, end);
        int workdays = countWorkdaysUntilToday(month);

        List<HoursSummary> report = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            long expectedMinutes = workdays * minutesPerWorkday(user);
            long workedMinutes = calculateWorkedMinutes(user, records);
            report.add(new HoursSummary(user, expectedMinutes, workedMinutes));
        }
        return report;
    }

    private long minutesPerWorkday(User user) {
        return (long) user.getWeeklyHours() * MINUTES_PER_HOUR / WORKDAYS_PER_WEEK;
    }

    private int countWorkdaysUntilToday(YearMonth month) {
        LocalDate today = LocalDate.now();
        int workdays = 0;

        for (int day = 1; day <= month.lengthOfMonth(); day++) {
            LocalDate date = month.atDay(day);
            if (!date.isAfter(today) && isWorkday(date)) {
                workdays++;
            }
        }
        return workdays;
    }

    private boolean isWorkday(LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        return dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
    }

    private long calculateWorkedMinutes(User user, List<TimeRecord> records) {
        long workedMinutes = 0;
        LocalDateTime openClockIn = null;

        for (int i = 0; i < records.size(); i++) {
            TimeRecord record = records.get(i);
            boolean belongsToUser = record.getUser().getId() == user.getId();

            if (belongsToUser && record.getType() == RecordType.CLOCK_IN) {
                openClockIn = record.getRecordedAt();
            } else if (belongsToUser && openClockIn != null) {
                Duration interval = Duration.between(openClockIn, record.getRecordedAt());
                workedMinutes = workedMinutes + interval.toMinutes();
                openClockIn = null;
            }
        }
        return workedMinutes;
    }

    public List<EmployeeTaskSummary> buildTasksByEmployeeReport() throws DatabaseException {
        List<User> users = userDAO.findAll();
        List<Task> tasks = taskDAO.findAll();

        List<EmployeeTaskSummary> report = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            int notStarted = 0;
            int inProgress = 0;
            int completed = 0;

            for (int j = 0; j < tasks.size(); j++) {
                Task task = tasks.get(j);
                if (task.getMembers().contains(user)) {
                    if (NOT_STARTED.equals(task.getState())) {
                        notStarted++;
                    } else if (IN_PROGRESS.equals(task.getState())) {
                        inProgress++;
                    } else if (COMPLETED.equals(task.getState())) {
                        completed++;
                    }
                }
            }

            report.add(new EmployeeTaskSummary(user, notStarted, inProgress, completed));
        }
        return report;
    }

    public List<ProjectStatusSummary> buildProjectsByStatusReport() throws DatabaseException {
        List<Project> projects = projectDAO.findAll();
        String[] statuses = {NOT_STARTED, IN_PROGRESS, COMPLETED};

        List<ProjectStatusSummary> report = new ArrayList<>();
        for (int i = 0; i < statuses.length; i++) {
            List<String> projectNames = new ArrayList<>();

            for (int j = 0; j < projects.size(); j++) {
                Project project = projects.get(j);
                if (statuses[i].equals(project.getStatus())) {
                    projectNames.add(project.getName());
                }
            }

            report.add(new ProjectStatusSummary(statuses[i], projectNames));
        }
        return report;
    }

    public List<DailyPunches> buildMonthlyPunches(YearMonth month, User employee) throws DatabaseException {
        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        List<User> users;
        if (employee == null) {
            users = userDAO.findAll();
        } else {
            users = new ArrayList<>();
            users.add(employee);
        }
        List<TimeRecord> records = timeRecordDAO.findInPeriodOldestFirst(start, end);

        List<DailyPunches> lines = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            List<TimeRecord> dayPunches = new ArrayList<>();
            LocalDate currentDate = null;

            for (int j = 0; j < records.size(); j++) {
                TimeRecord record = records.get(j);
                if (record.getUser().getId() == user.getId()) {
                    LocalDate date = record.getRecordedAt().toLocalDate();
                    if (currentDate != null && !date.equals(currentDate)) {
                        lines.add(createDailyPunches(user, currentDate, dayPunches));
                        dayPunches = new ArrayList<>();
                    }
                    currentDate = date;
                    dayPunches.add(record);
                }
            }

            if (!dayPunches.isEmpty()) {
                lines.add(createDailyPunches(user, currentDate, dayPunches));
            }
        }
        return lines;
    }

    private DailyPunches createDailyPunches(User user, LocalDate date, List<TimeRecord> punches) {
        long workedMinutes = calculateWorkedMinutes(user, punches);
        return new DailyPunches(user, date, punches, workedMinutes);
    }

    public void exportToCsv(List<DailyPunches> lines, File file) throws IOException {
        csvExporter.writeMonthlyPunches(lines, file);
    }

    public void exportToPdf(List<DailyPunches> lines, YearMonth month, String employeeLabel, File file)
            throws IOException {
        pdfExporter.writeMonthlyPunches(lines, month, employeeLabel, file);
    }
}