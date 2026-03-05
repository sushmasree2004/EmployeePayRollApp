# EmployeePayRollApp

UC6: Input Validation

Overview

UC6 introduces **robust input validation** for the Employee Payroll App. 
 
The goal is to ensure that all user inputs (Employee ID, Email, Phone Number, Password) 
follow strict rules before registration or login can proceed.
  
This use case demonstrates **RegEx validation, error handling, and secure input checks**.



 Classes

 `ValidationService`

- Provides **RegEx-based validation methods**:
  - `validateEmployeeId()` → must match format `EMP-XXXX` (e.g., EMP-0001).
  - `validateEmail()` → must be a valid email format.
  - `validatePhone()` → must be a 10-digit number starting with 6–9.
  - `validatePassword()` → must be at least 8 characters, include uppercase, lowercase, digit, and special character.


- `UseCase6InputValidationApp`

- Runner class for UC6.
- Accepts user inputs from console.
- Calls `ValidationService` methods to validate each input.
- Displays ✅ success message if all inputs are valid, or ❌ error messages with reasons if invalid.


