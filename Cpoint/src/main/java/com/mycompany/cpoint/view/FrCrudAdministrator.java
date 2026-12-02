/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cpoint.view;

import com.mycompany.cpoint.controller.AuthController;
import com.mycompany.cpoint.controller.DashboardController;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.model.TimeRecord;
import com.mycompany.cpoint.model.User;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrCrudAdministrator extends javax.swing.JFrame {

    private static final String UNAVAILABLE = "-";
    private static final String PASSWORD_REQUESTS = "Password requests";
    private static final String FEEDBACK = "Feedback";
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final AuthController authController = new AuthController();
    private final DashboardController dashboardController = new DashboardController();

    private JFrame userScreen;
    private JFrame taskScreen;
    private JFrame projectScreen;
    private JFrame teamScreen;
    private JFrame viewTasksScreen;
    private JFrame viewProjectsScreen;
    private JFrame clockScreen;
    private JFrame reportsScreen;
    private JFrame passwordRequestsScreen;
    private JFrame feedbackScreen;
    private JFrame announcementsScreen;
    private ProfileMenu profileMenu;

    public FrCrudAdministrator() {
        initComponents();
        profileMenu = new ProfileMenu(this, lblIconUser);
        setLocationRelativeTo(null);
        refreshDashboardQuietly();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent evt) {
                refreshDashboardQuietly();
            }
        });
    }

    private void refreshDashboard() throws DatabaseException {
        lblNumberUsers.setText(String.valueOf(dashboardController.countUsers()));
        lblNumberTeam.setText(String.valueOf(dashboardController.countTeams()));
        lblNumberProjects.setText(String.valueOf(dashboardController.countProjects()));
        lblNumberTasks.setText(String.valueOf(dashboardController.countTasks()));

        List<TimeRecord> todayPunches = dashboardController.listTodayPunches();
        int workingNow = dashboardController.countWorkingNow(todayPunches);
        lblNumberWorkingNow.setText(String.valueOf(workingNow));
        showTodayPunches(todayPunches);

        long pendingRequests = dashboardController.countPasswordRequests();
        if (pendingRequests > 0) {
            btnPasswordRequests.setText(PASSWORD_REQUESTS + " (" + pendingRequests + ")");
        } else {
            btnPasswordRequests.setText(PASSWORD_REQUESTS);
        }

        long newFeedback = dashboardController.countNewFeedback();
        if (newFeedback > 0) {
            btnFeedback.setText(FEEDBACK + " (" + newFeedback + ")");
        } else {
            btnFeedback.setText(FEEDBACK);
        }
    }

    private void showTodayPunches(List<TimeRecord> todayPunches) {
        DefaultTableModel model = (DefaultTableModel) tblTodayPunches.getModel();
        model.setRowCount(0);

        for (int i = 0; i < todayPunches.size(); i++) {
            TimeRecord punch = todayPunches.get(i);
            User user = punch.getUser();
            model.addRow(new Object[]{
                user.getFirstName() + " " + user.getLastName(),
                punch.getRecordedAt().format(TIME_FORMAT),
                punch.getType()
            });
        }
    }

    private void refreshDashboardQuietly() {
        try {
            refreshDashboard();
        } catch (DatabaseException ex) {
            showDashboardUnavailable();
        }
    }

    private void showDashboardUnavailable() {
        lblNumberUsers.setText(UNAVAILABLE);
        lblNumberTeam.setText(UNAVAILABLE);
        lblNumberProjects.setText(UNAVAILABLE);
        lblNumberTasks.setText(UNAVAILABLE);
        lblNumberWorkingNow.setText(UNAVAILABLE);
        btnPasswordRequests.setText(PASSWORD_REQUESTS);
        btnFeedback.setText(FEEDBACK);

        DefaultTableModel model = (DefaultTableModel) tblTodayPunches.getModel();
        model.setRowCount(0);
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

    private void closeOpenScreens() {
        JFrame[] screens = {userScreen, taskScreen, projectScreen, teamScreen,
            viewTasksScreen, viewProjectsScreen, clockScreen, reportsScreen, passwordRequestsScreen,
            feedbackScreen, announcementsScreen};

        for (int i = 0; i < screens.length; i++) {
            if (screens[i] != null) {
                screens[i].dispose();
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMainPanel = new javax.swing.JPanel();
        pnlDashboard = new javax.swing.JPanel();
        lblTitlePanelAdm = new javax.swing.JLabel();
        lblIconUser = new javax.swing.JLabel();
        pnlUsers = new javax.swing.JPanel();
        lblIconUsers = new javax.swing.JLabel();
        lblNumberUsers = new javax.swing.JLabel();
        lblCaptionUsers = new javax.swing.JLabel();
        pnlTasks = new javax.swing.JPanel();
        lblIconTask = new javax.swing.JLabel();
        lblNumberTasks = new javax.swing.JLabel();
        lblCaptionTasks = new javax.swing.JLabel();
        pnlProjects = new javax.swing.JPanel();
        lblIconProjects = new javax.swing.JLabel();
        lblNumberProjects = new javax.swing.JLabel();
        lblCaptionProjects = new javax.swing.JLabel();
        pnlUsersGroup = new javax.swing.JPanel();
        lblIconUsersGroup = new javax.swing.JLabel();
        lblNumberTeam = new javax.swing.JLabel();
        lblCaptionTeams = new javax.swing.JLabel();
        pnlWorkingNow = new javax.swing.JPanel();
        lblIconWorkingNow = new javax.swing.JLabel();
        lblNumberWorkingNow = new javax.swing.JLabel();
        lblCaptionWorkingNow = new javax.swing.JLabel();
        lblTodayPunches = new javax.swing.JLabel();
        scrTodayPunches = new javax.swing.JScrollPane();
        tblTodayPunches = new javax.swing.JTable();
        pnlPanelCrud = new javax.swing.JPanel();
        lblIcon = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnRegisterUser = new javax.swing.JButton();
        btnRegisterTask = new javax.swing.JButton();
        btnRegisterProject = new javax.swing.JButton();
        btnRegisterTeam = new javax.swing.JButton();
        btnViewProjects = new javax.swing.JButton();
        btnViewTasks = new javax.swing.JButton();
        btnSignOut = new javax.swing.JButton();
        btnClockInOut = new javax.swing.JButton();
        btnReports = new javax.swing.JButton();
        btnPasswordRequests = new javax.swing.JButton();
        btnFeedback = new javax.swing.JButton();
        btnAnnouncements = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        lblTitlePanelAdm.setFont(new java.awt.Font("Arial Narrow", 1, 36)); // NOI18N
        lblTitlePanelAdm.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitlePanelAdm.setText("Panel Administrator");
        lblTitlePanelAdm.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblIconUser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblIconUser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/usuario-do-circulo (3).png"))); // NOI18N
        lblIconUser.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        pnlUsers.setBackground(new java.awt.Color(204, 204, 204));
        pnlUsers.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        lblIconUsers.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/usuario-do-circulo (3).png"))); // NOI18N

        lblNumberUsers.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        lblNumberUsers.setForeground(new java.awt.Color(0, 0, 0));
        lblNumberUsers.setText("28");

        lblCaptionUsers.setForeground(new java.awt.Color(51, 51, 51));
        lblCaptionUsers.setText("Users");

        javax.swing.GroupLayout pnlUsersLayout = new javax.swing.GroupLayout(pnlUsers);
        pnlUsers.setLayout(pnlUsersLayout);
        pnlUsersLayout.setHorizontalGroup(
            pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUsersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNumberUsers)
                    .addComponent(lblCaptionUsers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(lblIconUsers))
        );
        pnlUsersLayout.setVerticalGroup(
            pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUsersLayout.createSequentialGroup()
                        .addComponent(lblCaptionUsers)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblNumberUsers))
                    .addGroup(pnlUsersLayout.createSequentialGroup()
                        .addComponent(lblIconUsers)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pnlTasks.setBackground(new java.awt.Color(204, 204, 204));
        pnlTasks.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        pnlTasks.setAlignmentX(1.0F);
        pnlTasks.setAlignmentY(1.0F);

        lblIconTask.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/nota.png"))); // NOI18N

        lblNumberTasks.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        lblNumberTasks.setForeground(new java.awt.Color(0, 0, 0));
        lblNumberTasks.setText("100");

        lblCaptionTasks.setForeground(new java.awt.Color(51, 51, 51));
        lblCaptionTasks.setText("Tasks");

        javax.swing.GroupLayout pnlTasksLayout = new javax.swing.GroupLayout(pnlTasks);
        pnlTasks.setLayout(pnlTasksLayout);
        pnlTasksLayout.setHorizontalGroup(
            pnlTasksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTasksLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTasksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTasksLayout.createSequentialGroup()
                        .addComponent(lblCaptionTasks)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblIconTask))
                    .addGroup(pnlTasksLayout.createSequentialGroup()
                        .addComponent(lblNumberTasks)
                        .addGap(0, 58, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlTasksLayout.setVerticalGroup(
            pnlTasksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTasksLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlTasksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIconTask)
                    .addComponent(lblCaptionTasks))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNumberTasks)
                .addContainerGap())
        );

        pnlProjects.setBackground(new java.awt.Color(204, 204, 204));
        pnlProjects.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        pnlProjects.setAlignmentX(1.0F);
        pnlProjects.setAlignmentY(1.0F);

        lblIconProjects.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/projeto-de-diagrama.png"))); // NOI18N

        lblNumberProjects.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        lblNumberProjects.setForeground(new java.awt.Color(0, 0, 0));
        lblNumberProjects.setText("36");

        lblCaptionProjects.setForeground(new java.awt.Color(51, 51, 51));
        lblCaptionProjects.setText("Projects");

        javax.swing.GroupLayout pnlProjectsLayout = new javax.swing.GroupLayout(pnlProjects);
        pnlProjects.setLayout(pnlProjectsLayout);
        pnlProjectsLayout.setHorizontalGroup(
            pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProjectsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlProjectsLayout.createSequentialGroup()
                        .addComponent(lblCaptionProjects)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                        .addComponent(lblIconProjects))
                    .addGroup(pnlProjectsLayout.createSequentialGroup()
                        .addComponent(lblNumberProjects)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlProjectsLayout.setVerticalGroup(
            pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProjectsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlProjectsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIconProjects)
                    .addComponent(lblCaptionProjects))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNumberProjects)
                .addContainerGap())
        );

        pnlUsersGroup.setBackground(new java.awt.Color(204, 204, 204));
        pnlUsersGroup.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        pnlUsersGroup.setAlignmentX(1.0F);
        pnlUsersGroup.setAlignmentY(1.0F);

        lblIconUsersGroup.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/users-group.png"))); // NOI18N

        lblNumberTeam.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        lblNumberTeam.setForeground(new java.awt.Color(0, 0, 0));
        lblNumberTeam.setText("9");

        lblCaptionTeams.setForeground(new java.awt.Color(51, 51, 51));
        lblCaptionTeams.setText("Teams");

        javax.swing.GroupLayout pnlUsersGroupLayout = new javax.swing.GroupLayout(pnlUsersGroup);
        pnlUsersGroup.setLayout(pnlUsersGroupLayout);
        pnlUsersGroupLayout.setHorizontalGroup(
            pnlUsersGroupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsersGroupLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUsersGroupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUsersGroupLayout.createSequentialGroup()
                        .addComponent(lblCaptionTeams)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                        .addComponent(lblIconUsersGroup))
                    .addGroup(pnlUsersGroupLayout.createSequentialGroup()
                        .addComponent(lblNumberTeam)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlUsersGroupLayout.setVerticalGroup(
            pnlUsersGroupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUsersGroupLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlUsersGroupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIconUsersGroup)
                    .addComponent(lblCaptionTeams))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNumberTeam)
                .addContainerGap())
        );

        pnlWorkingNow.setBackground(new java.awt.Color(204, 204, 204));
        pnlWorkingNow.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        pnlWorkingNow.setAlignmentX(1.0F);
        pnlWorkingNow.setAlignmentY(1.0F);

        lblIconWorkingNow.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/relogio-nove.png"))); // NOI18N

        lblNumberWorkingNow.setFont(new java.awt.Font("Arial Black", 1, 12)); // NOI18N
        lblNumberWorkingNow.setForeground(new java.awt.Color(0, 0, 0));
        lblNumberWorkingNow.setText("100");

        lblCaptionWorkingNow.setForeground(new java.awt.Color(51, 51, 51));
        lblCaptionWorkingNow.setText("Working now");

        javax.swing.GroupLayout pnlWorkingNowLayout = new javax.swing.GroupLayout(pnlWorkingNow);
        pnlWorkingNow.setLayout(pnlWorkingNowLayout);
        pnlWorkingNowLayout.setHorizontalGroup(
            pnlWorkingNowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlWorkingNowLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlWorkingNowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlWorkingNowLayout.createSequentialGroup()
                        .addComponent(lblCaptionWorkingNow)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblIconWorkingNow))
                    .addGroup(pnlWorkingNowLayout.createSequentialGroup()
                        .addComponent(lblNumberWorkingNow)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlWorkingNowLayout.setVerticalGroup(
            pnlWorkingNowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlWorkingNowLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlWorkingNowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIconWorkingNow)
                    .addComponent(lblCaptionWorkingNow))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNumberWorkingNow)
                .addContainerGap())
        );

        lblTodayPunches.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        lblTodayPunches.setText("Today's punches");

        tblTodayPunches.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "User", "Time", "Type"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrTodayPunches.setViewportView(tblTodayPunches);

        javax.swing.GroupLayout pnlDashboardLayout = new javax.swing.GroupLayout(pnlDashboard);
        pnlDashboard.setLayout(pnlDashboardLayout);
        pnlDashboardLayout.setHorizontalGroup(
            pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrTodayPunches)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDashboardLayout.createSequentialGroup()
                        .addComponent(lblTitlePanelAdm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblIconUser, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlDashboardLayout.createSequentialGroup()
                        .addGroup(pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlDashboardLayout.createSequentialGroup()
                                .addComponent(pnlProjects, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pnlUsersGroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pnlUsers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pnlTasks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pnlWorkingNow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblTodayPunches))
                        .addGap(0, 13, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlDashboardLayout.setVerticalGroup(
            pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDashboardLayout.createSequentialGroup()
                .addGroup(pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTitlePanelAdm, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                    .addComponent(lblIconUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(55, 55, 55)
                .addGroup(pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlProjects, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(pnlUsersGroup, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlTasks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlUsers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlWorkingNow, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(lblTodayPunches)
                .addGap(18, 18, 18)
                .addComponent(scrTodayPunches, javax.swing.GroupLayout.DEFAULT_SIZE, 463, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnlPanelCrud.setBackground(new java.awt.Color(204, 204, 204));
        pnlPanelCrud.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/mycompany/cpoint/resources/logoTest.jpg"))); // NOI18N
        lblIcon.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnRegisterUser.setText("Register User");
        btnRegisterUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterUserActionPerformed(evt);
            }
        });

        btnRegisterTask.setText("Register Task");
        btnRegisterTask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterTaskActionPerformed(evt);
            }
        });

        btnRegisterProject.setText("Register Project");
        btnRegisterProject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterProjectActionPerformed(evt);
            }
        });

        btnRegisterTeam.setText("Register Team");
        btnRegisterTeam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterTeamActionPerformed(evt);
            }
        });

        btnViewProjects.setText("View Projects");
        btnViewProjects.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewProjectsActionPerformed(evt);
            }
        });

        btnViewTasks.setText("View Tasks");
        btnViewTasks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewTasksActionPerformed(evt);
            }
        });

        btnSignOut.setText("Sign out");
        btnSignOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignOutActionPerformed(evt);
            }
        });

        btnClockInOut.setText("Clock In/Out");
        btnClockInOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClockInOutActionPerformed(evt);
            }
        });

        btnReports.setText("Reports");
        btnReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportsActionPerformed(evt);
            }
        });

        btnPasswordRequests.setText("Password requests");
        btnPasswordRequests.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPasswordRequestsActionPerformed(evt);
            }
        });

        btnFeedback.setText("Feedback");
        btnFeedback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFeedbackActionPerformed(evt);
            }
        });

        btnAnnouncements.setText("Announcements");
        btnAnnouncements.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnnouncementsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPanelCrudLayout = new javax.swing.GroupLayout(pnlPanelCrud);
        pnlPanelCrud.setLayout(pnlPanelCrudLayout);
        pnlPanelCrudLayout.setHorizontalGroup(
            pnlPanelCrudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPanelCrudLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPanelCrudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnViewTasks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlPanelCrudLayout.createSequentialGroup()
                        .addGroup(pnlPanelCrudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblIcon)
                            .addComponent(btnRegisterProject, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegisterUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegisterTask, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegisterTeam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnViewProjects, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSignOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnClockInOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPasswordRequests, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnFeedback, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAnnouncements, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 1, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnlPanelCrudLayout.setVerticalGroup(
            pnlPanelCrudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPanelCrudLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIcon)
                .addGap(40, 40, 40)
                .addComponent(btnDashboard)
                .addGap(76, 76, 76)
                .addComponent(btnRegisterUser)
                .addGap(18, 18, 18)
                .addComponent(btnRegisterTask)
                .addGap(18, 18, 18)
                .addComponent(btnRegisterProject)
                .addGap(18, 18, 18)
                .addComponent(btnRegisterTeam)
                .addGap(18, 18, 18)
                .addComponent(btnViewTasks)
                .addGap(18, 18, 18)
                .addComponent(btnViewProjects)
                .addGap(18, 18, 18)
                .addComponent(btnClockInOut)
                .addGap(18, 18, 18)
                .addComponent(btnReports)
                .addGap(18, 18, 18)
                .addComponent(btnPasswordRequests)
                .addGap(18, 18, 18)
                .addComponent(btnFeedback)
                .addGap(18, 18, 18)
                .addComponent(btnAnnouncements)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSignOut)
                .addContainerGap())
        );

        javax.swing.GroupLayout pnlMainPanelLayout = new javax.swing.GroupLayout(pnlMainPanel);
        pnlMainPanel.setLayout(pnlMainPanelLayout);
        pnlMainPanelLayout.setHorizontalGroup(
            pnlMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlPanelCrud, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlMainPanelLayout.setVerticalGroup(
            pnlMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainPanelLayout.createSequentialGroup()
                        .addComponent(pnlDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(pnlPanelCrud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlMainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSignOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignOutActionPerformed
        int answer = JOptionPane.showConfirmDialog(this, "Do you want to sign out?",
                "Sign out", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        authController.logout();
        closeOpenScreens();
        new FrLogin().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnSignOutActionPerformed

    private void btnRegisterUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterUserActionPerformed
        if (isClosed(userScreen)) {
            userScreen = new FrRegisterUser();
            userScreen.setLocationRelativeTo(this);
        }
        showScreen(userScreen);
    }//GEN-LAST:event_btnRegisterUserActionPerformed

    private void btnRegisterTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterTaskActionPerformed
        if (isClosed(taskScreen)) {
            taskScreen = new FrRegisterTask();
            taskScreen.setLocationRelativeTo(this);
        }
        showScreen(taskScreen);
    }//GEN-LAST:event_btnRegisterTaskActionPerformed

    private void btnRegisterProjectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterProjectActionPerformed
        if (isClosed(projectScreen)) {
            projectScreen = new FrRegisterProject();
            projectScreen.setLocationRelativeTo(this);
        }
        showScreen(projectScreen);
    }//GEN-LAST:event_btnRegisterProjectActionPerformed

    private void btnRegisterTeamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterTeamActionPerformed
        if (isClosed(teamScreen)) {
            teamScreen = new FrRegisterTeam();
            teamScreen.setLocationRelativeTo(this);
        }
        showScreen(teamScreen);
    }//GEN-LAST:event_btnRegisterTeamActionPerformed

    private void btnViewTasksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewTasksActionPerformed
        if (isClosed(viewTasksScreen)) {
            viewTasksScreen = new FrViewTasks();
            viewTasksScreen.setLocationRelativeTo(this);
        }
        showScreen(viewTasksScreen);
    }//GEN-LAST:event_btnViewTasksActionPerformed

    private void btnViewProjectsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewProjectsActionPerformed
        if (isClosed(viewProjectsScreen)) {
            viewProjectsScreen = new FrViewProjects();
            viewProjectsScreen.setLocationRelativeTo(this);
        }
        showScreen(viewProjectsScreen);
    }//GEN-LAST:event_btnViewProjectsActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        try {
            refreshDashboard();
        } catch (DatabaseException ex) {
            showDashboardUnavailable();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnClockInOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClockInOutActionPerformed
        if (isClosed(clockScreen)) {
            clockScreen = new FrClockInOut(true);
            clockScreen.setLocationRelativeTo(this);
        }
        showScreen(clockScreen);
    }//GEN-LAST:event_btnClockInOutActionPerformed

    private void btnReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportsActionPerformed
        if (isClosed(reportsScreen)) {
            reportsScreen = new FrReports();
            reportsScreen.setLocationRelativeTo(this);
        }
        showScreen(reportsScreen);
    }//GEN-LAST:event_btnReportsActionPerformed

    private void btnPasswordRequestsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPasswordRequestsActionPerformed
        if (isClosed(passwordRequestsScreen)) {
            passwordRequestsScreen = new FrPasswordRequests();
            passwordRequestsScreen.setLocationRelativeTo(this);
        }
        showScreen(passwordRequestsScreen);
    }//GEN-LAST:event_btnPasswordRequestsActionPerformed

    private void btnFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFeedbackActionPerformed
        if (isClosed(feedbackScreen)) {
            feedbackScreen = new FrFeedback();
            feedbackScreen.setLocationRelativeTo(this);
        }
        showScreen(feedbackScreen);

    }//GEN-LAST:event_btnFeedbackActionPerformed

    private void btnAnnouncementsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnnouncementsActionPerformed
        if (isClosed(announcementsScreen)) {
            announcementsScreen = new FrAnnouncements();
            announcementsScreen.setLocationRelativeTo(this);
        }
        showScreen(announcementsScreen);
    }//GEN-LAST:event_btnAnnouncementsActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnnouncements;
    private javax.swing.JButton btnClockInOut;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnFeedback;
    private javax.swing.JButton btnPasswordRequests;
    private javax.swing.JButton btnRegisterProject;
    private javax.swing.JButton btnRegisterTask;
    private javax.swing.JButton btnRegisterTeam;
    private javax.swing.JButton btnRegisterUser;
    private javax.swing.JButton btnReports;
    private javax.swing.JButton btnSignOut;
    private javax.swing.JButton btnViewProjects;
    private javax.swing.JButton btnViewTasks;
    private javax.swing.JLabel lblCaptionProjects;
    private javax.swing.JLabel lblCaptionTasks;
    private javax.swing.JLabel lblCaptionTeams;
    private javax.swing.JLabel lblCaptionUsers;
    private javax.swing.JLabel lblCaptionWorkingNow;
    private javax.swing.JLabel lblIcon;
    private javax.swing.JLabel lblIconProjects;
    private javax.swing.JLabel lblIconTask;
    private javax.swing.JLabel lblIconUser;
    private javax.swing.JLabel lblIconUsers;
    private javax.swing.JLabel lblIconUsersGroup;
    private javax.swing.JLabel lblIconWorkingNow;
    private javax.swing.JLabel lblNumberProjects;
    private javax.swing.JLabel lblNumberTasks;
    private javax.swing.JLabel lblNumberTeam;
    private javax.swing.JLabel lblNumberUsers;
    private javax.swing.JLabel lblNumberWorkingNow;
    private javax.swing.JLabel lblTitlePanelAdm;
    private javax.swing.JLabel lblTodayPunches;
    private javax.swing.JPanel pnlDashboard;
    private javax.swing.JPanel pnlMainPanel;
    private javax.swing.JPanel pnlPanelCrud;
    private javax.swing.JPanel pnlProjects;
    private javax.swing.JPanel pnlTasks;
    private javax.swing.JPanel pnlUsers;
    private javax.swing.JPanel pnlUsersGroup;
    private javax.swing.JPanel pnlWorkingNow;
    private javax.swing.JScrollPane scrTodayPunches;
    private javax.swing.JTable tblTodayPunches;
    // End of variables declaration//GEN-END:variables
}
