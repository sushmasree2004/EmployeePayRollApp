package com.payroll.employeeRegistration;


/**
 * UserAccount represents login credentials.
 * Demonstrates COMPOSITION: Employee HAS-A UserAccount.
 */

public class UserAccount 
{
	private String username;
	private String encryptedPassword;

	public UserAccount(String username, String encryptedPassword) 
	{
		this.username = username;
		this.encryptedPassword = encryptedPassword;
	}

	public String getUsername() 
	{
		return username;
	}

	public String getEncryptedPassword() 
	{
		return encryptedPassword;
	}

	@Override
	public String toString() 
	{
		return "Username: " + username;
	}
}
