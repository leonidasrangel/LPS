/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cpoint.view;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.controller.ReportController;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.model.DailyPunches;
import com.mycompany.cpoint.model.HoursSummary;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.DurationFormat;
import java.io.File;
import java.io.IOException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class FrReports extends javax.swing.JFrame {

    private static final DateTimeFormatter MONTH_FORMAT
            = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
    private static final String ALL_EMPLOYEES = "All employees";
    private static final String FORMAT_PDF = "PDF";
    private static final String FORMAT_CSV = "CSV";

    private final ReportController reportController = new ReportController();
    private YearMonth selectedMonth = YearMonth.now();
    private List<User> employees = new ArrayList<>();

    private JFrame tasksReportScreen;
    private JFrame projectsReportScreen;

    public FrReports() {
        initComponents();
        Theme.card(pnlCard);
        Theme.title(lblTitleReports);
        Theme.subtitle(lblMonth);
        Theme.primary(btnExport);
        TablePager.install(tblHours, "Search by employee", 0);
        loadEmployees();
        loadReport();
        Theme.fitWindow(this);
    }

    private void loadReport() {
        lblMonth.setText(selectedMonth.format(MONTH_FORMAT));

        DefaultTableModel model = (DefaultTableModel) tblHours.getModel();
        model.setRowCount(0);

        List<HoursSummary> report;
        try {
            report = reportController.buildMonthlyHoursReport(selectedMonth);
        } catch (DatabaseException ex) {
            JOptionPane.showMessageDialog(this, "Error loading the report: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 0; i < report.size(); i++) {
            HoursSummary summary = report.get(i);
            User user = summary.getUser();
            model.addRow(new Object[]{
                user.getFirstName() + " " + user.getLastName(),
                user.getDepartment(),
                user.getWeeklyHours() + "h",
                DurationFormat.formatHours(summary.getExpectedMinutes()),
                DurationFormat.formatHours(summary.getWorkedMinutes()),
                DurationFormat.formatBalance(summary.getBalanceMinutes())
            });
        }
    }

    private void loadEmployees() {
        cmbEmployee.removeAllItems();
        cmbEmployee.addItem(ALL_EMPLOYEES);

        try {
            employees = reportController.listEmployees();
        } catch (DatabaseException ex) {
            employees = new ArrayList<>();
            JOptionPane.showMessageDialog(this, "Error loading employees: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 0; i < employees.size(); i++) {
            User employee = employees.get(i);
            cmbEmployee.addItem(employee.getFirstName() + " " + employee.getLastName());
        }
    }

    private User getSelectedEmployee() {
        int index = cmbEmployee.getSelectedIndex();
        if (index <= 0) {
            return null;
        }
        return employees.get(index - 1);
    }

    private void exportPunches() {
        User employee = getSelectedEmployee();

        List<DailyPunches> lines;
        try {
            lines = reportController.buildMonthlyPunches(selectedMonth, employee);
        } catch (DatabaseException ex) {
            JOptionPane.showMessageDialog(this, "Error loading the punches: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (lines.isEmpty()) {
            JOptionPane.showMessageDialog(this, "There are no punches to export in "
                    + selectedMonth.format(MONTH_FORMAT) + ".",
                    "Export punches", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String format = askFormat();
        if (format == null) {
            return;
        }

        File file = chooseFile(format, employee);
        if (file == null) {
            return;
        }

        try {
            if (FORMAT_PDF.equals(format)) {
                String employeeLabel = (String) cmbEmployee.getSelectedItem();
                reportController.exportToPdf(lines, selectedMonth, employeeLabel, file);
            } else {
                reportController.exportToCsv(lines, file);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "File saved:\n" + file.getAbsolutePath(),
                "Export punches", JOptionPane.INFORMATION_MESSAGE);
    }

    private String askFormat() {
        String[] options = {FORMAT_PDF, FORMAT_CSV, "Cancel"};
        int choice = JOptionPane.showOptionDialog(this, "Choose the file format:", "Export punches",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == 0) {
            return FORMAT_PDF;
        }
        if (choice == 1) {
            return FORMAT_CSV;
        }
        return null;
    }

    private File chooseFile(String format, User employee) {
        String extension = format.toLowerCase();
        String suggestedName = "punches-" + selectedMonth;
        if (employee != null) {
            suggestedName = suggestedName + "-" + employee.getUsername();
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save punches as " + format);
        chooser.setFileFilter(new FileNameExtensionFilter(format + " files (*." + extension + ")", extension));
        chooser.setSelectedFile(new File(suggestedName + "." + extension));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith("." + extension)) {
            file = new File(file.getParentFile(), file.getName() + "." + extension);
        }

        if (file.exists()) {
            int answer = JOptionPane.showConfirmDialog(this,
                    "The file " + file.getName() + " already exists. Replace it?",
                    "Export punches", JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION) {
                return null;
            }
        }
        return file;
    }

    private boolean isClosed(JFrame screen) {
        if (screen == null) {
            return true;
        }
        return !screen.isDisplayable();
    }

    private void showScreen(JFrame screen) {
        screen.setVisible(true);
        screen.toFront();
    }

    @Override
    public void dispose() {
        JFrame[] screens = {tasksReportScreen, projectsReportScreen};

        for (int i = 0; i < screens.length; i++) {
            if (screens[i] != null) {
                screens[i].dispose();
            }
        }
        super.dispose();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        pnlCard = new javax.swing.JPanel();
        lblTitleReports = new javax.swing.JLabel();
        btnNextMonth = new javax.swing.JButton();
        lblMonth = new javax.swing.JLabel();
        btnPreviousMonth = new javax.swing.JButton();
        scrHours = new javax.swing.JScrollPane();
        tblHours = new javax.swing.JTable();
        btnTasksReport = new javax.swing.JButton();
        btnProjectsReport = new javax.swing.JButton();
        lblEmployee = new javax.swing.JLabel();
        cmbEmployee = new javax.swing.JComboBox<>();
        btnExport = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        lblTitleReports.setText("Hours Worked");

        btnNextMonth.setText("Next >");
        btnNextMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextMonthActionPerformed(evt);
            }
        });

        lblMonth.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMonth.setText("Month");

        btnPreviousMonth.setText("< Previous");
        btnPreviousMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPreviousMonthActionPerformed(evt);
            }
        });

        tblHours.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Employee", "Department", "Weekly hours", "Expected", "Worked", "Balance"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrHours.setViewportView(tblHours);

        btnTasksReport.setText("Tasks by employee");
        btnTasksReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTasksReportActionPerformed(evt);
            }
        });

        btnProjectsReport.setText("Projects by status");
        btnProjectsReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProjectsReportActionPerformed(evt);
            }
        });

        lblEmployee.setText("Employee:");

        btnExport.setText("Export");
        btnExport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCardLayout = new javax.swing.GroupLayout(pnlCard);
        pnlCard.setLayout(pnlCardLayout);
        pnlCardLayout.setHorizontalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlCardLayout.createSequentialGroup()
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnExport))
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(scrHours)
                            .addComponent(lblTitleReports, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 626, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlCardLayout.createSequentialGroup()
                                .addComponent(btnPreviousMonth)
                                .addGap(18, 18, 18)
                                .addComponent(lblMonth, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(btnNextMonth))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlCardLayout.createSequentialGroup()
                                .addComponent(btnTasksReport)
                                .addGap(18, 18, 18)
                                .addComponent(btnProjectsReport)
                                .addGap(18, 18, 18)
                                .addComponent(lblEmployee)
                                .addGap(18, 18, 18)
                                .addComponent(cmbEmployee, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        pnlCardLayout.setVerticalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitleReports)
                .addGap(28, 28, 28)
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNextMonth)
                    .addComponent(btnPreviousMonth)
                    .addComponent(lblMonth))
                .addGap(18, 18, 18)
                .addComponent(scrHours, javax.swing.GroupLayout.DEFAULT_SIZE, 344, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTasksReport)
                    .addComponent(btnProjectsReport)
                    .addComponent(lblEmployee)
                    .addComponent(cmbEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnExport)
                .addContainerGap())
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(16, 16, 16, 16);
        getContentPane().add(pnlCard, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPreviousMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPreviousMonthActionPerformed
        selectedMonth = selectedMonth.minusMonths(1);
        loadReport();
    }//GEN-LAST:event_btnPreviousMonthActionPerformed

    private void btnNextMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextMonthActionPerformed
        selectedMonth = selectedMonth.plusMonths(1);
        loadReport();
    }//GEN-LAST:event_btnNextMonthActionPerformed

    private void btnTasksReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTasksReportActionPerformed
        if (isClosed(tasksReportScreen)) {
            tasksReportScreen = new FrTasksReport();
            tasksReportScreen.setLocationRelativeTo(this);
        }
        showScreen(tasksReportScreen);
    }//GEN-LAST:event_btnTasksReportActionPerformed

    private void btnProjectsReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProjectsReportActionPerformed
        if (isClosed(projectsReportScreen)) {
            projectsReportScreen = new FrProjectsReport();
            projectsReportScreen.setLocationRelativeTo(this);
        }
        showScreen(projectsReportScreen);
    }//GEN-LAST:event_btnProjectsReportActionPerformed

    private void btnExportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportActionPerformed
        exportPunches();
    }//GEN-LAST:event_btnExportActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExport;
    private javax.swing.JButton btnNextMonth;
    private javax.swing.JButton btnPreviousMonth;
    private javax.swing.JButton btnProjectsReport;
    private javax.swing.JButton btnTasksReport;
    private javax.swing.JComboBox<String> cmbEmployee;
    private javax.swing.JLabel lblEmployee;
    private javax.swing.JLabel lblMonth;
    private javax.swing.JLabel lblTitleReports;
    private javax.swing.JPanel pnlCard;
    private javax.swing.JScrollPane scrHours;
    private javax.swing.JTable tblHours;
    // End of variables declaration//GEN-END:variables
}
