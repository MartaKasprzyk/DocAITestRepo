![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## index.js Documentation

**1. Overview:**

This JavaScript code demonstrates a simple use case of the `ApiClient` class for making API requests. It fetches data from the JSONPlaceholder API twice, showcasing how caching can be used to improve performance by retrieving data from the cache on the second request. 

**2. Package/module name:** None specified in the code.

**3. Class/file name:** index.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})` Constructor (from `./apiClient`)**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters. 
     - **Parameters:** 
        - `baseUrl`: A string representing the base URL of the API (required).
        - `options`: An object containing optional configuration settings, including:
           - `timeout`: The maximum time in milliseconds to wait for a response (default: 5000).
           - `retries`: The number of times to retry a failed request (default: 2).
     - **Return Values:** None.

   - **`get(endpoint)` Method (from `./apiClient`)**:
     - **Description:** Makes an asynchronous GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved performance and robustness.
     - **Parameters:** 
        - `endpoint`: A string representing the relative path to the API endpoint (required).
     - **Return Values:** An object containing:
        - `fromCache`: A boolean indicating whether the data was retrieved from the cache (true) or fetched from the server (false).
        - `data`: The parsed JSON response data.
     - **Important Logic:**
        1. Constructs the full API URL by combining the `baseUrl` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with a maximum of `retries` attempts.
        4. Uses an `AbortController` to handle timeouts and abort requests after `timeout` milliseconds.
        5. Throws an error if the HTTP response status code is not in the 200-299 range.
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`(async () => { ... })()`**:
     - **Description:** An immediately invoked asynchronous function that handles the API request logic.
     - **Parameters:** None.
     - **Return Values:** None.
     - **Important Logic:**
        1. Creates a new `ApiClient` instance with the base URL "https://jsonplaceholder.typicode.com" and specified timeout and retry options.
        2. Logs a message indicating the first API request is being made.
        3. Calls the `get("/todos/1")` method on the `client` object to fetch data for the specific endpoint.
        4. Logs the received response data.
        5. Logs a message indicating the second API request is being made (should use cache).
        6. Calls the `get("/todos/1")` method again to fetch data for the same endpoint.
        7. Logs the received response data.

   - **`try...catch` Block**:
     - **Description:** Encloses the asynchronous API request logic within a `try...catch` block to handle potential errors gracefully.
     - **Important Logic:**
        1. If an error occurs during any of the API requests, the `catch` block is executed.
        2. Logs an error message including the error details (`err.message`).



**5. Dependencies and Libraries:**

   - **fetch API**: This code relies on the built-in `fetch` API provided by modern web browsers for making HTTP requests.


**6. Pseudo Code:**

```
// Main Program Logic

1. Create a new ApiClient object with:
    - Base URL: "https://jsonplaceholder.typicode.com"
    - Timeout: 4000 milliseconds
    - Retries: 3 attempts
2. Execute the following code within an asynchronous function:
    1. Log a message indicating the first API request is being made.
    2. Call the 'get("/todos/1")' method on the ApiClient object to fetch data for the specified endpoint.
    3. If the request is successful:
        - Log the received response data.
    4. If the request fails:
        - Handle the error according to the defined retry and timeout mechanisms in the ApiClient class.
    5. Log a message indicating the second API request is being made (should use cache).
    6. Call the 'get("/todos/1")' method again on the ApiClient object to fetch data for the same endpoint.
    7. If the request is successful:
        - Log the received response data.
    8. If the request fails:
        - Handle the error according to the defined retry and timeout mechanisms in the ApiClient class.

3. Implement a try...catch block around the asynchronous function to handle potential errors during API requests.
    1. If an error occurs, log an error message including the error details.



```


