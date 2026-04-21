![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory existence. 

The script can be run with various options:

- `--summary`: Generates the repository summary file (`repository-summary.txt`).
- `--check`: Prints a check of required repository structure to the console.
- `--help`: Displays this help message.

By default, the script generates the summary file and prints a short status message.


**2. Package/module name:**  N/A (Bash Script)

**3. Class/file name:** script.sh

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a log message prefixed with the script's name and timestamp.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None
     - **Important Logic:** Uses `printf` for formatted output, ensuring consistent logging format.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.
     - **Important Logic:** Uses `find` to locate files matching the pattern, pipes the output to `wc -l` for counting lines, and uses `tr -d ' '` to remove whitespace from the output.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory. Prints "OK" if it exists as expected, otherwise prints "MISS".
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of the path ("file" or "dir").
     - **Return Values:** None
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to check if the path exists and matches the specified type.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary file containing file counts by extension and checks for required directory existence.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `count_files_by_extension()` to get file counts for various extensions. Prints the summary information to the `SUMMARY_FILE` using curly braces (`{}`) for output redirection.

   - **`print_help()` Function:**
     - **Description:** Prints a help message with usage instructions and available options.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Uses `cat <<'EOF'` to define the help message as a multiline string.

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `check_path_exists()` for each required path in the repository.

   - **`main()` Function:**
     - **Description:** The main function that handles command line arguments and calls appropriate functions based on user input.
     - **Parameters:** 
       - `$@`: All positional parameters passed to the script.
     - **Return Values:** None
     - **Important Logic:** Uses a `case` statement to process command line options. Calls relevant functions based on the selected option and prints appropriate messages.

**5. Pseudo Code:**



```
// Main Script Execution

1.  Get command line arguments using "$@".
2.  Check for help option ("--help" or "-h"):
    - If present, print help message and exit.
3.  Check for summary option ("--summary"):
    - If present, call `generate_summary()` function to create the summary file.
4.  Check for check option ("--check"):
    - If present, call `run_check_to_console()` function to print structure check results.
5.  If no options are provided:
    - Call `generate_summary()` function to create the summary file.
6.  Print a short status message indicating successful execution.



```

**6. Edge Cases and Error Handling:**

- **Invalid Options:** If an unrecognized option is provided, the script prints an error message and displays the help message.
- **Missing Files/Directories:** The `check_path_exists()` function identifies missing files or directories by printing "MISS" for those paths. 
- **File Permissions:**  The script assumes sufficient permissions to read files and directories within the repository.

**7. Dependencies and Libraries:**

- This script relies on built-in Bash shell features and utilities like `find`, `wc`, `printf`, and redirection operators (`>`). No external libraries are explicitly used.



