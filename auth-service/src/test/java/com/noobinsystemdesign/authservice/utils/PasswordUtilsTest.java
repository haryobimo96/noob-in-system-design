package com.noobinsystemdesign.authservice.utils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PasswordUtilsTest {
    private final String password = "abc123";

    @Test
    @DisplayName("Password should match if compared to a same previously hashed password")
    void passwordShouldMatchIfSamePasswordUsed() {
        String hashedPassword = PasswordUtils.generatePasswordHash(password);
        assertTrue(PasswordUtils.isPasswordMatched(password, hashedPassword));
    }

    @Test
    @DisplayName("Password should not match if compared to a wrong password")
    void passwordShouldNotMatchIfDifferentPasswordUsed() {
        String hashedPassword = PasswordUtils.generatePasswordHash(password);
        String wrongPassword = "wrong!!";
        assertFalse(PasswordUtils.isPasswordMatched(wrongPassword, hashedPassword));
    }
}
