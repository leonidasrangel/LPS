/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cpoint.view;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.controller.PasswordResetController;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.model.PasswordResetRequest;
import com.mycompany.cpoint.model.User;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class FrPasswordRequests extends javax.swing.JFrame {

    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final PasswordResetController passwordResetController = new PasswordResetController();
    private List<PasswordResetRequest> requests = new ArrayList<>();

    public FrPasswordRequests() {
        initComponents();
        Theme.card(pnlCard);
        Theme.title(lblTitlePasswordRequests);
        Theme.primary(btnResetPassword);
        tblRequests.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        TablePager.install(tblRequests, "Search by name or username", 0, 1);
        refreshTable();
        Theme.fitWindow(this);
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) tblRequests.getModel();
        model.setRowCount(0);

        try {
            requests = passwordResetController.listPendingRequests();
        } catch (DatabaseException ex) {
            requests = new ArrayList<>();
            JOptionPane.showMessageDialog(this, "Error loading the requests: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 0; i < requests.size(); i++) {
            PasswordResetRequest request = requests.get(i);
            User user = request.getUser();
            model.addRow(new Object[]{
                user.getFirstName() + " " + user.getLastName(),
                user.getUsername(),
                user.getEmail(),
                request.getRequestedAt().format(DATE_TIME_FORMAT)
            });
        }
    }

    private PasswordResetRequest getSelectedRequest() {
        int row = tblRequests.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a request in the table first.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return requests.get(tblRequests.convertRowIndexToModel(row));
    }

    private void resetSelectedPassword() {
        PasswordResetRequest request = getSelectedRequest();
        if (request == null) {
            return;
        }

        User user = request.getUser();
        String employeeName = user.getFirstName() + " " + user.getLastName();
        int answer = JOptionPane.showConfirmDialog(this,
                "Generate a temporary password for " + employeeName + "?",
                "Reset password", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        String temporaryPassword;
        try {
            temporaryPassword = passwordResetController.resetPassword(request);
        } catch (DatabaseException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        refreshTable();
        showTemporaryPassword(employeeName, temporaryPassword);
    }

    private void showTemporaryPassword(String employeeName, String temporaryPassword) {
        JTextField txtTemporaryPassword = new JTextField(temporaryPassword);
        txtTemporaryPassword.setEditable(false);

        Object[] message = {
            "Temporary password for " + employeeName + ":",
            txtTemporaryPassword,
            "Give it to the employee and ask them to change it",
            "in the profile menu (Change password)."
        };
        JOptionPane.showMessageDialog(this, message, "Password reset", JOptionPane.INFORMATION_MESSAGE);
    }

    private void dismissSelectedRequest() {
        PasswordResetRequest request = getSelectedRequest();
        if (request == null) {
            return;
        }

        User user = request.getUser();
        int answer = JOptionPane.showConfirmDialog(this,
                "Dismiss the request from " + user.getFirstName() + " " + user.getLastName()
                + " without changing the password?",
                "Dismiss request", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            passwordResetController.dismissRequest(request);
        } catch (DatabaseException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        refreshTable();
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
        lblTitlePasswordRequests = new javax.swing.JLabel();
        scrRequests = new javax.swing.JScrollPane();
        tblRequests = new javax.swing.JTable();
        btnResetPassword = new javax.swing.JButton();
        btnDismiss = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        lblTitlePasswordRequests.setText("Password requests");

        tblRequests.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Employee", "Username", "Email", "Requested at"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrRequests.setViewportView(tblRequests);

        btnResetPassword.setText("Reset password");
        btnResetPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetPasswordActionPerformed(evt);
            }
        });

        btnDismiss.setText("Dismiss");
        btnDismiss.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDismissActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCardLayout = new javax.swing.GroupLayout(pnlCard);
        pnlCard.setLayout(pnlCardLayout);
        pnlCardLayout.setHorizontalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitlePasswordRequests, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addComponent(scrRequests, javax.swing.GroupLayout.DEFAULT_SIZE, 467, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnResetPassword, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDismiss, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        pnlCardLayout.setVerticalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitlePasswordRequests)
                .addGap(18, 18, 18)
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrRequests, javax.swing.GroupLayout.DEFAULT_SIZE, 324, Short.MAX_VALUE)
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addComponent(btnResetPassword)
                        .addGap(18, 18, 18)
                        .addComponent(btnDismiss)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(16, 16, 16, 16);
        getContentPane().add(pnlCard, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnResetPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetPasswordActionPerformed
        resetSelectedPassword();
    }//GEN-LAST:event_btnResetPasswordActionPerformed

    private void btnDismissActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDismissActionPerformed
        dismissSelectedRequest();
    }//GEN-LAST:event_btnDismissActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDismiss;
    private javax.swing.JButton btnResetPassword;
    private javax.swing.JLabel lblTitlePasswordRequests;
    private javax.swing.JPanel pnlCard;
    private javax.swing.JScrollPane scrRequests;
    private javax.swing.JTable tblRequests;
    // End of variables declaration//GEN-END:variables
}
