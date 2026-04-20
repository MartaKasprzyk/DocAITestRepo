![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

The `UserRegistrationValidator.java` file implements a class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age of the user against predefined rules and adds corresponding error messages to the report if any rule is violated.

**2. Package/module name:** `com.example.validation`

**3. Class/file name:** `UserRegistrationValidator.java`

**4. Detailed Documentation:**

* **Class: `UserRegistrationValidator`**
    - This class encapsulates the logic for validating user registration data. It provides a single public method, `validate()`, which takes a `UserAccount` object as input and returns a `ValidationReport` containing validation results.

* **Method: `validate(UserAccount user)`**
    - Description: Validates all attributes of the provided `UserAccount` object against predefined rules and generates a `ValidationReport` with any issues found.
    - Parameters:
        - `user`: The `UserAccount` object to be validated (required).
    - Return Values:
        - A `ValidationReport` object containing validation results, including any error messages encountered during the process.

* **Method: `validateUsername(String username, ValidationReport report)`**
    - Description: Validates the provided username against specific rules and adds corresponding error messages to the `ValidationReport` if any rule is violated.
    - Parameters:
        - `username`: The username string to be validated (required).
        - `report`: The `ValidationReport` object to store validation results (required).
    - Important Logic:
        - Checks if the username is null or blank.
        - Ensures the username length is between 3 and 20 characters.
        - Validates that the username contains only alphanumeric characters, periods, underscores, and hyphens.

* **Method: `validateEmail(String email, ValidationReport report)`**
    - Description: Validates the provided email address against a regular expression and adds corresponding error messages to the `ValidationReport` if any rule is violated.
    - Parameters:
        - `email`: The email string to be validated (required).
        - `report`: The `ValidationReport` object to store validation results (required).
    - Important Logic:
        - Checks if the email is null or blank.
        - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format.

* **Method: `validatePassword(String password, ValidationReport report)`**
    - Description: Validates the provided password against several criteria and adds corresponding error messages to the `ValidationReport` if any rule is violated.
    - Parameters:
        - `password`: The password string to be validated (required).
        - `report`: The `ValidationReport` object to store validation results (required).
    - Important Logic:
        - Checks if the password is null or blank.
        - Ensures the password length is at least 8 characters.
        - Requires at least one uppercase letter, lowercase letter, digit, and special character in the password.

* **Method: `validateAge(int age, ValidationReport report)`**
    - Description: Validates the provided age against a predefined range and adds corresponding error messages to the `ValidationReport` if any rule is violated.
    - Parameters:
        - `age`: The integer representing the user's age (required).
        - `report`: The `ValidationReport` object to store validation results (required).
    - Important Logic:
        - Checks if the age is less than 18 or greater than 120.

**5. Pseudo Code:**



```
// Class: UserRegistrationValidator

// Method: validate(user)
  1. Create a new ValidationReport object.
  2. Check if the user object is null.
    - If true, add an error message "Obiekt uzytkownika jest pusty" to the report and return the report.
  3. Call the following validation methods:
    - validateUsername(user.getUsername(), report)
    - validateEmail(user.getEmail(), report)
    - validatePassword(user.getPassword(), report)
    - validateAge(user.getAge(), report)
  4. Return the ValidationReport object.

// Method: validateUsername(username, report)
  1. Check if username is null or blank.
    - If true, add an error message "Nazwa uzytkownika jest wymagana" to the report and return.
  2. Check if username length is between 3 and 20 characters.
    - If not, add an error message "Nazwa uzytkownika musi miec od 3 do 20 znakow" to the report.
  3. Check if username contains only alphanumeric characters, periods, underscores, and hyphens.
    - If not, add an error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the report.

// Method: validateEmail(email, report)
  1. Check if email is null or blank.
    - If true, add an error message "Adres e-mail jest wymagany" to the report and return.
  2. Use a regular expression "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$" to validate email format.
    - If not valid, add an error message "Adres e-mail ma niepoprawny format" to the report.

// Method: validatePassword(password, report)
  1. Check if password is null or blank.
    - If true, add an error message "Haslo jest wymagane" to the report and return.
  2. Check if password length is at least 8 characters.
    - If not, add an error message "Haslo musi miec co najmniej 8 znakow" to the report.
  3. Check if password contains at least one uppercase letter, lowercase letter, digit, and special character.
    - If not, add corresponding error messages to the report for each missing requirement.

// Method: validateAge(age, report)
  1. Check if age is less than 18.
    - If true, add an error message "Uzytkownik musi miec co najmniej 18 lat" to the report.
  2. Check if age is greater than 120.
    - If true, add an error message "Wiek uzytkownika jest poza realistycznym zakresem" to the report.



```

**6. Dependencies and Libraries:**


* This code does not rely on any external libraries or frameworks. It uses built-in Java functionalities for string manipulation, regular expressions, and exception handling. 



