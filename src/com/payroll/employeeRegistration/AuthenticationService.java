package com.payroll.employeeRegistration;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * AuthenticationService centralizes login rules and limits.
 */

public class AuthenticationService 
{
    private Map<String, User> users = new HashMap<>();
    private int maxAttempts = 3;

    public AuthenticationService() 
    {
        // Predefined demo users
    	
        users.put("emp1", new RegularEmployee("emp1", "Emp@1234"));
        users.put("manager1", new Manager("manager1", "Mng@1234"));
    }

    public Session login() 
    {
        Scanner sc = new Scanner(System.in);
        int attempts = 0;

        while (attempts < maxAttempts) 
        {
            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            User user = users.get(username);
            if (user != null && user.authenticate(username, password)) 
            {
                System.out.println("\nLogin Successful!");
                
                System.out.println("Role: " + user.getRole());
                showDashboard(user.getRole());
                return new Session(username);
            } 
            else 
            {
                System.out.println("Invalid credentials. Try again.");
                attempts++;
            }
        }
        
        System.out.println("Maximum login attempts exceeded!");
        return null;
    }

    private void showDashboard(String role) 
    {
        if (role.equals("EMPLOYEE")) 
        {
            System.out.println("\nEmployee Dashboard");    
            System.out.println("View Payslip | Update Profile");
        }
        else if (role.equals("MANAGER")) 
        {
            System.out.println("\nManager Dashboard");
            System.out.println("Approve Leaves | Manage Payroll");
        }
    }
}
