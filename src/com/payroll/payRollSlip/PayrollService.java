package com.payroll.payRollSlip;

import com.payroll.employeeRegistration.Employee;

/**
 * PayrollService contains salary calculation logic.
 * Keeps business rules separate from main().
 * 
 */
public class PayrollService 
{
    public Payslip generatePayslip(Employee employee, String month,
                                   double basic, double hra, double da, double allowances) 
    {
        SalaryComponents sc = new SalaryComponents(basic, hra, da, allowances);

        double gross = basic + hra + da + allowances;
        sc.setPf(basic * 0.12);       // Provident Fund (12%)
        sc.setTax(gross * 0.10);      // Income Tax (10%)
        sc.setNetPay(gross - (sc.getPf() + sc.getTax()));

        return new Payslip(employee, sc, month);
    }
}
