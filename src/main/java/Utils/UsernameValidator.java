/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class UsernameValidator {

    // Regex rule: At least 8 chars, one upper, one lower, one digit, one special char
    private static final String USERNAME_PATTERN
            = "^(CE|CS)\\d{6}$";

    private static final Pattern pattern = Pattern.compile(USERNAME_PATTERN);

    /**
     * Validate password strength
     *
     * @param username the password input
     * @return true if valid, false otherwise
     */
    public static boolean isValid(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        return pattern.matcher(username).matches();
    }

    /**
     * Validate only basic length (if you want a simpler rule)
     */
    public static boolean isMinLength(String username, int length) {
        return username != null && username.length() >= length;
    }
}
