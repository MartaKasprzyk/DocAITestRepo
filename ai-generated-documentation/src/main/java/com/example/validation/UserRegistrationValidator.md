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
     - **Description:** Validates all user registration data and returns a `ValidationReport` containing any issues found.
     - **Parameters:** 
         - `user`: A `UserAccount` object representing the user's registration information.
     - **Return Values:** A `ValidationReport` object containing validation errors or an empty report if all validations pass.
     - **Important Logic:**
       - Checks if the `user` object is null. If so, adds an error message and returns the report immediately.
       - Calls individual validation methods for username, email, password, and age.
       - Returns the populated `ValidationReport` object.

   - **`validateUsername(String username, ValidationReport report)`:**
     - **Description:** Validates the provided username against length, format, and presence requirements.
     - **Parameters:** 
         - `username`: The user's proposed username as a String.
         - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the username is null or blank. If so, adds an error message and returns.
       - Ensures the username length is between 3 and 20 characters. Adds an error message if not.
       - Validates the username format using a regular expression allowing only alphanumeric characters, periods, underscores, and hyphens. Adds an error message if invalid.

   - **`validateEmail(String email, ValidationReport report)`:**
     - **Description:** Validates the provided email address against a predefined regex pattern.
     - **Parameters:** 
         - `email`: The user's proposed email address as a String.
         - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the email is null or blank. If so, adds an error message and returns.
       - Uses a regular expression (`^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$`) to validate the email format. Adds an error message if invalid.

   - **`validatePassword(String password, ValidationReport report)`:**
     - **Description:** Validates the provided password against length and character complexity requirements.
     - **Parameters:** 
         - `password`: The user's proposed password as a String.
         - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the password is null or blank. If so, adds an error message and returns.
       - Ensures the password length is at least 8 characters. Adds an error message if not.
       - Requires at least one uppercase letter, lowercase letter, digit, and special character using regular expressions. Adds an error message for each missing requirement.

   - **`validateAge(int age, ValidationReport report)`:**
     - **Description:** Validates the provided age against a minimum and maximum range.
     - **Parameters:** 
         - `age`: The user's proposed age as an integer.
         - `report`: A `ValidationReport` object to store any validation errors.
     - **Return Values:** None.
     - **Important Logic:**
       - Checks if the age is less than 18. Adds an error message if so.
       - Checks if the age is greater than 120. Adds an error message if so.



**5. Key Variables and Data Structures:**

   - `ValidationReport`: A custom class (not shown in the provided code) used to store validation errors as messages.


**6. Dependencies and Libraries:**

   - This code doesn't rely on any external libraries beyond standard Java features.

**7. Assumptions and Constraints:**

   - The code assumes that a `UserAccount` class exists with appropriate attributes (username, email, password, age).
   - It relies on the `ValidationReport` class for storing validation errors, which is not provided in the snippet.



**8. Pseudo Code:**


```
// Class: UserRegistrationValidator

// Method: validate(user)
  1. Create a new ValidationReport object.
  2. If user is null:
    - Add error message "Obiekt uzytkownika jest pusty." to the report.
    - Return the report.
  3. Call validateUsername(user.getUsername(), report).
  4. Call validateEmail(user.getEmail(), report).
  5. Call validatePassword(user.getPassword(), report).
  6. Call validateAge(user.getAge(), report).
  7. Return the report.

// Method: validateUsername(username, report)
  1. If username is null or blank:
    - Add error message "Nazwa uzytkownika jest wymagana." to the report.
    - Return.
  2. If username length is less than 3 or greater than 20:
    - Add error message "Nazwa uzytkownika musi miec od 3 do 20 znakow." to the report.
  3. If username doesn't match "[a-zA-Z0-9._-]+":
    - Add error message "Nazwa uzytkownika moze zawierac tylko litery, cyfry oraz znaki: . _ -" to the report.

// Method: validateEmail(email, report)
  1. If email is null or blank:
    - Add error message "Adres e-mail jest wymagany." to the report.
    - Return.
  2. If email doesn't match "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$":
    - Add error message "Adres e-mail ma niepoprawny format." to the report.

// Method: validatePassword(password, report)
  1. If password is null or blank:
    - Add error message "Haslo jest wymagane." to the report.
    - Return.
  2. If password length is less than 8:
    - Add error message "Haslo musi miec co najmniej 8 znakow." to the report.
  3. If password doesn't contain at least one uppercase letter:
    - Add error message "Haslo musi zawierac co najmniej jedna wielka litere." to the report.
  4. If password doesn't contain at least one lowercase letter:
    - Add error message "Haslo musi zawierac co najmniej jedna mala litere." to the report.
  5. If password doesn't contain at least one digit:
    - Add error message "Haslo musi zawierac co najmniej jedna cyfre." to the report.
  6. If password doesn't contain at least one special character:
    - Add error message "Haslo musi zawierac co najmniej jeden znak specjalny." to the report.

// Method: validateAge(age, report)
  1. If age is less than 18:
    - Add error message "Uzytkownik musi miec co najmniej 18 lat." to the report.
  2. If age is greater than 120:
    - Add error message "Wiek uzytkownika jest poza realistycznym zakresem." to the report.



```




