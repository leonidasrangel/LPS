/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.util;

/**
 *
 * @author Rangel
 */
import com.mycompany.cpoint.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class UserFormat {

    private UserFormat() {
    }

    public static String formatNames(Collection<User> users) {
        List<User> list = new ArrayList<>(users);
        StringBuilder text = new StringBuilder();

        for (int i = 0; i < list.size(); i++) {
            User user = list.get(i);
            if (i > 0) {
                text.append(", ");
            }
            text.append(user.getFirstName()).append(" ").append(user.getLastName());
        }
        return text.toString();
    }
}