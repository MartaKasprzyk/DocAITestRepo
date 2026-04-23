![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for validation package 

This documentation provides a comprehensive overview of the `validation` package, outlining its purpose, structure, and key functionalities. The package focuses on data validation, ensuring that user input and other data meet predefined rules and constraints. It includes classes for representing user accounts, validating registration data, and storing validation results.  The package aims to enhance application security and reliability by enforcing data integrity throughout the development process.

### Package Structure:
The `validation` package is organized into several key components:

* **`UserAccount.java`**: Defines a class representing user account information, including attributes like username, email, password, and age. It provides methods for accessing these attributes and encapsulates data representation.

* **`UserRegistrationValidator.java`**: Implements a validator responsible for checking the validity of user registration data against predefined rules. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation.

* **`ValidationReport.java`**: Represents a collection of validation errors encountered during data processing. It provides methods for adding new issues, checking if the report is valid (contains no errors), and retrieving all recorded issues.


### Key Features:
* **Data Validation:** The package enforces data integrity by validating user input against predefined rules and constraints.

* **Error Reporting:**  The `ValidationReport` class allows for clear and concise reporting of validation errors, providing developers with detailed information about any issues encountered.

* **Encapsulation:** User account data is encapsulated within the `UserAccount` class, promoting modularity and data protection.



## Table of Contents
- [Example.md](Example.md) 
  - **Description:** This file contains a Java code example demonstrating user account validation using the classes defined in the `validation` package. It showcases how to create user accounts, validate them against predefined rules, and handle validation results.

- [UserAccount.md](UserAccount.md)
  - **Description:** This document provides detailed documentation for the `UserAccount` class, explaining its purpose, attributes, constructors, and methods. It serves as a guide for understanding how to represent and manage user account data within the package.

- [UserRegistrationValidator.md](UserRegistrationValidator.md) 
  - **Description:** This file delves into the functionality of the `UserRegistrationValidator` class, outlining its role in validating user registration data. It explains the validation process, the rules enforced, and how to use the validator effectively.

- [ValidationReport.md](ValidationReport.md)
  - **Description:** This document focuses on the `ValidationReport` class, explaining its purpose in storing and managing validation errors. It describes the structure of a validation report, methods for adding issues, checking validity, and retrieving recorded errors.



