# EmployeePayRollApp

 UC5: Employee Dashboard

 Overview
UC5 introduces the **Employee Dashboard** — a central hub that authenticated employees see after login. 
 
Instead of a simple menu, the dashboard **loads recent data, processes metrics, and displays insights** such as:
- Dashboard type (Employee vs Manager)
- Recent payslips (Top 3 months)
- Year-to-date (YTD) earnings

This use case demonstrates **data aggregation, role-based display, and metric calculation**.




---



 `DashboardService`
- Responsible for **loading and displaying dashboard metrics**.

- Holds simulated recent payslip data (`Map<String, Double>`).

- Displays:
  - Employee welcome message
  - Dashboard type (based on role)
  - Top 3 recent payslips
  - Year-to-date earnings

`UseCase5DashboardApp`
- Runner class for UC5.
- Accepts employee details and role from user input.
- Creates an `Employee` object (from UC1).
- Calls `DashboardService.showDashboard()` to display metrics.








