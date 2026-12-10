package com.nikhil.sms.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentValidatorTest {
    @Test
    void acceptsValidName() {
        assertTrue(StudentValidator.isValidName("Nikhil"));
    }

    @Test
    void rejectsBlankName() {
        assertFalse(StudentValidator.isValidName("  "));
    }

    @Test
    void acceptsValidEmail() {
        assertTrue(StudentValidator.isValidEmail("nikhil@example.com"));
    }

    @Test
    void rejectsInvalidEmail() {
        assertFalse(StudentValidator.isValidEmail("not-an-email"));
    }

    @Test
    void acceptsAgeWithinRange() {
        assertTrue(StudentValidator.isValidAge(20));
    }

    @Test
    void rejectsAgeOutsideRange() {
        assertFalse(StudentValidator.isValidAge(12));
    }

    @Test
    void acceptsValidCourse() {
        assertTrue(StudentValidator.isValidCourse("Computer Science"));
    }
}
