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
import com.mycompany.cpoint.exception.DatabaseException;
import com.mycompany.cpoint.model.PasswordResetRequest;
import java.security.SecureRandom;
import java.util.List;

public class PasswordResetController {

    private static final String PASSWORD_CHARACTERS
            = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";
    private static final int TEMPORARY_PASSWORD_LENGTH = 8;

    private final PasswordResetRequestDAO requestDAO = new PasswordResetRequestDAO();
    private final SecureRandom random = new SecureRandom();

    public List<PasswordResetRequest> listPendingRequests() throws DatabaseException {
        return requestDAO.findPending();
    }

    public String resetPassword(PasswordResetRequest request) throws DatabaseException {
        String temporaryPassword = generateTemporaryPassword();
        requestDAO.resolve(request.getId(), temporaryPassword);
        return temporaryPassword;
    }

    public void dismissRequest(PasswordResetRequest request) throws DatabaseException {
        requestDAO.resolve(request.getId(), null);
    }

    private String generateTemporaryPassword() {
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < TEMPORARY_PASSWORD_LENGTH; i++) {
            int index = random.nextInt(PASSWORD_CHARACTERS.length());
            password.append(PASSWORD_CHARACTERS.charAt(index));
        }
        return password.toString();
    }
}