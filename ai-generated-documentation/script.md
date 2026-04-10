![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory existence. 

The script provides options to generate the summary report, perform a structural check without generating the report, display help information, or execute the default behavior (generate summary).

**2. Package/Module Name:**  N/A (Bash scripts are not typically organized into packages)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp to the console. Used for logging information during script execution.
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
     - **Description:** Generates a repository summary report containing file counts by extension and checks for required directory existence. Writes the report to `repository-summary.txt`.
     - **Parameters:** None
     - **Return Values:** None

   - **`print_help()` Function:**
     - **Description:** Prints usage instructions and available options for the script.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the structural check of required directories without generating a report, printing "OK" or "MISS" to the console for each checked path.
     - **Parameters:** None
     - **Return Values:** None

   - **`main()` Function:**
     - **Description:** The main function that parses command-line arguments and calls appropriate functions based on user input.
     - **Parameters:** 
       - `$@`: All positional parameters passed to the script.
     - **Return Values:** None


**5. Key Variables and Data Structures:**

   - `SCRIPT_NAME`: Stores the basename of the current script file (`script.sh`).
   - `REPO_ROOT`:  Stores the absolute path to the root directory of the repository.
   - `SUMMARY_FILE`: Stores the path to the output summary report file (`repository-summary.txt`).

**6. Assumptions and Dependencies:**

   - **Bash Shell:** The script relies on a Bash shell environment for execution.
   - **File System Access:** The script requires read access to files and directories within the repository.


**7. Edge Cases and Error Handling:**

   - **Invalid Options:** If an unrecognized option is provided, the script prints an error message and displays help information.
   - **Missing Files/Directories:**  The `check_path_exists()` function handles cases where required files or directories are missing, printing "MISS" for such entries in the output.

**8. Dependencies and Libraries:**

   - This script uses built-in Bash shell features and does not rely on external libraries.



**9. Pseudo Code:**


```
// Main Script Logic:

1.  Set environment variables:
    - SCRIPT_NAME = basename of current script file
    - REPO_ROOT = path to the repository root directory (determined from script location)
    - SUMMARY_FILE = path to output summary report file

2. Parse command-line arguments:
   - If "--summary" is provided:
     - Call `generate_summary()` function
   - If "--check" is provided:
     - Call `run_check_to_console()` function
   - If "--help" or "-h" is provided:
     - Call `print_help()` function
   - Otherwise (default behavior):
     - Call `generate_summary()` function

3. Log script completion message



// Function: generate_summary()

1.  Count files by extension:
    - For each supported extension (java, py, js, xml, properties, sh):
      - Call `count_files_by_extension()` with the extension as input
      - Store the count in a variable (e.g., java_count)

2.  Write summary report to file:
    - Open `SUMMARY_FILE` for writing
    - Write timestamp, repository root path, and header information
    - Write file counts by extension using stored variables
    - Write required structure check results using `check_path_exists()` function for each directory/file

3.  Close the summary report file



// Function: run_check_to_console()

1. Log "Checking required repository structure..." message
2. For each required directory/file:
   - Call `check_path_exists()` with path and type (file or dir)
   - Print the result ("OK" or "MISS") to console



// Function: check_path_exists()

1.  Check if the provided path exists:
    - If it's a file and the expected type is "file":
      - Print "OK   $path"
    - If it's a directory and the expected type is "dir":
      - Print "OK   $path"
    - Otherwise (not matching type or not existing):
      - Print "MISS $path"



``` 


