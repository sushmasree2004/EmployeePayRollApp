package com.payroll.main;

import com.payroll.employeeRegistration.*;

/**
 * Main runner class for UC2: Authentication & Login.
 */

public class UseCase2LoginApp 
{
    public static void main(String[] args) 
    {
        System.out.println(" USE CASE 2: EMPLOYEE AUTHENTICATION & LOGIN ");

        AuthenticationService auth = new AuthenticationService();
        Session session = auth.login();
        

        if (session != null && !session.isExpired()) 
        {
            System.out.println(session);
            System.out.println("Session active and valid.");
        } 
        else 
        {
            System.out.println("Session expired or login failed.");
        }
    }
}
