package com.brainbuddy.app.utils;

import java.util.Locale;

public final class Validation {
    private Validation() {}

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean validEmail(String email) {
        return email != null && email.toLowerCase(Locale.US).matches("[a-z0-9._%+-]+@(?:ssuet\\.edu\\.pk|gmail\\.com)");
    }

    public static boolean validPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean validMemberLimit(int max) {
        return max >= 2 && max <= 50;
    }
}
