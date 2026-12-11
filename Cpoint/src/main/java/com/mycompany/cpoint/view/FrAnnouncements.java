/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cpoint.view;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.controller.AnnouncementController;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.exception.ValidationException;
import com.mycompany.cpoint.model.Announcement;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class FrAnnouncements extends javax.swing.JFrame {

    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AnnouncementController announcementController = new AnnouncementController();
    private List<Announcement> announcements = new ArrayList<>();

    public FrAnnouncements() {
        initComponents();
        Theme.card(pnlCard);
        Theme.title(lblTitleAnnouncements);
        Theme.subtitle(lblAnnouncementMessage);
        Theme.primary(btnPublish);
        Theme.section(pnlPublish);
        tblAnnouncements.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        TablePager.install(tblAnnouncements, "Search by title or author", 1, 2);
        txaAnnouncementMessage.setEditable(false);
        txaAnnouncementMessage.setLineWrap(true);
        txaAnnouncementMessage.setWrapStyleWord(true);
        txaNewMessage.setLineWrap(true);
        txaNewMessage.setWrapStyleWord(true);
        applyPermissions();
        refreshTable();
        Theme.fitWindow(this);
    }

    private void applyPermissions() {
        boolean administrator = announcementController.canManageAnnouncements();
        pnlPublish.setVisible(administrator);
        btnDelete.setVisible(administrator);
        pack();
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) tblAnnouncements.getModel();
        model.setRowCount(0);
        txaAnnouncementMessage.setText("");

        try {
            announcements = announcementController.listAnnouncements();
        } catch (DatabaseException ex) {
            announcements = new ArrayList<>();
            JOptionPane.showMessageDialog(this, "Error loading the announcements: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 0; i < announcements.size(); i++) {
            Announcement announcement = announcements.get(i);
            model.addRow(new Object[]{
                announcement.getPublishedAt().format(DATE_TIME_FORMAT),
                announcement.getTitle(),
                announcementController.getAuthorName(announcement)
            });
        }
    }

    private Announcement getSelectedAnnouncement() {
        int row = tblAnnouncements.getSelectedRow();
        if (row < 0) {
            return null;
        }
        return announcements.get(tblAnnouncements.convertRowIndexToModel(row));
    }

    private void showSelectedAnnouncement() {
        Announcement announcement = getSelectedAnnouncement();
        if (announcement == null) {
            txaAnnouncementMessage.setText("");
            return;
        }

        String text = announcement.getTitle() + "\n"
                + "Published by " + announcementController.getAuthorName(announcement)
                + " on " + announcement.getPublishedAt().format(DATE_TIME_FORMAT) + "\n\n"
                + announcement.getMessage();
        txaAnnouncementMessage.setText(text);
        txaAnnouncementMessage.setCaretPosition(0);
    }

    private void publishAnnouncement() {
        String title = txtNewTitle.getText();
        String message = txaNewMessage.getText();

        try {
            announcementController.publish(title, message);
        } catch (ValidationException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Announcement not published", JOptionPane.WARNING_MESSAGE);
            return;
        } catch (DatabaseException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        txtNewTitle.setText("");
        txaNewMessage.setText("");
        refreshTable();
        if (tblAnnouncements.getRowCount() > 0) {
            tblAnnouncements.setRowSelectionInterval(0, 0);
            showSelectedAnnouncement();
        }
        JOptionPane.showMessageDialog(this, "Announcement published. All users can read it now.",
                "Announcement published", JOptionPane.INFORMATION_MESSAGE);
    }

    private void deleteSelectedAnnouncement() {
        Announcement announcement = getSelectedAnnouncement();
        if (announcement == null) {
            JOptionPane.showMessageDialog(this, "Select an announcement in the table first.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int option = JOptionPane.showConfirmDialog(this,
                "Delete the announcement \"" + announcement.getTitle() + "\"?\n"
                + "The users will no longer see it.",
                "Confirm deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            announcementController.delete(announcement);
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
        lblTitleAnnouncements = new javax.swing.JLabel();
        scrAnnouncements = new javax.swing.JScrollPane();
        tblAnnouncements = new javax.swing.JTable();
        btnDelete = new javax.swing.JButton();
        lblAnnouncementMessage = new javax.swing.JLabel();
        scrAnnouncementMessage = new javax.swing.JScrollPane();
        txaAnnouncementMessage = new javax.swing.JTextArea();
        pnlPublish = new javax.swing.JPanel();
        lblNewTitle = new javax.swing.JLabel();
        txtNewTitle = new javax.swing.JTextField();
        lblNewMessage = new javax.swing.JLabel();
        scrNewMessage = new javax.swing.JScrollPane();
        txaNewMessage = new javax.swing.JTextArea();
        btnPublish = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        lblTitleAnnouncements.setText("Announcements");

        tblAnnouncements.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Published at", "Title", "Author"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAnnouncements.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAnnouncementsMouseClicked(evt);
            }
        });
        scrAnnouncements.setViewportView(tblAnnouncements);

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        lblAnnouncementMessage.setText("Message:");

        txaAnnouncementMessage.setColumns(20);
        txaAnnouncementMessage.setRows(5);
        scrAnnouncementMessage.setViewportView(txaAnnouncementMessage);

        pnlPublish.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "New announcement", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14), new java.awt.Color(0, 0, 0))); // NOI18N

        lblNewTitle.setText("Title:");

        lblNewMessage.setText("Message:");

        txaNewMessage.setColumns(20);
        txaNewMessage.setRows(5);
        scrNewMessage.setViewportView(txaNewMessage);

        btnPublish.setText("Publish");
        btnPublish.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPublishActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPublishLayout = new javax.swing.GroupLayout(pnlPublish);
        pnlPublish.setLayout(pnlPublishLayout);
        pnlPublishLayout.setHorizontalGroup(
            pnlPublishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPublishLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPublishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPublishLayout.createSequentialGroup()
                        .addComponent(lblNewTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtNewTitle))
                    .addGroup(pnlPublishLayout.createSequentialGroup()
                        .addComponent(lblNewMessage)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(scrNewMessage)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPublishLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnPublish)))
                .addContainerGap())
        );
        pnlPublishLayout.setVerticalGroup(
            pnlPublishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPublishLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPublishLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNewTitle)
                    .addComponent(txtNewTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNewMessage)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrNewMessage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnPublish)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlCardLayout = new javax.swing.GroupLayout(pnlCard);
        pnlCard.setLayout(pnlCardLayout);
        pnlCardLayout.setHorizontalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlPublish, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTitleAnnouncements, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addComponent(lblAnnouncementMessage)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlCardLayout.createSequentialGroup()
                        .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrAnnouncements, javax.swing.GroupLayout.DEFAULT_SIZE, 530, Short.MAX_VALUE)
                            .addComponent(scrAnnouncementMessage))
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        pnlCardLayout.setVerticalGroup(
            pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitleAnnouncements)
                .addGap(18, 18, 18)
                .addGroup(pnlCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrAnnouncements, javax.swing.GroupLayout.DEFAULT_SIZE, 284, Short.MAX_VALUE)
                    .addComponent(btnDelete))
                .addGap(18, 18, 18)
                .addComponent(lblAnnouncementMessage)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrAnnouncementMessage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pnlPublish, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void tblAnnouncementsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAnnouncementsMouseClicked
        showSelectedAnnouncement();
    }//GEN-LAST:event_tblAnnouncementsMouseClicked

    private void btnPublishActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPublishActionPerformed
        publishAnnouncement();
    }//GEN-LAST:event_btnPublishActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
         deleteSelectedAnnouncement();
    }//GEN-LAST:event_btnDeleteActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnPublish;
    private javax.swing.JLabel lblAnnouncementMessage;
    private javax.swing.JLabel lblNewMessage;
    private javax.swing.JLabel lblNewTitle;
    private javax.swing.JLabel lblTitleAnnouncements;
    private javax.swing.JPanel pnlCard;
    private javax.swing.JPanel pnlPublish;
    private javax.swing.JScrollPane scrAnnouncementMessage;
    private javax.swing.JScrollPane scrAnnouncements;
    private javax.swing.JScrollPane scrNewMessage;
    private javax.swing.JTable tblAnnouncements;
    private javax.swing.JTextArea txaAnnouncementMessage;
    private javax.swing.JTextArea txaNewMessage;
    private javax.swing.JTextField txtNewTitle;
    // End of variables declaration//GEN-END:variables
}
