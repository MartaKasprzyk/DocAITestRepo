![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

This Java code defines a `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age against predefined rules and adds corresponding error messages to the report if any rule is violated.

**2. Package/module name:** com.example.validation

**3. Class/file name:** UserRegistrationValidator.java

**4. Detailed Documentation:**

   - **`validate(UserAccount user)` Method**:
     - **Description:** Validates all attributes of a given `UserAccount` object and returns a `ValidationReport` containing any validation errors.
     - **Parameters:**
       - `user`: (UserAccount) The `UserAccount` object to be validated.
     - **Return Values:** (ValidationReport) A `ValidationReport` object containing any validation issues found.
     - **Important Logic:**
       - Checks if the `user` object is null. If it is, adds an error message and returns the report immediately.
       - Calls individual validation methods (`validateUsername`, `validateEmail`, `validatePassword`, `validateAge`) to check each attribute of the user account.
       - Returns the populated `ValidationReport` object.

   - **`validateUsername(String username, ValidationReport report)` Method**:
     - **Description:** Validates the provided username against predefined rules and adds any issues to the `ValidationReport`.
     - **Parameters:**
       - `username`: (String) The username to be validated.
       - `report`: (ValidationReport) The `ValidationReport` object to store validation issues.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the username is null or blank. If so, adds an error message and returns.
       - Checks if the username length is between 3 and 20 characters. Adds an error message if not.
       - Checks if the username contains only alphanumeric characters, periods, underscores, and hyphens. Adds an error message if not.

   - **`validateEmail(String email, ValidationReport report)` Method**:
     - **Description:** Validates the provided email address against a regular expression and adds any issues to the `ValidationReport`.
     - **Parameters:**
       - `email`: (String) The email address to be validated.
       - `report`: (ValidationReport) The `ValidationReport` object to store validation issues.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the email is null or blank. If so, adds an error message and returns.
       - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. Adds an error message if the format is invalid.

   - **`validatePassword(String password, ValidationReport report)` Method**:
     - **Description:** Validates the provided password against predefined rules and adds any issues to the `ValidationReport`.
     - **Parameters:**
       - `password`: (String) The password to be validated.
       - `report`: (ValidationReport) The `ValidationReport` object to store validation issues.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the password is null or blank. If so, adds an error message and returns.
       - Checks if the password length is at least 8 characters. Adds an error message if not.
       - Uses regular expressions to check if the password contains at least one uppercase letter, lowercase letter, digit, and special character. Adds error messages for each missing requirement.

   - **`validateAge(int age, ValidationReport report)` Method**:
     - **Description:** Validates the provided age against predefined rules and adds any issues to the `ValidationReport`.
     - **Parameters:**
       - `age`: (int) The age to be validated.
       - `report`: (ValidationReport) The `ValidationReport` object to store validation issues.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the age is less than 18. Adds an error message if so.
       - Checks if the age is greater than 120. Adds an error message if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom data structure (not shown in the code) used to store validation errors. It likely has a method to add issues and retrieve them.
   - `UserAccount`: A custom class (not shown in the code) representing user account information, containing attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - This code relies on Java's built-in libraries for basic data types (`String`, `int`) and object creation.
   - It also assumes the existence of a custom `ValidationReport` class and `UserAccount` class, which are not provided in the given code snippet.



**7. Pseudo Code:**

```
// Class: UserRegistrationValidator

  1. **Method: validate(user)**
    - Check if user is null.
      - If true, add error message "Obiekt uzytkownika jest pusty" to ValidationReport and return the report.
    - Call validateUsername(user.getUsername(), report)
    - Call validateEmail(user.getEmail(), report)
    - Call validatePassword(user.getPassword(), report)
    - Call validateAge(user.getAge(), report)
    - Return the ValidationReport

  2. **Method: validateUsername(username, report)**
    - Check if username is null or blank.
      - If true, add error message "Nazwa uzytkownika jest wymagana" to ValidationReport and return.
    - Check if username length is between 3 and 20 characters.
      - If not, add error message "Nazwa uzytkownika musi miec od 3 do 20 znakow" to ValidationReport.
    - Check if username contains only alphanumeric characters, periods, underscores, and hyphens.
      - If not, add error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to ValidationReport.

  3. **Method: validateEmail(email, report)**
    - Check if email is null or blank.
      - If true, add error message "Adres e-mail jest wymagany" to ValidationReport and return.
    - Use regular expression "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$" to validate email format.
      - If not valid, add error message "Adres e-mail ma niepoprawny format" to ValidationReport.

  4. **Method: validatePassword(password, report)**
    - Check if password is null or blank.
      - If true, add error message "Haslo jest wymagane" to ValidationReport and return.
    - Check if password length is at least 8 characters.
      - If not, add error message "Haslo musi miec co najmniej 8 znakow" to ValidationReport.
    - Use regular expressions to check if password contains:
      - At least one uppercase letter.
      - At least one lowercase letter.
      - At least one digit.
      - At least one special character.
      - If any of these are missing, add corresponding error messages to ValidationReport.

  5. **Method: validateAge(age, report)**
    - Check if age is less than 18.
      - If true, add error message "Uzytkownik musi miec co najmniej 18 lat" to ValidationReport.
    - Check if age is greater than 120.
      - If true, add error message "Wiek uzytkownika jest poza realistycznym zakresem" to ValidationReport.



```

