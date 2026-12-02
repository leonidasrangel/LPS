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
import com.mycompany.cpoint.model.Feedback;
import java.util.ArrayList;
import java.util.List;

public class FeedbackValidator {

    public void validate(String category, String message) throws ValidationException {
        List<String> errors = new ArrayList<>();

        if (!Feedback.isValidCategory(category)) {
            errors.add("Select the feedback category.");
        }

        if (ValidationUtils.isBlank(message)) {
            errors.add("Write your feedback message.");
        } else {
            int length = message.trim().length();
            if (length > Feedback.MAX_MESSAGE_LENGTH) {
                errors.add("The message must have at most " + Feedback.MAX_MESSAGE_LENGTH
                        + " characters (it has " + length + ").");
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}