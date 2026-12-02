/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.controller;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.dao.AnnouncementDAO;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.exception.ValidationException;
import com.mycompany.cpoint.model.Announcement;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.UserSession;
import com.mycompany.cpoint.validation.AnnouncementValidator;
import java.time.LocalDateTime;
import java.util.List;

public class AnnouncementController {

    private final AnnouncementDAO announcementDAO = new AnnouncementDAO();
    private final AnnouncementValidator announcementValidator = new AnnouncementValidator();

    public boolean canManageAnnouncements() {
        return UserSession.isAdmin();
    }

    public List<Announcement> listAnnouncements() throws DatabaseException {
        return announcementDAO.findAll();
    }

    public void publish(String title, String message) throws ValidationException, DatabaseException {
        checkAdministrator();
        announcementValidator.validate(title, message);

        Announcement announcement = new Announcement(UserSession.getCurrentUser(), title.trim(),
                message.trim(), LocalDateTime.now().withNano(0));
        announcementDAO.insert(announcement);
    }

    public void delete(Announcement announcement) throws DatabaseException {
        checkAdministrator();
        announcementDAO.delete(announcement.getId());
    }

    public String getAuthorName(Announcement announcement) {
        User author = announcement.getAuthor();
        return author.getFirstName() + " " + author.getLastName();
    }

    private void checkAdministrator() {
        if (!UserSession.isAdmin()) {
            throw new IllegalStateException("Only administrators can manage announcements.");
        }
    }
}