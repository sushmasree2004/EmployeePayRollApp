package com.payroll.main;



import com.payroll.employeeRegistration.ValidationService;  
import java.util.Scanner;

/**
 * Main runner class for UC6: Input Validation.
 * 
 */
public class UseCase6InputValidationApp 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ValidationService validator = new ValidationService();

        System.out.println("USE CASE 6: INPUT VALIDATION ");

        System.out.print("Enter Employee ID (EMP-XXXX): ");
        String empId = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        boolean validId = validator.validateEmployeeId(empId);
        boolean validEmail = validator.validateEmail(email);
        boolean validPhone = validator.validatePhone(phone);
        boolean validPassword = validator.validatePassword(password);

        if (validId && validEmail && validPhone && validPassword) 
        {
            System.out.println("\n All inputs are VALID. Registration/Login can proceed.");
        }
        else
        {
            System.out.println("\n Invalid input(s) detected:");
            
            if (!validId) 
            	System.out.println("- Employee ID must be in format EMP-XXXX");
            
            if (!validEmail)
            	System.out.println("- Email is not valid");
            
            if (!validPhone) 
            	System.out.println("- Phone number must be 10 digits starting with 6-9");
            
            if (!validPassword) 
            	System.out.println("- Password must be 8+ chars, include uppercase, lowercase, digit, special char");
        }
    }
}
