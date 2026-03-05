# EmployeePayRollApp

UC2: Employee Authentication & Login

 Overview
This module is part of the **Employee Payroll App** project.  
UC2 demonstrates how to implement **secure authentication and login** using **Object-Oriented Programming (OOP)** concepts such as:
- **Inheritance & Polymorphism** (User → RegularEmployee, Manager)
- **Abstract classes** with abstract methods
- **Method overriding** for role-specific authentication
- **Password hashing** (demo implementation)
- **Session management** with timeout
- **Centralized authentication service**

The goal is to securely authenticate employees and grant role-based dashboard access.




---

 Classes

`PasswordUtil`
- Utility class for password hashing.
- Converts plain-text passwords into hashed values (demo implementation).

 `User` (Abstract Class)
- Base class for all user types.
- Stores common fields: `username`, `passwordHash`, `role`.
- Declares abstract method `authenticate()` to enforce role-specific logic.

 `RegularEmployee`
- Subclass of `User`.
- Implements `authenticate()` for employee login.

 `Manager`
- Subclass of `User`.
- Implements `authenticate()` for manager login.

 `Session`
- Represents a login session with timeout.
- Provides `isExpired()` to check validity.

`AuthenticationService`
- Centralized service for login flow.
- Stores users in a `Map`.
- Handles credential validation, session creation, and dashboard display.

 `UseCase2LoginApp`
- Main runner class for UC2.
- Coordinates login flow:
  - Accepts credentials
  - Validates using polymorphism
  - Creates session
  - Displays role-based dashboard



