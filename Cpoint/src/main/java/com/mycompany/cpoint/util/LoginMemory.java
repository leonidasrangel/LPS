/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cpoint.util;

/**
 *
 * @author Rangel
 */
import java.util.prefs.Preferences;

public final class LoginMemory {

    private static final String REMEMBERED_LOGIN_KEY = "rememberedLogin";

    private static final Preferences PREFERENCES = Preferences.userNodeForPackage(LoginMemory.class);

    private LoginMemory() {
    }

    public static String getRememberedLogin() {
        return PREFERENCES.get(REMEMBERED_LOGIN_KEY, "");
    }

    public static void remember(String login) {
        PREFERENCES.put(REMEMBERED_LOGIN_KEY, login);
    }

    public static void forget() {
        PREFERENCES.remove(REMEMBERED_LOGIN_KEY);
    }
}