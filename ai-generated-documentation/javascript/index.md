![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## index.js Documentation

**1. Overview:**

This JavaScript code demonstrates a simple use case of the `ApiClient` class for making API requests. It fetches data from the JSONPlaceholder API twice, showcasing how caching can be used to improve performance by retrieving data from the cache on subsequent requests for the same endpoint. The code includes basic error handling using a `try...catch` block to gracefully handle potential issues during API calls.

**2. Package/module name:** None specified in the code.

**3. Class/file name:** index.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})`:**
     - **Description:** Constructor for the `ApiClient` class (defined in a separate file `apiClient.js`). Initializes an instance with a base URL for API requests and optional configuration parameters.
     - **Parameters:** 
         - `baseUrl`: The base URL of the API (String). Required.
         - `options`: An object containing optional configuration settings (Object, default: {}).
             - `timeout`:  The maximum time in milliseconds to wait for a response (Number, default: 5000).
             - `retries`: The number of times to retry a failed request (Number, default: 2).
     - **Return Values:** None.

   - **`client.get(endpoint)`:**
     - **Description:** Asynchronously fetches data from the specified API endpoint using the configured base URL and caching mechanism.
     - **Parameters:** 
         - `endpoint`: The relative path to the API endpoint (String). Required.
     - **Return Values:** A Promise that resolves with an object containing:
         - `fromCache`: A boolean indicating whether the data was retrieved from the cache (Boolean).
         - `data`: The fetched data as a JSON object (Object).
     - **Important Logic:**
         1. Constructs the full API URL by combining the `baseUrl` and `endpoint`.
         2. Checks if the request URL is already cached. If so, returns the cached data immediately.
         3. Implements a retry mechanism with a maximum of `retries` attempts.
         4. For each attempt:
             - Sets up an AbortController to handle timeouts.
             - Makes a GET request using `fetch`, signaling it with the AbortController's signal to allow for timeout cancellation.
             - Clears the timeout if the request completes successfully.
             - Checks the HTTP response status code. If not successful (not in the 200-299 range), throws an error.
             - Parses the response body as JSON and stores it in the cache.
         5. Returns the fetched data along with a flag indicating whether it was retrieved from the cache or not.

   - **`console.log(...)`:**
     - **Description:** Prints messages to the console for debugging and output purposes.


**5. Key Variables and Data Structures:**

   - `client`: An instance of the `ApiClient` class, configured with the base URL and options.



**6. Dependencies and Libraries:**

   - **fetch API**: This code relies on the built-in `fetch` API in modern web browsers for making HTTP requests.
   - **apiClient.js**: This file is assumed to be present in the same directory as `index.js` and contains the implementation of the `ApiClient` class.



**7. Assumptions and Constraints:**

   - The code assumes that the provided base URL points to a valid and accessible API endpoint (https://jsonplaceholder.typicode.com).
   - It expects API responses to be in JSON format.


**8. Pseudo Code:**

```
// Main Program Logic

1. Initialize an instance of the ApiClient class named 'client' using:
    - The base URL "https://jsonplaceholder.typicode.com"
    - Configuration options with a timeout of 4000 milliseconds and 3 retries.

2. Execute the following code within a try...catch block to handle potential errors:
   1. Print the message "Pierwsze pobranie..." (First retrieval...) to the console.
   2. Call the 'get' method on the 'client' instance with the endpoint "/todos/1" and store the result in the variable 'result1'. This will retrieve data from the API asynchronously.
   3. Print the contents of 'result1' to the console.

   4. Print the message "Drugie pobranie (powinno u?y? cache)..."(Second retrieval... should use cache...) to the console.
   5. Call the 'get' method on the 'client' instance again with the endpoint "/todos/1" and store the result in the variable 'result2'. This will likely retrieve data from the cache due to caching mechanism implemented in ApiClient.
   6. Print the contents of 'result2' to the console.

3. If an error occurs during any of the API calls:
    - Print an error message "B??d:" (Error:) followed by the error message retrieved from 'err.message' to the console.



```