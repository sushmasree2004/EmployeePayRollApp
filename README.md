# EmployeePayRollApp

 Overview
The **Employee Payroll App** is a modular Java application built to simulate payroll operations in an enterprise environment.  
It demonstrates **object-oriented programming concepts** (encapsulation, composition, aggregation, cloning), **file handling**, **role-based dashboards**, and **input validation**.  

Each functionality is implemented as a **Use Case (UC)** with its own runner class in the `com.payroll.main` package, while supporting services are organized into dedicated packages.



 Use Cases

 UC1: Employee Registration

- Registers a new employee with ID, name, email, phone, and user account.
- Demonstrates **encapsulation** and **object creation**.

 UC2: Employee Login

- Authenticates employees using `UserAccount`.
- Validates credentials before granting access.

 UC3: Payslip Generation

- Calculates salary components (Basic, HRA, DA, Allowances).
- Applies deductions (PF, Tax).
- Produces a monthly payslip.

 UC4: Payslip Print / Download

- Extends UC3 by adding:
  - Payslip cloning and verification.
  - Download as `.txt` and `.pdf`.
  - Printed payslip output.
- Demonstrates **file handling** and **immutability**.

UC5: Employee Dashboard

- Displays employee dashboard after login.
- Shows:
  - Dashboard type (Employee vs Manager).
  - Recent payslips (Top 3).
  - Year-to-date earnings.
- Demonstrates **role-based display** and **data aggregation**.

 UC6: Input Validation

- Validates user inputs using **RegEx**:
  - Employee ID → format `EMP-XXXX`
  - Email → valid email format
  - Phone → 10 digits starting with 6–9
  - Password → strong password rules
- Ensures **data integrity** and **security** before registration/login.


