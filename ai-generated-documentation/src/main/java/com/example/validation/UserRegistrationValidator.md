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
    - This class encapsulates the logic for validating user registration data. It provides a single public method, `validate()`, which accepts a `UserAccount` object and returns a `ValidationReport` detailing any validation errors.

* **Method: `validate(UserAccount user)`**
    - Description: Validates all attributes of the provided `UserAccount` object against predefined rules and generates a `ValidationReport` containing any issues found.
    - Parameters:
        - `user`: A `UserAccount` object representing the user registration data to be validated.
    - Return Values:
        - A `ValidationReport` object containing a list of validation errors, if any. An empty report indicates successful validation.
    - Important Logic:
        - Checks if the `user` object is null. If it is, an error message is added to the report and the method returns immediately.
        - Calls individual validation methods (`validateUsername()`, `validateEmail()`, `validatePassword()`, `validateAge()`) to check each attribute of the user account.
        - Returns the populated `ValidationReport` object containing all validation results.

* **Method: `validateUsername(String username, ValidationReport report)`**
    - Description: Validates the provided username against predefined rules and adds any issues to the `report` object.
    - Parameters:
        - `username`: The username string to be validated.
        - `report`: A `ValidationReport` object used to store validation errors.
    - Important Logic:
        - Checks if the username is null or blank. If so, an error message is added to the report.
        - Ensures the username length is between 3 and 20 characters. An error message is added if not.
        - Validates the username format using a regular expression allowing only alphanumeric characters, periods, underscores, and hyphens. An error message is added if the format is invalid.

* **Method: `validateEmail(String email, ValidationReport report)`**
    - Description: Validates the provided email address against a predefined regular expression and adds any issues to the `report` object.
    - Parameters:
        - `email`: The email address string to be validated.
        - `report`: A `ValidationReport` object used to store validation errors.
    - Important Logic:
        - Checks if the email is null or blank. If so, an error message is added to the report.
        - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. An error message is added if the format is invalid.

* **Method: `validatePassword(String password, ValidationReport report)`**
    - Description: Validates the provided password against predefined rules and adds any issues to the `report` object.
    - Parameters:
        - `password`: The password string to be validated.
        - `report`: A `ValidationReport` object used to store validation errors.
    - Important Logic:
        - Checks if the password is null or blank. If so, an error message is added to the report.
        - Ensures the password length is at least 8 characters. An error message is added if not.
        - Requires the password to contain at least one uppercase letter, lowercase letter, digit, and special character. Error messages are added if any of these requirements are not met.

* **Method: `validateAge(int age, ValidationReport report)`**
    - Description: Validates the provided age against predefined rules and adds any issues to the `report` object.
    - Parameters:
        - `age`: The integer representing the user's age.
        - `report`: A `ValidationReport` object used to store validation errors.
    - Important Logic:
        - Checks if the age is less than 18. An error message is added if so.
        - Checks if the age is greater than 120. An error message is added if so.

**5. Pseudo Code:**



```
// Class: UserRegistrationValidator

// Method: validate(user)
  1. Create a new ValidationReport object.
  2. If user is null:
    - Add an error message "Obiekt uzytkownika jest pusty." to the report.
    - Return the report.
  3. Call validateUsername(user.getUsername(), report).
  4. Call validateEmail(user.getEmail(), report).
  5. Call validatePassword(user.getPassword(), report).
  6. Call validateAge(user.getAge(), report).
  7. Return the report.

// Method: validateUsername(username, report)
  1. If username is null or blank:
    - Add an error message "Nazwa uzytkownika jest wymagana." to the report.
    - Return.
  2. If username length is less than 3 or greater than 20:
    - Add an error message "Nazwa uzytkownika musi miec od 3 do 20 znakow." to the report.
  3. If username does not match "[a-zA-Z0-9._-]+":
    - Add an error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the report.

// Method: validateEmail(email, report)
  1. If email is null or blank:
    - Add an error message "Adres e-mail jest wymagany." to the report.
    - Return.
  2. If email does not match "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$":
    - Add an error message "Adres e-mail ma niepoprawny format." to the report.

// Method: validatePassword(password, report)
  1. If password is null or blank:
    - Add an error message "Haslo jest wymagane." to the report.
    - Return.
  2. If password length is less than 8:
    - Add an error message "Haslo musi miec co najmniej 8 znakow." to the report.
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
    - Add an error message "Uzytkownik musi miec co najmniej 18 lat." to the report.
  2. If age is greater than 120:
    - Add an error message "Wiek uzytkownika jest poza realistycznym zakresem." to the report.



```

**6. Dependencies and Libraries:**


* This code does not rely on any external libraries or frameworks. It uses built-in Java functionalities for string manipulation, regular expressions, and exception handling. 




