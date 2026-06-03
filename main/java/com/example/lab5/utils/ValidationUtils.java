package com.example.lab5.utils;

public class ValidationUtils {

    public static boolean isValidEmail(String email) {
        return email.matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches(
            "^(03|05|07|08|09)[0-9]{8}$"
        );
    }
}