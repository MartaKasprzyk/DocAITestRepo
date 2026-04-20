![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) is designed to analyze a software repository's structure and generate a summary report of its contents. It counts files based on their extensions, checks for the existence of specific required directories and files, and outputs both the summary and structure check results to a text file (`repository-summary.txt`).

**2. Package/module name:**  N/A (Bash script)

**3. Class/file name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a log message prefixed with the script's name and timestamp.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None
     - **Important Logic:** Uses `printf` to format the output string.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files within the repository that have a specific file extension.
     - **Parameters:** 
       - `$1`: The target file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the count of files with the specified extension.
     - **Important Logic:** Uses `find` to locate all files matching the pattern "*.extension" and `wc -l` to count the lines (files) found.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory, printing "OK" or "MISS" accordingly.
     - **Parameters:** 
       - `$1`: The path to be checked.
       - `$2`: The type of the expected entity ("file" or "dir").
     - **Return Values:** None
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to check if the path exists and matches the specified type.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report, including file counts by extension and a structure check of required directories and files.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:** Calls `count_files_by_extension` for each supported extension, then constructs the summary report string and writes it to `repository-summary.txt`.

   - **`print_help()` Function:**
     - **Description:** Prints a help message with usage instructions and available options.
     - **Parameters:** None
     - **Return Values:** None

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the structure check of required directories and files, printing the results to the console.
     - **Parameters:** None
     - **Return Values:** None

   - **`main()` Function:**
     - **Description:** The main entry point of the script. Parses command-line arguments and calls appropriate functions based on user input.
     - **Parameters:** 
       - `$@`: All command-line arguments passed to the script.
     - **Return Values:** None
     - **Important Logic:** Uses a `case` statement to handle different options: "--summary", "--check", "--help", or no argument (default behavior).



**5. Pseudo Code:**

```
// Main Script Execution

1.  Get command line arguments using "$@".
2.  Check for help option ("--help" or "-h"):
    - If present, print the help message and exit.
3.  Check for summary option ("--summary"):
    - If present, call `generate_summary()` function to create the summary report.
4.  Check for check option ("--check"):
    - If present, call `run_check_to_console()` function to perform structure check and print results.
5.  If no specific options are provided:
    - Call `generate_summary()` function to create the summary report.

// Function: log(message)
1. Print "[script_name] message" to console, where "script_name" is obtained from "$SCRIPT_NAME".

// Function: count_files_by_extension(extension)
1. Use `find` command to locate all files with the specified extension (e.g., "*.java").
2. Pipe the output of `find` to `wc -l` to count the number of lines (files).
3. Remove any spaces from the output using `tr -d ' '` and return the result as an integer.

// Function: check_path_exists(path, type)
1. Check if the path exists:
    - If it's a file and exists, print "OK   path".
    - If it's a directory and exists, print "OK   path".
    - Otherwise, print "MISS path".

// Function: generate_summary()
1. Count files for each extension (java, py, js, xml, properties, sh) using `count_files_by_extension`.
2. Create a string containing the repository summary with:
    - Timestamp
    - Root directory
    - File counts by extension
    - Structure check results (using `check_path_exists` for required files and directories)
3. Write the summary string to `repository-summary.txt`.

// Function: print_help()
1. Print a formatted help message with usage instructions and available options.



```


**6. Edge Cases and Error Handling:**

* **Invalid File Extensions:** If an invalid file extension is provided to `count_files_by_extension`, the script will likely return an unexpected result. 
* **Missing Required Files/Directories:** The `check_path_exists` function will print "MISS" for any missing required files or directories, indicating a potential issue with the repository structure.

**7. Dependencies and Libraries:**

* This script relies on standard Bash shell features and built-in commands like `find`, `wc`, `printf`, and `echo`. No external libraries are explicitly used.



