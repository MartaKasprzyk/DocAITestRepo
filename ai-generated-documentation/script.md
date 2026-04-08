![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Script.sh Documentation

**1. Overview:**

This Bash script (`script.sh`) analyzes a software repository's structure and generates a summary report detailing file counts by extension and checks for required directory existence. 

**2. Package/Module Name:**  N/A (Bash scripts are not typically organized into packages or modules)

**3. Class/File Name:** `script.sh`

**4. Detailed Documentation:**

   - **`log()` Function:**
     - **Description:** Prints a message prefixed with the script's name and timestamp to the console.
     - **Parameters:** 
       - `$1`: The message to be logged.
     - **Return Values:** None.
     - **Important Logic:** Uses `printf` for formatted output, ensuring consistent logging format.

   - **`count_files_by_extension()` Function:**
     - **Description:** Counts the number of files with a specific extension within the repository.
     - **Parameters:** 
       - `$1`: The file extension (e.g., "java", "py").
     - **Return Values:** An integer representing the file count.
     - **Important Logic:** Uses `find` to locate files matching the extension and `wc -l` to count them, removing whitespace from the output using `tr -d ' '`.

   - **`check_path_exists()` Function:**
     - **Description:** Checks if a given path exists and is either a file or directory. Prints "OK" if it exists as expected, "MISS" otherwise.
     - **Parameters:** 
       - `$1`: The path to check.
       - `$2`: The type of the expected entity ("file" or "dir").
     - **Return Values:** None.
     - **Important Logic:** Uses conditional statements (`[[ ]]`) to determine file/directory existence based on the provided type and prints appropriate messages.

   - **`generate_summary()` Function:**
     - **Description:** Generates a repository summary report including file counts by extension and checks for required directory existence.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** Calls `count_files_by_extension()` to get file counts for various extensions, then constructs the summary report string and writes it to `repository-summary.txt`. Also calls `check_path_exists()` to verify required directory existence and includes those results in the summary.

   - **`print_help()` Function:**
     - **Description:** Prints a help message with usage instructions and available options.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** Uses `cat <<'EOF'` to define multiline output for the help message.

   - **`run_check_to_console()` Function:**
     - **Description:** Performs the required structure check and prints the results to the console.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:** Calls `check_path_exists()` for each required directory/file, printing "OK" or "MISS" based on the result.

   - **`main()` Function:**
     - **Description:** The main entry point of the script. Parses command-line arguments and calls appropriate functions based on user input.
     - **Parameters:** `$@`: All command-line arguments passed to the script.
     - **Return Values:** None.
     - **Important Logic:** Uses a `case` statement to handle different options: "--summary", "--check", "--help", or no argument (default behavior). Calls relevant functions based on the chosen option and logs messages accordingly.

**5. Dependencies and Libraries:**

* Bash: The script relies on the Bash shell for execution.


**6. Pseudo Code:**



```
// Script Execution

1. **Initialize Variables:**
   - Set `SCRIPT_NAME` to the basename of the current script file.
   - Set `REPO_ROOT` to the directory containing the script.
   - Set `SUMMARY_FILE` to the path for the repository summary report.

2. **Handle Command Line Arguments:**
   - Check if any arguments are provided.
     - If "--summary" is provided:
       - Call `generate_summary()` function.
       - Log a message indicating successful summary generation and file location.
     - If "--check" is provided:
       - Call `run_check_to_console()` function.
     - If "--help" is provided:
       - Call `print_help()` function to display usage instructions.
     - If no arguments are provided (default behavior):
       - Call `generate_summary()` function.
       - Log a message indicating successful summary generation and file location.

3. **Exit Script:**
   - Exit with status code 0 (success) if all operations complete successfully.



```




