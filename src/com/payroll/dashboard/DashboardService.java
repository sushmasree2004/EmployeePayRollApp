package com.payroll.dashboard;

import com.payroll.employeeRegistration.Employee;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * DashboardService processes and displays employee dashboard metrics.
 * 
 */
public class DashboardService 
{

    // Simulated recent payslips (month → net pay)
    private Map<String, Double> recentPayslips = new LinkedHashMap<>();

    public DashboardService() 
    {
        // Demo data: Top 3 recent payslips
        recentPayslips.put("May", 34000.0);
        recentPayslips.put("Apr", 33000.0);
        recentPayslips.put("Feb", 32000.0);
    }

    public void showDashboard(Employee emp, String role) 
    {
        System.out.println("\n EMPLOYEE DASHBOARD ");
        
        System.out.println("Welcome, " + emp.getName());
        
        System.out.println("Dashboard Type: com.bl.employeepayrollapp.session." 
                           + (role.equalsIgnoreCase("MANAGER") ? "ManagerDashboard" : "EmployeeDashboard"));

        System.out.println("\nRecent Payslips (Top 3):");
        for (Map.Entry<String, Double> entry : recentPayslips.entrySet()) 
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        double ytd = recentPayslips.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("\nYear-To-Date Earnings: " + ytd);
    }
}
