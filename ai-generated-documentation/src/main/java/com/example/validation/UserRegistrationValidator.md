![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

This Java code defines a `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age against predefined rules and adds error messages to the report if any rule is violated.

**2. Package/module name:** com.example.validation

**3. Class/file name:** UserRegistrationValidator.java

**4. Detailed Documentation:**

   - **`validate(UserAccount user)`:**
     - **Description:** Validates all attributes of a given `UserAccount` object and returns a `ValidationReport` containing any issues found.
     - **Parameters:**
       - `user`: A `UserAccount` object representing the user registration data.
     - **Return Values:** A `ValidationReport` object containing a list of validation errors or warnings.
     - **Important Logic:**
       - Checks if the `user` object is null. If it is, an error message is added to the report and the method returns immediately.
       - Calls individual validation methods for username, email, password, and age.
       - Returns the populated `ValidationReport` object.

   - **`validateUsername(String username, ValidationReport report)`:**
     - **Description:** Validates the provided username against predefined rules.
     - **Parameters:**
       - `username`: The string representing the user's chosen username.
       - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the username is null or blank. If so, an error message is added to the report.
       - Ensures the username length is between 3 and 20 characters. An error message is added if not.
       - Validates the username format using a regular expression allowing only alphanumeric characters, periods, underscores, and hyphens. An error message is added if the format is invalid.

   - **`validateEmail(String email, ValidationReport report)`:**
     - **Description:** Validates the provided email address against a predefined regex pattern.
     - **Parameters:**
       - `email`: The string representing the user's email address.
       - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the email is null or blank. If so, an error message is added to the report.
       - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. An error message is added if the format is invalid.

   - **`validatePassword(String password, ValidationReport report)`:**
     - **Description:** Validates the provided password against several criteria.
     - **Parameters:**
       - `password`: The string representing the user's chosen password.
       - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the password is null or blank. If so, an error message is added to the report.
       - Ensures the password length is at least 8 characters. An error message is added if not.
       - Requires the password to contain at least one uppercase letter, lowercase letter, digit, and special character. Error messages are added if any of these criteria are not met.

   - **`validateAge(int age, ValidationReport report)`:**
     - **Description:** Validates the provided age against a predefined range.
     - **Parameters:**
       - `age`: The integer representing the user's age.
       - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the age is less than 18. An error message is added if so.
       - Checks if the age is greater than 120. An error message is added if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom data structure (not shown in the code) used to store validation errors and warnings. It likely has a list of messages or issues that can be accessed and displayed.
   - `UserAccount`: A custom class (not shown in the code) representing user account information, likely containing attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - **Java Standard Library:** This code relies on core Java libraries for basic data types (String, int), regular expressions (`java.util.regex`), and object creation.



**7. Assumptions and Constraints:**

   - The `ValidationReport` class is assumed to be defined elsewhere in the project.
   - The `UserAccount` class is assumed to be defined elsewhere in the project.
   - This code assumes that user input has already been sanitized before being passed to this validator.



**8. Pseudo Code:**


```
// Class: UserRegistrationValidator

// Method: validate(user)
  1. Create a new ValidationReport object.
  2. If the user object is null:
    - Add an error message "Obiekt uzytkownika jest pusty" to the report.
    - Return the report.
  3. Call validateUsername(user.getUsername(), report).
  4. Call validateEmail(user.getEmail(), report).
  5. Call validatePassword(user.getPassword(), report).
  6. Call validateAge(user.getAge(), report).
  7. Return the report.

// Method: validateUsername(username, report)
  1. If username is null or blank:
    - Add an error message "Nazwa uzytkownika jest wymagana" to the report.
    - Return.
  2. If username length is less than 3 or greater than 20:
    - Add an error message "Nazwa uzytkownika musi miec od 3 do 20 znakow" to the report.
  3. If username does not match "[a-zA-Z0-9._-]+":
    - Add an error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the report.

// Method: validateEmail(email, report)
  1. If email is null or blank:
    - Add an error message "Adres e-mail jest wymagany" to the report.
    - Return.
  2. If email does not match "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$":
    - Add an error message "Adres e-mail ma niepoprawny format" to the report.

// Method: validatePassword(password, report)
  1. If password is null or blank:
    - Add an error message "Haslo jest wymagane" to the report.
    - Return.
  2. If password length is less than 8:
    - Add an error message "Haslo musi miec co najmniej 8 znakow" to the report.
  3. If password does not contain at least one uppercase letter:
    - Add an error message "Haslo musi zawierac co najmniej jedna wielka litere." to the report.
  4. If password does not contain at least one lowercase letter:
    - Add an error message "Haslo musi zawierac co najmniej jedna mala litere." to the report.
  5. If password does not contain at least one digit:
    - Add an error message "Haslo musi zawierac co najmniej jedna cyfre." to the report.
  6. If password does not contain at least one special character:
    - Add an error message "Haslo musi zawierac co najmniej jeden znak specjalny." to the report.

// Method: validateAge(age, report)
  1. If age is less than 18:
    - Add an error message "Uzytkownik musi miec co najmniej 18 lat" to the report.
  2. If age is greater than 120:
    - Add an error message "Wiek uzytkownika jest poza realistycznym zakresem." to the report.



```