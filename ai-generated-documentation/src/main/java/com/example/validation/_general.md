![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for validation package 

This documentation provides a comprehensive overview of the `validation` package, outlining its purpose, structure, and key functionalities. The package focuses on providing robust mechanisms for validating user data, ensuring data integrity and security within applications. It encompasses classes and methods designed to handle various validation tasks, including username, email address, password strength, and age checks. 

The package adheres to best practices for code clarity, maintainability, and extensibility, allowing developers to easily integrate it into their projects and customize validation rules as needed.  


## Table of Contents
- [Example.md](Example.md)
  - **Description:** This file demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates instances of `UserAccount`, validates them against predefined rules, and prints the validation results to the console. 
- [UserAccount.md](UserAccount.md)
  - **Description:** Defines a simple `UserAccount` class representing user account information with attributes like username, email, password, and age. It provides getters for accessing these attributes but does not include any logic for modification or validation.
- [UserRegistrationValidator.md](UserRegistrationValidator.md) 
  - **Description:** Implements a class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age against predefined rules and adds corresponding error messages to the report if any rule is violated.
- [ValidationReport.md](ValidationReport.md) 
  - **Description:** Defines a class used to store and manage validation errors encountered during data processing. It provides methods for adding issues, checking if the report contains any errors, retrieving the list of issues, and ensuring immutability of the issue list.



