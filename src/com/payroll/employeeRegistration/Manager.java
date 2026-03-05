package com.payroll.employeeRegistration;

/**
 * Manager subclass with its own authentication logic.
 */

public class Manager extends User 
{
	public Manager(String username, String password) 
	{
		super(username, password, "MANAGER");
	}

	@Override
	
	public boolean authenticate(String username, String password) {
	    String inputHash = PasswordUtil.hash(password.trim());
	    return this.username.equals(username.trim()) &&
	           this.passwordHash.equals(inputHash);
	}

}
