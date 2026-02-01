package com.javeriana.validation;

import java.util.regex.Pattern;

public class Validation 
{
    private static final String NAME_REGEX = "^[A-Za-z]+$"; // Contiene letras
    private static final Pattern NAME_PATTERN = Pattern.compile(NAME_REGEX);
    private static final String WORD_REGEX = "^[A-Za-z0-9\\s]+$"; // Contiene letras y/o números con espacios
    private static final Pattern WORD_PATTERN = Pattern.compile(WORD_REGEX);

    public static boolean isValidName(String name) 
    {
        return !isNullOrEmpty(name) && NAME_PATTERN.matcher(name).matches();
    }

    public static boolean isValidPassword(String password) 
    {
        if (isNullOrEmpty(password) || password.length() < 8 || password.length() > 20)
            return false;

        boolean hasUppercase = password.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecialChar = password.chars().anyMatch(ch -> "!@#$%^&*()-_=+[]{};:'\",.<>?/".indexOf(ch) >= 0);

        return hasUppercase && hasDigit && hasSpecialChar;
    }

    public static boolean isValidWord(String word)
    {
        return !isNullOrEmpty(word) && WORD_PATTERN.matcher(word).matches();
    }

    public static boolean isNullOrEmpty(String word)
    {
        return word == null || word.trim().isEmpty();
    }

    public static boolean isValidAge(int age) 
    {
        return age >= 14;
    }
}
