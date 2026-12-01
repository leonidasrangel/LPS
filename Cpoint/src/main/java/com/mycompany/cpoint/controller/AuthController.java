/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.controller;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.dao.PasswordResetRequestDAO;
import com.mycompany.cpoint.dao.UserDAO;
import com.mycompany.cpoint.exception.AuthenticationException;
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.exception.ValidationException;
import com.mycompany.cpoint.model.PasswordResetRequest;
import com.mycompany.cpoint.model.User;
import com.mycompany.cpoint.util.LoginMemory;
import com.mycompany.cpoint.util.UserSession;
import com.mycompany.cpoint.validation.UserValidator;
import com.mycompany.cpoint.validation.ValidationUtils;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AuthController {

    private static final String INVALID_CREDENTIALS = "Invalid email/username or password.";

    private final UserDAO userDAO = new UserDAO();
    private final PasswordResetRequestDAO passwordResetRequestDAO = new PasswordResetRequestDAO();
    private final UserValidator userValidator = new UserValidator();

    public User login(String login, String password, boolean remember)
            throws ValidationException, AuthenticationException, DatabaseException {
        UserSession.end();
        validateInput(login, password);

        String typedLogin = login.trim();
        User user = findByLogin(typedLogin);

        if (user == null || !passwordMatches(password, user.getPassword())) {
            throw new AuthenticationException(INVALID_CREDENTIALS);
        }

        if (remember) {
            LoginMemory.remember(typedLogin);
        } else {
            LoginMemory.forget();
        }

        UserSession.start(user);
        return user;
    }

    public void logout() {
        UserSession.end();
    }

    public String getRememberedLogin() {
        return LoginMemory.getRememberedLogin();
    }

    public void requestPasswordReset(String login) throws ValidationException, DatabaseException {
        if (ValidationUtils.isBlank(login)) {
            throw new ValidationException(List.of("Enter your email or username."));
        }

        User user = findByLogin(login.trim());
        if (user == null) {
            return;
        }
        if (passwordResetRequestDAO.hasPendingRequest(user.getId())) {
            return;
        }

        PasswordResetRequest request = new PasswordResetRequest(user, LocalDateTime.now().withNano(0));
        passwordResetRequestDAO.insert(request);
    }

    public void changePassword(String currentPassword, String newPassword, String confirmation)
            throws ValidationException, DatabaseException {
        User sessionUser = UserSession.getCurrentUser();
        if (sessionUser == null) {
            throw new IllegalStateException("No user is logged in.");
        }

        userValidator.validatePasswordChange(currentPassword, newPassword, confirmation);

        User storedUser = userDAO.findById(sessionUser.getId());
        if (storedUser == null) {
            throw new DatabaseException("Your user was not found in the database.");
        }
        if (!passwordMatches(currentPassword, storedUser.getPassword())) {
            throw new ValidationException(List.of("The current password is incorrect."));
        }

        userDAO.updatePassword(storedUser.getId(), newPassword);
        sessionUser.setPassword(newPassword);
    }

    private User findByLogin(String typedLogin) throws DatabaseException {
        User user = userDAO.findByEmail(typedLogin);
        if (user == null) {
            user = userDAO.findByUsername(typedLogin);
        }
        return user;
    }

    private void validateInput(String login, String password) throws ValidationException {
        List<String> errors = new ArrayList<>();

        if (ValidationUtils.isBlank(login)) {
            errors.add("Enter your email or username.");
        }
        if (ValidationUtils.isBlank(password)) {
            errors.add("Enter your password.");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }

    private boolean passwordMatches(String typedPassword, String storedPassword) {
        return storedPassword != null && storedPassword.equals(typedPassword);
    }
}