package com.payroll.employeeRegistration;

/**
 * RegularEmployee subclass with its own authentication logic.
 */

public class RegularEmployee extends User 
{
    public RegularEmployee(String username, String password) 
    {
        super(username, password, "EMPLOYEE");
    }

    @Override
    public boolean authenticate(String username, String password) {
        String inputHash = PasswordUtil.hash(password.trim());
        return this.username.equals(username.trim()) &&
               this.passwordHash.equals(inputHash);
    }

}
