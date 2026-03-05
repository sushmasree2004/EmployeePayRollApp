# EmployeePayRollApp


UC3: Payslip Generation

Overview

This module is part of the **Employee Payroll App** project.  
UC3 demonstrates how to implement **Payslip Generation** using *
*Object-Oriented Programming (OOP)** concepts such as:

- **Aggregation** (Payslip HAS an Employee)
- **Composition** (Payslip HAS SalaryComponents)
- **Service classes** for business logic separation
- **Encapsulation** of salary details
- **Formatted output** for employee payslip

The goal is to calculate salary components (earnings and deductions) and generate a monthly payslip for an employee.




---

 Classes

`SalaryComponents`
- Represents salary breakdown:
  - Basic Salary
  - HRA
  - DA
  - Allowances
  - PF (deduction)
  - Tax (deduction)
  - Net Pay (final salary after deductions)

`Payslip`
- Aggregates `Employee` and composes `SalaryComponents`.
- Provides a formatted `toString()` method to display the payslip.

 `PayrollService`
- Contains salary calculation logic:
  - PF = 12% of Basic Salary
  - Tax = 10% of Gross Salary
  - Net Pay = Gross – (PF + Tax)
- Returns a `Payslip` object.

`UseCase3PayslipApp`
- Main runner class for UC3.
- Accepts employee details and salary components from user input.
- Calls `PayrollService` to generate payslip.
- Prints the formatted payslip to console.




