package com.payroll.main;

import com.payroll.dashboard.DashboardService;
import com.payroll.employeeRegistration.Employee;
import com.payroll.employeeRegistration.UserAccount;
import java.util.Scanner;

/**
 * Main runner class for UC5: Employee Dashboard.
 */
public class UseCase5DashboardApp 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" USE CASE 5: DASHBOARD DISPLAY ");

        System.out.print("Enter Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Role (EMPLOYEE/MANAGER): ");
        String role = sc.nextLine();

        Employee emp = new Employee(empId, name, "demo@company.com", "9999999999",
                                    new UserAccount("demoUser", "demoPass"));

        DashboardService dashboard = new DashboardService();
        dashboard.showDashboard(emp, role);
    }
}
