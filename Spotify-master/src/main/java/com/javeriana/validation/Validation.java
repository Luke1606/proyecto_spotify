package com.javeriana.validation;

import java.util.UUID;
import java.util.regex.Pattern;

public class Validation {
    private static final String USERNAME_REGEX = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$"; // Contiene letras y números
    private static final Pattern USERNAME_PATTERN = Pattern.compile(USERNAME_REGEX);

    public boolean isValidUsername(String username) {
        return username != null
                && !username.trim().isEmpty()
                && USERNAME_PATTERN.matcher(username).matches();
    }

    public boolean isValidPassword(String password) {
        if (password == null || password.trim().isEmpty() || password.length() < 8 || password.length() > 10) {
            return false;
        }

        boolean hasUppercase = password.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecialChar = password.chars().anyMatch(ch -> "!@#$%^&*()-_=+[]{};:'\",.<>?/".indexOf(ch) >= 0);

        return hasUppercase && hasDigit && hasSpecialChar;
    }

    public static boolean isValidUUID(String songId) {
        try {
            UUID uuid = UUID.fromString(songId);
            return true; // Si se crea correctamente un UUID, es válido
        } catch (IllegalArgumentException e) {
            return false; // Si lanza una excepción, no es un UUID válido
        }
    }


    public boolean isValidAge(int age) {
        return age >= 14;
    }
}
