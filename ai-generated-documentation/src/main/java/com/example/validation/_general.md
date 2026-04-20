![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for validation package 

This documentation provides a comprehensive overview of the `validation` package, detailing its purpose, structure, and functionalities. The package encompasses classes and methods designed to validate user registration data, ensuring accuracy and adherence to predefined rules. It includes a `UserRegistrationValidator` class responsible for validating user account information such as username, email address, password, and age against established criteria.  The `ValidationReport` class encapsulates the results of the validation process, allowing developers to easily access any issues encountered during validation.

This package is designed to be modular and extensible, enabling seamless integration into existing applications or frameworks. It utilizes clear coding conventions and adheres to best practices for maintainability and readability.


## Table of Contents
- [Example.md](Example.md) 
  - **Description:** This file demonstrates user account validation using a separate `UserRegistrationValidator` class. It creates instances of `UserAccount`, validates them against predefined rules, and prints the validation results to the console.
- [UserAccount.md](UserAccount.md) 
  - **Description:** Defines the `UserAccount` class representing a user account with attributes like username, email, password, and age. It provides getters for accessing these attributes but does not include any logic for modification or validation.
- [UserRegistrationValidator.md](UserRegistrationValidator.md) 
  - **Description:** This file details the implementation of the `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation.
- [ValidationReport.md](ValidationReport.md) 
  - **Description:** Defines the `ValidationReport` class used to encapsulate the results of a validation process. It provides methods to add validation issues, check if the overall validation was successful, and retrieve a list of all recorded issues.



