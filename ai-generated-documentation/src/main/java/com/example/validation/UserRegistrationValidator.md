![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## UserRegistrationValidator.java Documentation

**1. Overview:**

This Java code defines a `UserRegistrationValidator` class responsible for validating user registration data. It takes a `UserAccount` object as input and returns a `ValidationReport` containing any issues found during validation. The validator checks the username, email address, password, and age against predefined rules and formats. 

**2. Package/module name:** com.example.validation

**3. Class/file name:** UserRegistrationValidator.java

**4. Detailed Documentation:**

   - **`validate(UserAccount user)` Method**:
     - **Description:** This method performs a comprehensive validation of the provided `UserAccount` object and returns a `ValidationReport` detailing any issues found.
     - **Parameters:**
        - `user`: A `UserAccount` object containing the user's registration data.
     - **Return Values:** A `ValidationReport` object containing a list of validation issues, if any.
     - **Important Logic:**
        1. Checks if the `user` object is null. If so, adds an issue to the report and returns immediately.
        2. Calls individual validation methods for username, email, password, and age.
        3. Returns the populated `ValidationReport` object.

   - **`validateUsername(String username, ValidationReport report)` Method**:
     - **Description:** Validates the provided username against specific rules.
     - **Parameters:**
        - `username`: The string representing the user's chosen username.
        - `report`: A `ValidationReport` object to store any validation issues.
     - **Return Values:** None.
     - **Important Logic:**
        1. Checks if the username is null or blank. If so, adds an issue to the report and returns.
        2. Ensures the username length is between 3 and 20 characters. Adds an issue if not.
        3. Validates the username format using a regular expression allowing only alphanumeric characters, periods, underscores, and hyphens. Adds an issue if the format is invalid.

   - **`validateEmail(String email, ValidationReport report)` Method**:
     - **Description:** Validates the provided email address against a predefined regex pattern.
     - **Parameters:**
        - `email`: The string representing the user's email address.
        - `report`: A `ValidationReport` object to store any validation issues.
     - **Return Values:** None.
     - **Important Logic:**
        1. Checks if the email is null or blank. If so, adds an issue to the report and returns.
        2. Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. Adds an issue if the format is invalid.

   - **`validatePassword(String password, ValidationReport report)` Method**:
     - **Description:** Validates the provided password against several criteria.
     - **Parameters:**
        - `password`: The string representing the user's chosen password.
        - `report`: A `ValidationReport` object to store any validation issues.
     - **Return Values:** None.
     - **Important Logic:**
        1. Checks if the password is null or blank. If so, adds an issue to the report and returns.
        2. Ensures the password length is at least 8 characters. Adds an issue if not.
        3. Requires at least one uppercase letter, lowercase letter, digit, and special character in the password. Adds issues for each missing requirement.

   - **`validateAge(int age, ValidationReport report)` Method**:
     - **Description:** Validates the provided age against a reasonable range.
     - **Parameters:**
        - `age`: The integer representing the user's age.
        - `report`: A `ValidationReport` object to store any validation issues.
     - **Return Values:** None.
     - **Important Logic:**
        1. Checks if the age is less than 18. Adds an issue if so.
        2. Checks if the age is greater than 120. Adds an issue if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom data structure (not shown in the code) used to store validation issues found during the process. It likely contains a list of messages describing each issue.
   - `UserAccount`: A custom class (not shown in the code) representing user account information, presumably containing attributes like username, email, password, and age.

**6. Dependencies and Libraries:**

   - This code relies on a custom `ValidationReport` data structure and a `UserAccount` class, which are not defined within the provided snippet.
   - No external libraries are explicitly used in this code.



**7. Pseudo Code:**


```
// Class: UserRegistrationValidator

// Method: validate(user)
1. Create a new ValidationReport object.
2. If user is null:
    - Add an issue to the report stating "Obiekt uzytkownika jest pusty."
    - Return the report.
3. Call validateUsername(user.getUsername(), report).
4. Call validateEmail(user.getEmail(), report).
5. Call validatePassword(user.getPassword(), report).
6. Call validateAge(user.getAge(), report).
7. Return the report.

// Method: validateUsername(username, report)
1. If username is null or blank:
    - Add an issue to the report stating "Nazwa uzytkownika jest wymagana."
    - Return.
2. If username length is less than 3 or greater than 20:
    - Add an issue to the report stating "Nazwa uzytkownika musi miec od 3 do 20 znakow."
3. If username does not match the regex "[a-zA-Z0-9._-]+":
    - Add an issue to the report stating "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -".

// Method: validateEmail(email, report)
1. If email is null or blank:
    - Add an issue to the report stating "Adres e-mail jest wymagany."
    - Return.
2. If email does not match the regex "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$":
    - Add an issue to the report stating "Adres e-mail ma niepoprawny format."

// Method: validatePassword(password, report)
1. If password is null or blank:
    - Add an issue to the report stating "Haslo jest wymagane."
    - Return.
2. If password length is less than 8:
    - Add an issue to the report stating "Haslo musi miec co najmniej 8 znakow."
3. If password does not contain at least one uppercase letter:
    - Add an issue to the report stating "Haslo musi zawierac co najmniej jedna wielka litere."
4. If password does not contain at least one lowercase letter:
    - Add an issue to the report stating "Haslo musi zawierac co najmniej jedna mala litere."
5. If password does not contain at least one digit:
    - Add an issue to the report stating "Haslo musi zawierac co najmniej jedna cyfre."
6. If password does not contain at least one special character:
    - Add an issue to the report stating "Haslo musi zawierac co najmniej jeden znak specjalny."

// Method: validateAge(age, report)
1. If age is less than 18:
    - Add an issue to the report stating "Uzytkownik musi miec co najmniej 18 lat."
2. If age is greater than 120:
    - Add an issue to the report stating "Wiek uzytkownika jest poza realistycznym zakresem."



```




