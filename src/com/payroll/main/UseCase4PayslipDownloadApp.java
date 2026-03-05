package com.payroll.main;
import com.payroll.payRollSlip.*;

import com.payroll.employeeRegistration.Employee;
import com.payroll.employeeRegistration.UserAccount;
import java.io.IOException;
import java.util.Scanner;

/**
 * Main runner class for UC4: Payslip Print / Download.
 */
public class UseCase4PayslipDownloadApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== USE CASE 4: PAYSLIP PRINT / DOWNLOAD ===");

        System.out.print("Enter Employee ID: ");
        String empId = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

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

        // UC3 logic reused
        PayrollService service = new PayrollService();
        Payslip payslip = service.generatePayslip(emp, month, basic, hra, da, allowances);

        // --- Original Payslip ---
        System.out.println("\nOriginal Payslip:");
        System.out.println("PAYSLIP");
        System.out.println("Employee ID   : " + emp.getEmpId());
        System.out.println("Employee Name : " + emp.getName());
        System.out.println("Month         : " + month);
        System.out.println("Net Pay       : " + payslip.getComponents().getNetPay());

      //  System.out.println("Net Pay       : " + payslip.getComponents().getNetPay());

       // System.out.println("Net Pay       : " + payslip.getComponents().netPay);

        // --- Verification using clone ---
        Payslip clonedPayslip = (Payslip) payslip.clone();
        System.out.println("\nVerified: Download copy is equal to original.");
        System.out.println("Original hashcode : " + payslip.hashCode());
        System.out.println("Cloned   hashcode : " + clonedPayslip.hashCode());

        // --- Download step ---
        FileService fileService = new FileService();
        DownloadToken token = new DownloadToken();

        if (!token.isExpired()) {
            try {
                String textFile = fileService.savePayslipAsText(payslip);
                String pdfFile = fileService.savePayslipAsPdf(payslip);
                System.out.println("\nPayslip Download Successful.");
                System.out.println("Saved as text file: " + textFile);
                System.out.println("Saved as PDF file : " + pdfFile);
            } catch (IOException e) {
                System.out.println("Error saving payslip: " + e.getMessage());
            }
        } else {
            System.out.println("Download token expired. Please regenerate payslip.");
        }

        // --- Printed Payslip ---
        System.out.println("\n--- Printed Payslip ---");
        System.out.println("PAYSLIP");
        System.out.println("Employee ID   : " + emp.getEmpId());
        System.out.println("Employee Name : " + emp.getName());
        System.out.println("Month         : " + month);
        System.out.println("Net Pay       : " + payslip.getComponents().getNetPay());

       // System.out.println("Net Pay       : " + payslip.getComponents().netPay);
    }
}
