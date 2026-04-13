![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

This Java code defines a `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email, password, and age against predefined rules and adds error messages to the report if any rule is violated.

**2. Package/module name:** com.example.validation

**3. Class/file name:** UserRegistrationValidator.java

**4. Detailed Documentation:**

* **`validate(UserAccount user)`:**
    - **Description:** Validates all attributes of a given `UserAccount` object and returns a `ValidationReport` containing any issues found.
    - **Parameters:**
        - `user`: A `UserAccount` object representing the user registration data.
    - **Return Values:** 
        - A `ValidationReport` object containing a list of validation errors or warnings.

    - **Important Logic:**
        1. Checks if the `user` object is null. If it is, adds an error message to the report and returns immediately.
        2. Calls individual validation methods for username, email, password, and age.
        3. Returns the populated `ValidationReport` object.

* **`validateUsername(String username, ValidationReport report)`:**
    - **Description:** Validates the provided username against predefined rules.
    - **Parameters:**
        - `username`: The user's chosen username (string).
        - `report`: A `ValidationReport` object to store any validation errors.
    - **Return Values:** None.

    - **Important Logic:**
        1. Checks if the username is null or blank. If it is, adds an error message to the report and returns.
        2. Checks if the username length is between 3 and 20 characters. If not, adds an error message to the report.
        3. Checks if the username contains only alphanumeric characters, periods, underscores, and hyphens. If not, adds an error message to the report.

* **`validateEmail(String email, ValidationReport report)`:**
    - **Description:** Validates the provided email address against a regular expression.
    - **Parameters:**
        - `email`: The user's email address (string).
        - `report`: A `ValidationReport` object to store any validation errors.
    - **Return Values:** None.

    - **Important Logic:**
        1. Checks if the email is null or blank. If it is, adds an error message to the report and returns.
        2. Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. If the email doesn't match the regex, adds an error message to the report.

* **`validatePassword(String password, ValidationReport report)`:**
    - **Description:** Validates the provided password against several criteria.
    - **Parameters:**
        - `password`: The user's chosen password (string).
        - `report`: A `ValidationReport` object to store any validation errors.
    - **Return Values:** None.

    - **Important Logic:**
        1. Checks if the password is null or blank. If it is, adds an error message to the report and returns.
        2. Checks if the password length is at least 8 characters. If not, adds an error message to the report.
        3. Uses regular expressions to ensure the password contains at least one uppercase letter, lowercase letter, digit, and special character. Adds error messages to the report if any of these criteria are not met.

* **`validateAge(int age, ValidationReport report)`:**
    - **Description:** Validates the provided age against a minimum and maximum value.
    - **Parameters:**
        - `age`: The user's age (integer).
        - `report`: A `ValidationReport` object to store any validation errors.
    - **Return Values:** None.

    - **Important Logic:**
        1. Checks if the age is less than 18. If it is, adds an error message to the report.
        2. Checks if the age is greater than 120. If it is, adds an error message to the report.



**5. Key Variables and Data Structures:**

* **`ValidationReport`:** A custom class (not shown in the provided code) used to store validation errors and warnings. It likely has a list of messages or issues that can be accessed and displayed.
* **`UserAccount`:** A custom class (not shown in the provided code) representing user account information. It likely contains attributes like username, email, password, and age.

**6. Dependencies and Libraries:** None. This code is self-contained and doesn't rely on external libraries.



**7. Assumptions:**

* The `ValidationReport` class and `UserAccount` class are defined elsewhere in the project and have the expected functionality.
* The code assumes that data validation for username, email, password, and age is handled by this validator only. It does not assume any pre-existing validation logic within the application.



**8. Pseudo Code:**

```
// Class: UserRegistrationValidator

// Method: validate(user)
  1. Check if user object is null.
    - If true, add error message "Obiekt uzytkownika jest pusty" to ValidationReport and return report.
  2. Call validateUsername(user.getUsername(), report).
  3. Call validateEmail(user.getEmail(), report).
  4. Call validatePassword(user.getPassword(), report).
  5. Call validateAge(user.getAge(), report).
  6. Return the ValidationReport object.

// Method: validateUsername(username, report)
  1. Check if username is null or blank.
    - If true, add error message "Nazwa uzytkownika jest wymagana" to report and return.
  2. Check if username length is between 3 and 20 characters.
    - If not, add error message "Nazwa uzytkownika musi miec od 3 do 20 znakow" to report.
  3. Check if username contains only alphanumeric characters, periods, underscores, and hyphens.
    - If not, add error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to report.

// Method: validateEmail(email, report)
  1. Check if email is null or blank.
    - If true, add error message "Adres e-mail jest wymagany" to report and return.
  2. Use regular expression "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$" to validate email format.
    - If not valid, add error message "Adres e-mail ma niepoprawny format" to report.

// Method: validatePassword(password, report)
  1. Check if password is null or blank.
    - If true, add error message "Haslo jest wymagane" to report and return.
  2. Check if password length is at least 8 characters.
    - If not, add error message "Haslo musi miec co najmniej 8 znakow" to report.
  3. Use regular expressions to check for:
    - At least one uppercase letter: ![A-Z].*
    - At least one lowercase letter: ![a-z].*
    - At least one digit: ![0-9].*
    - At least one special character: ![!@#$%^&*()_+\\-=\\[\\]};':\"\\|,.<>/?].*
    - If any of these are missing, add corresponding error messages to report.

// Method: validateAge(age, report)
  1. Check if age is less than 18.
    - If true, add error message "Uzytkownik musi miec co najmniej 18 lat" to report.
  2. Check if age is greater than 120.
    - If true, add error message "Wiek uzytkownika jest poza realistycznym zakresem" to report.



```

