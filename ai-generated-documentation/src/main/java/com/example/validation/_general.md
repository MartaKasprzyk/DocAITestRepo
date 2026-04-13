![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for validation package 

This documentation provides a comprehensive overview of the `validation` package, detailing its purpose, structure, and functionalities. The package encompasses classes and utilities designed to validate user data, ensuring accuracy and consistency within applications. It includes features for validating usernames, email addresses, passwords, ages, and other relevant information.  The package adheres to best practices for secure validation, minimizing the risk of vulnerabilities and promoting robust data integrity.

### Package Structure:
The `validation` package is organized into several key components:

* **`UserAccount.java`**: Defines a `UserAccount` class representing user account information with attributes like username, email, password, and age. It provides methods for accessing these attributes but does not include validation logic itself. 
* **`UserRegistrationValidator.java`**: Implements the core validation functionality. This class takes a `UserAccount` object as input and performs checks against predefined rules for each attribute. It returns a `ValidationReport` containing any issues found during validation.
* **`ValidationReport.java`**:  Provides a structured way to store and manage validation results. It allows adding individual issues, checking the overall validity of the report, and retrieving the list of reported errors or warnings.

* **`Example.java`**: Demonstrates how to use the `UserRegistrationValidator` class within a simple application scenario. It creates two sample user accounts, validates them, and prints the validation results to the console.



### Key Features:
* **Comprehensive Validation Rules:** The package enforces predefined rules for various data types, ensuring that user input meets specific criteria.

* **Secure Validation Practices:**  The code prioritizes secure validation techniques to minimize vulnerabilities and protect sensitive information. 

* **Structured Error Reporting:** The `ValidationReport` class provides a clear and organized way to present validation issues, making it easier to identify and address problems.
* **Extensibility:** The package's modular design allows for the addition of custom validation rules as needed, accommodating specific application requirements.



## Table of Contents

- [Example.md](Example.md) 
  - **Description:** Demonstrates how to use the `UserRegistrationValidator` class within a simple application scenario. It creates two sample user accounts, validates them, and prints the validation results to the console.
- [UserAccount.md](UserAccount.md)
  - **Description:** Defines a `UserAccount` class representing user account information with attributes like username, email, password, and age. It provides methods for accessing these attributes but does not include validation logic itself. 
- [UserRegistrationValidator.md](UserRegistrationValidator.md)
  - **Description:** Implements the core validation functionality. This class takes a `UserAccount` object as input and performs checks against predefined rules for each attribute. It returns a `ValidationReport` containing any issues found during validation.
- [ValidationReport.md](ValidationReport.md) 
  - **Description:** Provides a structured way to store and manage validation results. It allows adding individual issues, checking the overall validity of the report, and retrieving the list of reported errors or warnings.




