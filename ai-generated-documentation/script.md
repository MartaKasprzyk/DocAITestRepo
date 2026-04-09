![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory and file presence. 

The script offers three main functionalities:

- **Generate Summary Report:** Counts files based on their extensions (e.g., `.java`, `.py`, `.js`) and writes the results to `repository-summary.txt`.
- **Check Required Structure:** Verifies if specific directories (`java`, `python`, `javascript`, `empty_folder`) and files (`pom.xml`, `config.properties`, `config.xml`) exist within the repository's root directory. 
- **Print Help Message:** Displays usage instructions when invoked with the `--help` or `-h` option.

**2. Package/module name:** N/A (Bash scripts are not typically organized into packages)

**3. Class/file name:** script.sh

**4. Detailed Documentation:**


   - **`log()` Function:**
     - **Description:** Prints a log message prefixed with the script's name and timestamp. Used for informational output during script execution.
     - **Parameters:** `$1`: A string representing the log message.
     - **Return Values:** N/A (Prints to console)

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts files with a specific extension within the repository's root directory.
     - **Parameters:** `$1`: A string representing the file extension (e.g., "java").
     - **Return Values:** An integer representing the number of files found with the specified extension.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, printing "OK" or "MISS" accordingly.
     - **Parameters:** `$1`: A string representing the path to check. `$2`: A string indicating the expected type ("file" or "dir").
     - **Return Values:** N/A (Prints to console)

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report, including file counts by extension and checks for required directory and file presence. Writes the report to `repository-summary.txt`.
     - **Parameters:** None
     - **Return Values:** N/A (Writes to file)

   - **`print_help()` Function:**
     - **Description:** Prints a help message with usage instructions for the script.
     - **Parameters:** None
     - **Return Values:** N/A (Prints to console)

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None
     - **Return Values:** N/A (Prints to console)

   - **`main()` Function:**
     - **Description:** The main entry point of the script, handling command-line arguments and calling appropriate functions based on user input.
     - **Parameters:** `$@`: An array containing all command-line arguments passed to the script.
     - **Return Values:** N/A (Executes functions)

**5. Key Variables and Data Structures:**


   - **`SCRIPT_NAME`**: A string variable holding the name of the script (`script.sh`).
   - **`REPO_ROOT`**: A string variable representing the absolute path to the repository's root directory.
   - **`SUMMARY_FILE`**: A string variable pointing to the file where the summary report is written (`repository-summary.txt`).

**6. Dependencies and Libraries:**


   - Bash: This script relies on the Bash shell for execution. 
      - Equivalent tools in other ecosystems:
         - Zsh (Unix-like systems)
         - PowerShell (Windows)



**7. Assumptions and Constraints:**

   - The script is executed within a Unix-like environment with Bash installed.
   - The repository's root directory exists and is accessible to the script.


**8. Pseudo Code:**

```
// Main Script Execution

1. Set variables:
    - SCRIPT_NAME = "script.sh"
    - REPO_ROOT = current directory of the script
    - SUMMARY_FILE = REPO_ROOT/repository-summary.txt

2. Check for command-line arguments:
    - If "--summary":
        - Call generate_summary() function
        - Print "Summary written to $SUMMARY_FILE" message
    - Else if "--check":
        - Call run_check_to_console() function
    - Else if "--help" or "-h":
        - Call print_help() function
    - Else (no arguments):
        - Call generate_summary() function
        - Print "Summary written to $SUMMARY_FILE" message

3. Exit script



// Function: log(message)

1. Print "[script.sh] [timestamp] [message]" to console

// Function: count_files_by_extension(extension)

1. Use 'find' command to locate all files with the specified extension in REPO_ROOT directory
2. Pipe the output to 'wc -l' to count the number of lines (representing files)
3. Use 'tr -d ' to remove spaces from the output, resulting in a numerical count

// Function: check_path_exists(path, type)

1. If type is "file":
    - Check if path exists and is a file using '-f' operator
2. Else (type is "dir"):
    - Check if path exists and is a directory using '-d' operator
3. Print "OK   [path]" if it exists as expected, otherwise print "MISS [path]"

// Function: generate_summary()

1. Count files for each extension: java, py, js, xml, properties, sh
2. Write the summary report to $SUMMARY_FILE:
    - Include timestamp, REPO_ROOT path
    - List file counts by extension
    - Perform required structure check using check_path_exists() function and print results

// Function: print_help()

1. Print usage instructions to console



``` 




