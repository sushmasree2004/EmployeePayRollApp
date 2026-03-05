package com.payroll.main;

import com.payroll.payRollSlip.PayrollService;
import com.payroll.payRollSlip.Payslip;

import com.payroll.employeeRegistration.Employee;
import com.payroll.employeeRegistration.UserAccount;



import java.util.Scanner;

/**
 * Main runner class for UC3: Pay slip Generation.
 */

public class UseCase3PayslipApp 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" USE CASE 3: PAYSLIP GENERATION ");

        System.out.print("Enter Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        // Reuse Employee class from UC1
        Employee emp = new Employee(empId, name, "demo@company.com", "9999999999",
                                    new UserAccount("demoUser", "demoPass"));

        System.out.print("Enter Month: ");
        String month = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter HRA: ");
        double hra = sc.nextDouble();

        System.out.print("Enter DA: ");
        double da = sc.nextDouble();

        System.out.print("Enter Allowances: ");
        double allowances = sc.nextDouble();

        PayrollService service = new PayrollService();
        Payslip payslip = service.generatePayslip(emp, month, basic, hra, da, allowances);

        System.out.println(payslip);
    }
}
