# EmployeePayRollApp

# UC1: Employee Registration

Overview

This module is part of the **Employee Payroll App** project.  

UC1 demonstrates how to implement **Employee Registration** 
using **Object-Oriented Programming (OOP)** concepts such as:

- **Encapsulation** (private fields, getters/setters)
- **Constructor overloading**
- **Composition** (Employee HAS-A UserAccount)
- **Custom Exceptions** for validation
- **Persistence** (saving employee data into a file)

The goal is to register a new employee with validated personal details and store them securely.




 Classes

 `ValidationException`
- Custom exception to handle invalid input.
- Prevents abrupt program termination by showing meaningful error messages.

`Validator`
- Contains reusable validation logic for:
  - Email format
  - Phone number format (Indian numbers: starts with 6–9, 10 digits)
  - Employee ID format (`EMP-XXXX`)

`UserAccount`
- Represents login credentials for an employee.
- Demonstrates **composition**: Employee HAS-A UserAccount.

 `Employee`
- Encapsulates employee details (ID, name, email, phone).
- Provides `toString()` for formatted output.
- Includes `persist()` method to save employee data into `employee_data.txt`.

 `EmployeeRegistrationApp`
- Main runner class for UC1.
- Handles user input, validation, object creation, persistence, and confirmation output.


