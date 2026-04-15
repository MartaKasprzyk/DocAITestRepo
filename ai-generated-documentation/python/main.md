![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to make HTTP GET requests to a public API (JSONPlaceholder). It showcases how the `ApiClient` handles caching for efficiency by retrieving the same data twice and comparing the results. 

**2. Package/module name:**  None (assuming this is a standalone script)

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()`:**
     - **Description:** The entry point of the script. It initializes an `ApiClient` instance, makes two GET requests to the same API endpoint, and prints the results.
     - **Parameters:** None
     - **Return Values:** None
     - **Important Logic:**
       1. Creates an instance of `ApiClient` with a base URL (`https://jsonplaceholder.typicode.com`), timeout (4 seconds), and retries (3 attempts).
       2. Calls `client.get("/todos/1")` to retrieve data for the todo with ID 1. Prints the result.
       3. Calls `client.get("/todos/1")` again, expecting the response to be retrieved from the cache due to the caching mechanism implemented in `ApiClient`. Prints the result.

   - **`ApiClient` (from api_client.py):**  (Refer to the documentation provided earlier for details on this class)


**5. Pseudo Code:**



```
// Script: main.py

1. Create an instance of ApiClient with:
    - base_url: "https://jsonplaceholder.typicode.com"
    - timeout: 4 seconds
    - retries: 3 attempts

2. Print "Pierwsze pobranie..."

3. Call client.get("/todos/1") to retrieve data for todo with ID 1:
    - Store the result in variable result_1
    - Print result_1

4. Print "\nDrugie pobranie (powinno u?y? cache)...\n"

5. Call client.get("/todos/1") again:
    - Store the result in variable result_2
    - Print result_2



```


**Dependencies and Libraries:**

* **requests:** This Python library is used for making HTTP requests. 

   - **Equivalent libraries in other languages:**
     - Java: OkHttp, Apache HttpClient
     - C++: libcurl
     - JavaScript: Axios, Fetch API




