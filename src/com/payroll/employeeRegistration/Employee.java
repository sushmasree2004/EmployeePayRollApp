package com.payroll.employeeRegistration;


import java.io.FileWriter;
import java.io.IOException;

/**
 * Employee entity class.
 * Demonstrates Encapsulation and Composition.
 * 
 */
public class Employee 
{
	private String empId;
	private String name;
	private String email;
	private String phone;
	private UserAccount account;

	public Employee(String empId, String name, String email, String phone, UserAccount account) 
	{
		this.empId = empId;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.account = account;
	}

	public String getEmpId() 
	{
		return empId; 
	}

	public String getName() 
	{
		return name; 
	}

	public String getEmail() 
	{
		return email; 
	}

	public String getPhone() 
	{
		return phone; 
	}

	public UserAccount getAccount() 
	{
		return account; 
	}

	@Override
	public String toString() 
	{
		return "Employee ID: " + empId + "\n"
				+ "Name: " + name + "\n"
				+ "Email: " + email + "\n"
				+ "Phone: " + phone + "\n"
				+ account.toString();
	}

	/**
	 * Persist employee data into a file.
	 */
	
	
	public void persist() throws IOException {
	    // Use append mode (true) so new employees don’t overwrite old ones
	    try (FileWriter fw = new FileWriter("employee_data.txt", true)) {
	        fw.write(this.toString() + System.lineSeparator());
	        fw.write("----------------------" + System.lineSeparator());
	    }
	}

	

}


