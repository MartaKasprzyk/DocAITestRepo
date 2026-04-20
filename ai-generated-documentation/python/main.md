![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## main.py Documentation

**1. Overview:**

This Python script demonstrates the usage of a custom `ApiClient` class to make asynchronous HTTP GET requests to a public API (JSONPlaceholder). It showcases how the `ApiClient` handles caching, timeout settings, and retries for improved performance and robustness. The script makes two identical requests to retrieve data about a specific todo item (`/todos/1`) and highlights how the second request utilizes cached data, demonstrating the efficiency of the implemented caching mechanism.

**2. Package/module name:** None specified in the code.

**3. Class/file name:** main.py

**4. Detailed Documentation:**

   - **`main()` Function**:
     - **Description:** The entry point of the script. It initializes an `ApiClient` object, makes two GET requests to the JSONPlaceholder API, and prints the results.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
        1. Creates an instance of `ApiClient` with a base URL (`https://jsonplaceholder.typicode.com`), timeout (4 seconds), and retry count (3).
        2. Calls the `get()` method on the `client` object to retrieve data from `/todos/1`. Prints the result of the first request.
        3. Calls the `get()` method again for the same endpoint, demonstrating how caching is utilized for subsequent requests. Prints the result of the second request.

   - **`ApiClient` Class (from api_client.py)**: Refer to the separate documentation provided for `api_client.py`.


**5. Dependencies and Libraries:**
   - **requests**: This code relies on the `requests` library for making HTTP requests in Python. 
      - Equivalent libraries in other languages:
         - Java: OkHttp, Apache HttpClient
         - JavaScript: Axios, Fetch API
         - C++: libcurl

**6. Pseudo Code:**

```
// Script Execution: main() function

  1. Create an instance of ApiClient with the following parameters:
    - base_url: "https://jsonplaceholder.typicode.com"
    - timeout: 4 seconds
    - retries: 3
  2. Print a message indicating the first request is being made.
  3. Call the get() method of the ApiClient instance with the endpoint "/todos/1".
  4. Print the returned data from the API call.
  5. Print a message indicating the second request is being made (should use cache).
  6. Call the get() method again with the same endpoint "/todos/1".
  7. Print the returned data from the API call.



```

**Note:** The pseudocode does not explicitly detail the internal logic of the `ApiClient` class, as it is documented separately. 


