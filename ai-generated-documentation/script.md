![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory and file existence. 

**2. Package/module name:**  N/A (Bash script)

**3. Class/file name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name to the console. Used for logging information and status updates.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:**
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, printing "OK" or "MISS" accordingly.
     - **Parameters:**
       - `$1`: The path to be checked.
       - `$2`: The type of the expected entity ("file" or "dir").
     - **Return Values:** None

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report, including file counts by extension and checks for required directory/file existence. Writes the summary to `repository-summary.txt`.
     - **Parameters:** None
     - **Return Values:** None

   - **`print_help()` Function:**
     - **Description:** Prints usage instructions and available options for the script.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check, printing "OK" or "MISS" for each directory/file existence check to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`main()` Function:**
     - **Description:** The main function that parses command-line arguments and calls appropriate functions based on user input.
     - **Parameters:** 
       - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None

**5. Dependencies and Libraries:**

* Bash: This script relies on the Bash shell interpreter for execution.


**6. Pseudo Code:**



```
// Main Script Execution

1.  Get command line arguments using "$@".
2.  Check if any options are provided:
    - If "--summary" is provided:
        - Call `generate_summary()` function to create the summary report.
        - Log a message indicating successful summary generation and file location.
    - If "--check" is provided:
        - Call `run_check_to_console()` function to perform structure checks and print results to console.
    - If "--help" or "-h" is provided:
        - Call `print_help()` function to display usage instructions.
    - If no options are provided:
        - Call `generate_summary()` function to create the summary report.
        - Log a message indicating successful summary generation and file location.
3.  If an unknown option is provided:
    - Log an error message indicating the unrecognized option.
    - Call `print_help()` function to display usage instructions.
    - Exit with an error code (1).



```

**7. Edge Cases and Error Handling:**


* **Missing Files/Directories:** The script checks for required files and directories using `check_path_exists()`. If a file or directory is missing, it prints "MISS" to the console.
* **Invalid Extension:**  The `count_files_by_extension()` function assumes valid file extensions are provided as input. 
* **Unknown Options:** The script handles unknown options by logging an error message and displaying help information.



