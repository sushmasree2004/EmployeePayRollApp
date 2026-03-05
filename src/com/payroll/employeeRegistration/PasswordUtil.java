package com.payroll.employeeRegistration;

/**
 * Utility class for password hashing.
 * For demo, we use simple hash (not secure).
 * Later can be replaced with BCrypt.
 */

public class PasswordUtil 
{
    public static String hash(String password) 
    {
        return Integer.toHexString(password.hashCode()); // simple demo hash
    }
}
