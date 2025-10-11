package com.noobinsystemdesign.authservice.utils;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class PasswordUtils {
    public static String generatePasswordHash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public static boolean isPasswordMatched(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }
}
