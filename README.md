# EmployeePayRollApp

 UC4: Payslip Print / Download

Overview

This module extends UC3 (Payslip Generation) by adding functionality to:
Clone and verify payslip copies (immutability demo).
Download payslip as `.txt` and `.pdf` files.
Print payslip to console after saving.
Secure downloads using a time‑bound `DownloadToken`.

It demonstrates encapsulation, cloning, file handling, and verification in Java.





 Classes

 `SalaryComponents`
- Encapsulates salary breakdown (basic, HRA, DA, allowances, PF, tax, net pay).
- Provides **getters and setters** for controlled access.

`Payslip`
- Aggregates `Employee` and composes `SalaryComponents`.
- Implements `Cloneable` to duplicate payslips.
- Provides formatted `toString()` for display.

 `PayrollService`
- Contains salary calculation logic:
  - PF = 12% of Basic Salary
  - Tax = 10% of Gross Salary
  - Net Pay = Gross – (PF + Tax)

`FileService`
- Saves payslip data into `.txt` and `.pdf` files.
- Uses `FileWriter` for persistence.

 `DownloadToken`
- Simulates expiry logic (valid for 1 minute).
- Ensures secure, time‑bound downloads.

`UseCase4PayslipDownloadApp`
- Runner class for UC4.
- Generates payslip (UC3 logic).
- Prints original payslip.
- Clones and verifies equality.
- Saves payslip to files.
- Prints payslip again after download.





