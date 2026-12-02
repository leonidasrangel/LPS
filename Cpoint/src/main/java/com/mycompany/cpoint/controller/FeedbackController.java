/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.controller;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.dao.FeedbackDAO;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.exception.ValidationException;
import com.mycompany.cpoint.model.Feedback;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.UserSession;
import com.mycompany.cpoint.validation.FeedbackValidator;
import java.time.LocalDateTime;
import java.util.List;

public class FeedbackController {

    private static final String ANONYMOUS = "Anonymous";
    private static final String STATUS_NEW = "New";
    private static final String STATUS_READ = "Read";

    private final FeedbackDAO feedbackDAO = new FeedbackDAO();
    private final FeedbackValidator feedbackValidator = new FeedbackValidator();

    public String[] getCategories() {
        return Feedback.getCategories();
    }

    public void sendFeedback(String category, String message, boolean anonymous)
            throws ValidationException, DatabaseException {
        User author = getLoggedUser();
        feedbackValidator.validate(category, message);

        Feedback feedback = new Feedback(author, category, message.trim(), anonymous,
                LocalDateTime.now().withNano(0));
        feedbackDAO.insert(feedback);
    }

    public List<Feedback> listMyFeedback() throws DatabaseException {
        return feedbackDAO.findByUser(getLoggedUser().getId());
    }

    public List<Feedback> listAllFeedback() throws DatabaseException {
        return feedbackDAO.findAll();
    }

    public void markAsRead(Feedback feedback) throws DatabaseException {
        if (feedback.isRead()) {
            return;
        }
        feedbackDAO.markAsRead(feedback.getId());
    }

    public String getAuthorName(Feedback feedback) {
        if (feedback.isAnonymous()) {
            return ANONYMOUS;
        }
        User author = feedback.getUser();
        return author.getFirstName() + " " + author.getLastName();
    }

    public String getStatus(Feedback feedback) {
        if (feedback.isRead()) {
            return STATUS_READ;
        }
        return STATUS_NEW;
    }

    private User getLoggedUser() {
        User user = UserSession.getCurrentUser();
        if (user == null) {
            throw new IllegalStateException("No user is logged in.");
        }
        return user;
    }
}