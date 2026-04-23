![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for validation package 

This documentation provides a comprehensive overview of the validation package, outlining its purpose, structure, and key functionalities. The package encompasses tools and utilities designed to ensure data integrity and accuracy throughout various application processes. It includes classes and methods for validating user accounts, email addresses, passwords, ages, and other critical data points.  The package adheres to best practices for secure coding and error handling, promoting robust and reliable validation mechanisms within your applications.

### Key Features:
* **User Account Validation:** The package offers a dedicated `UserAccount` class representing user account information and methods for validating usernames, email addresses, passwords, and ages against predefined rules. 
* **Password Strength Validation:**  The `UserRegistrationValidator` class enforces password complexity requirements, ensuring that passwords meet minimum length criteria and include uppercase letters, lowercase letters, digits, and special characters.
* **Data Type Validation:** The package provides validation mechanisms for various data types, including strings, integers, and booleans, ensuring that input conforms to expected formats and ranges.
* **Error Reporting:**  Validation failures are reported through a `ValidationReport` object, providing clear and concise error messages that can be used to guide users in correcting invalid data.

### Structure:

The validation package is organized into several key classes:

* **`UserAccount`**: Represents user account information with attributes for username, email, password, and age.
* **`UserRegistrationValidator`**:  Responsible for validating user registration data, including username, email, password, and age against predefined rules.
* **`ValidationReport`**: Stores validation errors encountered during the validation process, providing a structured way to report issues.

### Usage:


The package can be integrated into your applications by referencing its classes and utilizing their methods for validating data. 



## Table of Contents
- [Example.md](Example.md)
  - **Description:** This file demonstrates how to use the validation package in a practical example, showcasing user account registration and validation.
- [UserAccount.md](UserAccount.md)
  - **Description:** This document provides detailed information about the `UserAccount` class, including its attributes, methods, and usage examples.
- [UserRegistrationValidator.md](UserRegistrationValidator.md)
  - **Description:** This file explains the functionality of the `UserRegistrationValidator` class, outlining its validation rules and how to use it for validating user registration data.
- [ValidationReport.md](ValidationReport.md)
  - **Description:** This document describes the `ValidationReport` class, explaining how it stores and manages validation errors encountered during the validation process.



