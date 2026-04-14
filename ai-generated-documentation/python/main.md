![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to make asynchronous HTTP GET requests to a public API (JSONPlaceholder). It showcases how caching and retry mechanisms can be implemented for reliable data retrieval. The script makes two identical requests to retrieve data about a specific todo item (`/todos/1`). The second request leverages the cache, demonstrating faster retrieval times.

**2. Package/module name:** None (it's a standalone module)

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()`:**
     - **Description:** This function orchestrates the API interaction and output. It initializes an `ApiClient` instance, makes two GET requests to the specified endpoint, and prints the results.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
         1. Creates an instance of `ApiClient` with a base URL (`https://jsonplaceholder.typicode.com`), timeout (4 seconds), and retry attempts (3).
         2. Calls `client.get("/todos/1")` to retrieve data for the first time, printing the result.
         3. Calls `client.get("/todos/1")` again, which should utilize the cached response due to the same endpoint being requested. Prints the result.

   - **`ApiClient` (from api_client.py):** This class is assumed to be defined in a separate file (`api_client.py`) and provides functionality for making asynchronous HTTP GET requests with caching, timeout handling, and retry mechanisms. Refer to its documentation for detailed information about its methods and properties.

**5. Key Variables and Data Structures:**
   - `client`: An instance of the `ApiClient` class used to interact with the API.


**6. Dependencies and Libraries:**

   - **requests:** This code relies on the `requests` library for making HTTP requests. Equivalent libraries in other languages include:
      - Java: OkHttp, Apache HttpClient
      - Python: urllib3
      - C++: libcurl



**7. Pseudo Code:**


```
// Function: main()

  1. Create an instance of ApiClient named 'client' with the following parameters:
    - base_url: "https://jsonplaceholder.typicode.com"
    - timeout: 4 seconds
    - retries: 3 attempts
  2. Print "Pierwsze pobranie..." to the console.
  3. Call client.get("/todos/1") and store the result in 'result_1'.
  4. Print 'result_1' to the console.
  5. Print "\nDrugie pobranie (powinno u?y? cache)...\n" to the console.
  6. Call client.get("/todos/1") again and store the result in 'result_2'.
  7. Print 'result_2' to the console.

```



