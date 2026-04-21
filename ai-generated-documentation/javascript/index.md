![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## index.js Documentation

**1. Overview:**

This JavaScript code demonstrates a simple use case of the `ApiClient` class for making API requests. It fetches data from the JSONPlaceholder API twice, showcasing how caching can be utilized to improve performance by retrieving data from the cache on subsequent requests for the same endpoint. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** index.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})` Constructor (from `./apiClient`)**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters. 
     - **Parameters:** 
        - `baseUrl`: The base URL of the API (string). Required.
        - `options`: An object containing optional configuration settings, including:
           - `timeout`: The maximum time in milliseconds to wait for a response (number, default: 5000).
           - `retries`: The number of times to retry a failed request (number, default: 2).
     - **Return Values:** None.

   - **`get(endpoint)` Method (from `./apiClient`)**:
     - **Description:** Makes a GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved performance and reliability.
     - **Parameters:** 
        - `endpoint`: The relative path to the API endpoint (string). Required.
     - **Return Values:** An object containing:
        - `fromCache`: A boolean indicating whether the data was retrieved from the cache (true) or fetched from the server (false).
        - `data`: The parsed JSON response data.

     - **Important Logic:**
        1. Constructs the full API URL by combining the `baseUrl` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with up to `retries` attempts.
        4. Uses an `AbortController` to handle timeouts and abort requests after `timeout` milliseconds.
        5. Throws an error if the HTTP response status code is not in the 200-299 range.
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`(async () => { ... })()`**:
     - **Description:** An immediately invoked asynchronous function that handles the API request logic.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
        1. Creates an instance of `ApiClient` with the base URL "https://jsonplaceholder.typicode.com" and specified timeout and retry options.
        2. Logs a message indicating the first API request is being made.
        3. Calls the `get("/todos/1")` method on the `client` object to fetch data for the "/todos/1" endpoint. The result is stored in the `result1` variable.
        4. Logs the retrieved data (`result1`).
        5. Logs a message indicating the second API request is being made (this should use cached data).
        6. Calls the `get("/todos/1")` method again to fetch data for the same endpoint. The result is stored in the `result2` variable.
        7. Logs the retrieved data (`result2`).

   - **`try...catch` Block**:
     - **Description:** Encloses the API request logic within a `try...catch` block to handle potential errors gracefully.
     - **Important Logic:**
        1. If an error occurs during any of the API requests, the `catch` block is executed.
        2. The error message (`err.message`) is logged to the console.



**5. Pseudo Code:**

```
// Main Program Execution

  1. Create a new instance of ApiClient with:
     - Base URL: "https://jsonplaceholder.typicode.com"
     - Timeout: 4000 milliseconds
     - Retries: 3 attempts
  2. Execute the following code within an asynchronous function:
     - Log message: "Pierwsze pobranie..." (First retrieval...)
     - Call the client's get method with endpoint "/todos/1":
        - Store the returned result in variable 'result1'.
        - Log the contents of 'result1'.
     - Log message: "\nDrugie pobranie (powinno u?y? cache)...\n" (Second retrieval... should use cache...)
     - Call the client's get method with endpoint "/todos/1":
        - Store the returned result in variable 'result2'.
        - Log the contents of 'result2'.

  3. Handle potential errors:
     - If an error occurs during any API request, log the error message to the console.



```


**6. Dependencies and Libraries:**

- **`fetch` API**: This code relies on the built-in `fetch` API provided by modern web browsers for making HTTP requests. 
    - **Equivalent Libraries in Other Languages:**
        - **Java**: `java.net.HttpURLConnection`, Apache HttpClient
        - **Python**: `requests` library
        - **C++**: libcurl

- **`AbortController`**: This code utilizes the `AbortController` API for handling timeouts and aborting requests gracefully. 
    - **Equivalent Functionality in Other Languages:**
        - **Java**:  You can implement timeout logic using threads and interrupts.
        - **Python**: The `requests` library provides a `timeout` parameter for setting request time limits.
        - **C++**: You can use libraries like libcurl to set connection timeouts.



