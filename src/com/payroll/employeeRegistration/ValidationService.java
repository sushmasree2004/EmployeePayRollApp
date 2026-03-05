package com.payroll.employeeRegistration;



import java.util.regex.Pattern;

/**
 * ValidationService validates user inputs using RegEx.
 */
public class ValidationService {

    public boolean validateEmployeeId(String empId) {
        return Pattern.matches("^EMP-\\d{4}$", empId);
    }

    public boolean validateEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email);
    }

    public boolean validatePhone(String phone) {
        return Pattern.matches("^[6-9]\\d{9}$", phone);
    }

    public boolean validatePassword(String password) {
        // At least 8 chars, one uppercase, one lowercase, one digit, one special char
        return Pattern.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$", password);
    }
}
