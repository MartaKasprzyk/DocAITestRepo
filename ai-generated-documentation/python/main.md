![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class for making API requests. It fetches data from the JSONPlaceholder API twice, showcasing how caching improves performance by retrieving the second request from the cache instead of making a new network call. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()` Function**:
     - **Description:** The entry point of the script. It initializes an `ApiClient` object, makes two API requests to retrieve data for a specific todo item, and prints the results.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
        1. Creates an instance of `ApiClient` with:
           - `base_url`: "https://jsonplaceholder.typicode.com" (the API endpoint).
           - `timeout`: 4 seconds (maximum time to wait for a response).
           - `retries`: 3 attempts (number of times to retry failed requests).
        2. Prints "Pierwsze pobranie..." indicating the first request.
        3. Calls `client.get("/todos/1")` to retrieve data for todo item with ID 1. The result is stored in `result_1`.
        4. Prints `result_1`, which contains the fetched data and information about whether it was retrieved from cache or not.
        5. Prints "Drugie pobranie (powinno u?y? cache)...".
        6. Calls `client.get("/todos/1")` again to retrieve the same data. The result is stored in `result_2`.
        7. Prints `result_2`, which should indicate that the data was retrieved from the cache due to caching implemented in `ApiClient`.

   - **`ApiClient` Class (Assumed):** This class is imported from `api_client.py` and not defined within `main.py`. It's assumed to have methods like `get()` for making API requests, handling caching, timeouts, and retries.



**5. Pseudo Code:**

```
// main.py

1. Create an instance of ApiClient with:
   - base_url: "https://jsonplaceholder.typicode.com"
   - timeout: 4 seconds
   - retries: 3 attempts

2. Print "Pierwsze pobranie..."

3. Call client.get("/todos/1") to retrieve data for todo item with ID 1. Store the result in variable 'result_1'.

4. Print 'result_1' (containing fetched data and cache information).

5. Print "Drugie pobranie (powinno u?y? cache)...".

6. Call client.get("/todos/1") again to retrieve the same data. Store the result in variable 'result_2'.

7. Print 'result_2' (should indicate data retrieved from cache).



```


**6. Dependencies and Libraries:**

- **`requests`**: This code relies on the `requests` library for making HTTP requests.
    - **Equivalent Libraries in Other Languages:**
        - **Java**: `OkHttp`, Apache HttpClient
        - **Python**:  (already used)
        - **C++**: libcurl



