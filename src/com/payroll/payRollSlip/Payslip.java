package com.payroll.payRollSlip;

import com.payroll.employeeRegistration.Employee;

/**
 * Payslip represents a monthly salary statement.
 * Aggregates Employee + Composes SalaryComponents.
 * 
 */
public class Payslip implements Cloneable 
{
    private Employee employee;           // Aggregation
    private SalaryComponents components; // Composition
    private String month;

    public Payslip(Employee employee, SalaryComponents components, String month) 
    {
        this.employee = employee;
        this.components = components;
        this.month = month;
    }

    public Employee getEmployee() 
    {
    	return employee; 
    	}
    
    public SalaryComponents getComponents() 
    {
    	return components; 
    	}
    
    public String getMonth() 
    {
    	return month; 
    	}
    

    @Override
    public Object clone() 
    {
        return new Payslip(employee, components, month);
    }

    @Override
    public String toString() 
    {
        return "\n PAYSLIP \n"
             + "Month: " + month + "\n"
             + "Employee ID: " + employee.getEmpId() + "\n"
             + "Employee Name: " + employee.getName() + "\n\n"
             + "---- Earnings ----\n"
             + "Basic Salary: " + components.getBasicSalary() + "\n"
             + "HRA: " + components.getHra() + "\n"
             + "DA: " + components.getDa() + "\n"
             + "Allowances: " + components.getAllowances() + "\n\n"
             + "---- Deductions ----\n"
             + "PF: " + components.getPf() + "\n"
             + "Tax: " + components.getTax() + "\n\n"
             + "Net Pay: " + components.getNetPay() + "\n";
    }
}
