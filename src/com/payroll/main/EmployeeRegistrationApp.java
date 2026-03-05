package com.payroll.main;

import com.payroll.employeeRegistration.*;
import com.payroll.exceptions.ValidationException;

import java.io.IOException;
import java.util.Scanner;

/**
 * Main runner class for UC1: Employee Registration.
 */

public class EmployeeRegistrationApp 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("USE CASE 1: EMPLOYEE REGISTRATION ");

        try 
        {
            System.out.print("Enter Employee ID (EMP-XXXX): ");
            String empId = sc.nextLine();
            Validator.validateEmpId(empId);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            Validator.validateEmail(email);

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();
            Validator.validatePhone(phone);

            System.out.print("Create Username: ");
            String username = sc.nextLine();

            System.out.print("Create Password: ");
            String password = sc.nextLine();
            
            // For demo, store password directly (later we hash in UC2)
            UserAccount account = new UserAccount(username, password);

            Employee emp = new Employee(empId, name, email, phone, account);
            emp.persist();

            System.out.println("\nEmployee Registered Successfully:\n" + emp);

        } 
        catch (ValidationException e) 
        {
            System.out.println("\nValidation Failed: " + e.getMessage());
        } 
        catch (IOException e) 
        {
            System.out.println("\nError saving employee data!");
        }
    }
}
