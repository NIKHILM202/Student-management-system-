package com.nikhil.sms.util;

public final class StudentValidator {
    private StudentValidator() { }

    public static boolean isValidName(String name) {
        return name != null && !name.isBlank() && name.trim().length() <= 100;
    }

    public static boolean isValidEmail(String email) {
        return email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                && email.length() <= 150;
    }

    public static boolean isValidCourse(String course) {
        return course != null && !course.isBlank() && course.trim().length() <= 100;
    }

    public static boolean isValidAge(int age) {
        return age >= 16 && age <= 100;
    }
}