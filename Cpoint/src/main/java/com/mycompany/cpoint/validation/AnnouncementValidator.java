/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.validation;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.exception.ValidationException;
import com.mycompany.cpoint.model.Announcement;
import java.util.ArrayList;
import java.util.List;

public class AnnouncementValidator {

    public void validate(String title, String message) throws ValidationException {
        List<String> errors = new ArrayList<>();

        if (ValidationUtils.isBlank(title)) {
            errors.add("Enter the announcement title.");
        } else {
            int length = title.trim().length();
            if (length > Announcement.MAX_TITLE_LENGTH) {
                errors.add("The title must have at most " + Announcement.MAX_TITLE_LENGTH
                        + " characters (it has " + length + ").");
            }
        }

        if (ValidationUtils.isBlank(message)) {
            errors.add("Write the announcement message.");
        } else {
            int length = message.trim().length();
            if (length > Announcement.MAX_MESSAGE_LENGTH) {
                errors.add("The message must have at most " + Announcement.MAX_MESSAGE_LENGTH
                        + " characters (it has " + length + ").");
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}