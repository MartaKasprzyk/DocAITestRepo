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
     - **Description:** Validates all attributes of a `UserAccount` object and returns a `ValidationReport` containing any issues found.
     - **Parameters:**
         - `user`: A `UserAccount` object representing the user registration data.
     - **Return Values:** A `ValidationReport` object containing validation results, including error messages for any failed validations.

     - **Important Logic:**
       - Checks if the `user` object is null. If so, adds an error message and returns the report immediately.
       - Calls individual validation methods (`validateUsername`, `validateEmail`, `validatePassword`, `validateAge`) to check each attribute.
       - Returns the `ValidationReport` containing all collected issues.

   - **`validateUsername(String username, ValidationReport report)`:**
     - **Description:** Validates the provided username against predefined rules and adds errors to the `report` if any rule is violated.
     - **Parameters:**
         - `username`: The string representing the user's chosen username.
         - `report`: A `ValidationReport` object to store validation results.
     - **Return Values:** None.

     - **Important Logic:**
       - Checks if the username is null or blank. If so, adds an error message and returns.
       - Ensures the username length is between 3 and 20 characters. Adds an error message if not.
       - Validates the username format using a regular expression allowing only alphanumeric characters, periods, underscores, and hyphens. Adds an error message if the format is invalid.

   - **`validateEmail(String email, ValidationReport report)`:**
     - **Description:** Validates the provided email address against a predefined regex pattern and adds errors to the `report` if any rule is violated.
     - **Parameters:**
         - `email`: The string representing the user's email address.
         - `report`: A `ValidationReport` object to store validation results.
     - **Return Values:** None.

     - **Important Logic:**
       - Checks if the email is null or blank. If so, adds an error message and returns.
       - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. Adds an error message if the format is invalid.

   - **`validatePassword(String password, ValidationReport report)`:**
     - **Description:** Validates the provided password against predefined complexity rules and adds errors to the `report` if any rule is violated.
     - **Parameters:**
         - `password`: The string representing the user's chosen password.
         - `report`: A `ValidationReport` object to store validation results.
     - **Return Values:** None.

     - **Important Logic:**
       - Checks if the password is null or blank. If so, adds an error message and returns.
       - Ensures the password length is at least 8 characters. Adds an error message if not.
       - Requires at least one uppercase letter, lowercase letter, digit, and special character in the password. Adds error messages for each missing requirement.

   - **`validateAge(int age, ValidationReport report)`:**
     - **Description:** Validates the provided age against a predefined range and adds errors to the `report` if any rule is violated.
     - **Parameters:**
         - `age`: The integer representing the user's age.
         - `report`: A `ValidationReport` object to store validation results.
     - **Return Values:** None.

     - **Important Logic:**
       - Checks if the age is less than 18. Adds an error message if so.
       - Checks if the age is greater than 120. Adds an error message if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom data structure (not shown in the code) used to store validation results, including any issues found during the process. It likely has methods for adding issues and retrieving them.
   - `UserAccount`: A custom class (not shown in the code) representing user account information. It likely contains attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - The code relies on Java's built-in functionalities for string manipulation, regular expressions, and object creation.



**7. Assumptions and Constraints:**

   - The code assumes the existence of a `ValidationReport` class and a `UserAccount` class with appropriate attributes and methods.
   - It assumes that password handling follows secure practices (e.g., hashing passwords before storage) outside the scope of this validation logic.


**8. Pseudo Code:**



```
// Class: UserRegistrationValidator

  1. **Method: validate(user)**
     - Create a new ValidationReport object.
     - If user is null:
       - Add error message "Obiekt uzytkownika jest pusty" to the report.
       - Return the report.
     - Call validateUsername(user.getUsername(), report).
     - Call validateEmail(user.getEmail(), report).
     - Call validatePassword(user.getPassword(), report).
     - Call validateAge(user.getAge(), report).
     - Return the report.

  2. **Method: validateUsername(username, report)**
     - If username is null or blank:
       - Add error message "Nazwa uzytkownika jest wymagana" to the report.
       - Return.
     - If username length is less than 3 or greater than 20:
       - Add error message "Nazwa uzytkownika musi miec od 3 do 20 znakow" to the report.
     - If username does not match regex "[a-zA-Z0-9._-]+":
       - Add error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the report.

  3. **Method: validateEmail(email, report)**
     - If email is null or blank:
       - Add error message "Adres e-mail jest wymagany" to the report.
       - Return.
     - If email does not match regex "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$":
       - Add error message "Adres e-mail ma niepoprawny format" to the report.

  4. **Method: validatePassword(password, report)**
     - If password is null or blank:
       - Add error message "Haslo jest wymagane" to the report.
       - Return.
     - If password length is less than 8:
       - Add error message "Haslo musi miec co najmniej 8 znakow" to the report.
     - If password does not contain at least one uppercase letter:
       - Add error message "Haslo musi zawierac co najmniej jedna wielka litere." to the report.
     - If password does not contain at least one lowercase letter:
       - Add error message "Haslo musi zawierac co najmniej jedna mala litere." to the report.
     - If password does not contain at least one digit:
       - Add error message "Haslo musi zawierac co najmniej jedna cyfre." to the report.
     - If password does not contain at least one special character:
       - Add error message "Haslo musi zawierac co najmniej jeden znak specjalny." to the report.

  5. **Method: validateAge(age, report)**
     - If age is less than 18:
       - Add error message "Uzytkownik musi miec co najmniej 18 lat" to the report.
     - If age is greater than 120:
       - Add error message "Wiek uzytkownika jest poza realistycznym zakresem." to the report.



```