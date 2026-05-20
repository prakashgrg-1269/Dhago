package com.clothingstore.utilities;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Password hashing and verification utility using BCrypt.
 */
public class PasswordUtil {

    // Cost between 10 and 12 balances time complexity and robustness
    private static final int COST = 10;

    public static String getHashPassword(String inputPassword) {
        String salt = BCrypt.gensalt(COST);
        return BCrypt.hashpw(inputPassword, salt);
    }

    public static boolean checkPassword(String passwordTyped, String hashedPassword) {
        return BCrypt.checkpw(passwordTyped, hashedPassword);
    }
}
