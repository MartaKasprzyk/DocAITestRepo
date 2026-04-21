![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.js Documentation

**1. Overview:**

This JavaScript code defines a class named `ApiClient` that provides a simplified interface for making HTTP GET requests to a remote API. It includes features like caching, timeout handling, and retry mechanisms to improve performance and robustness. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})` Constructor:**
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters.
     - **Parameters:** 
        - `baseUrl`: The base URL of the API (string). Required.
        - `options`: An object containing optional configuration settings, including:
           - `timeout`: The maximum time in milliseconds to wait for a response (number, default: 5000).
           - `retries`: The number of times to retry a failed request (number, default: 2).
     - **Return Values:** None.

   - **`get(endpoint)` Method:**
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

**5. Key Variables and Data Structures:**

   - **`baseUrl`**: A string variable storing the base URL of the API.
   - **`cache`**: A `Map` object used to store cached API responses based on their URLs.
   - **`timeout`**: A number representing the maximum time in milliseconds allowed for a request to complete before being aborted.
   - **`retries`**: A number indicating the maximum number of times a failed request will be retried.

**6. Dependencies and Libraries:**

   - **fetch API**: This code relies on the built-in `fetch` API provided by modern web browsers for making HTTP requests.


**7. Pseudo Code:**



```
// Class: ApiClient

// Constructor: ApiClient(baseUrl, options = {})
  1. Set 'baseUrl' to the provided value.
  2. Create a new Map object and assign it to 'cache'.
  3. Set 'timeout' to the value of 'options.timeout' or 5000 if not provided.
  4. Set 'retries' to the value of 'options.retries' or 2 if not provided.

// Method: get(endpoint)
  1. Construct the full API URL by concatenating 'baseUrl' and 'endpoint'.
  2. Check if the 'cache' contains the constructed URL:
     - If yes, return an object with 'fromCache': true and 'data': the cached data.
  3. Initialize 'attempt' to 0.
  4. While 'attempt' is less than or equal to 'retries':
     1. Create a new AbortController object.
     2. Set a timeout using setTimeout:
        - If the request takes longer than 'timeout' milliseconds, abort the request using controller.abort().
     3. Make an HTTP GET request to the constructed URL using fetch:
        - Pass the signal from the AbortController to control the request lifetime.
     4. Clear the timeout using clearTimeout.
     5. Check if the response is successful (status code in the 200-299 range):
        - If not, throw an error with the HTTP status code.
     6. Parse the JSON response data using await response.json().
     7. Store the parsed data in the 'cache' using the constructed URL as the key.
     8. Return an object with 'fromCache': false and 'data': the parsed response data.
     9. Increment 'attempt'.
     10. If 'attempt' exceeds 'retries', throw an error indicating that all retries failed.



```

**8. Edge Cases and Error Handling:**


- **Network Errors:** The `fetch` API handles network errors by throwing a corresponding exception. This is caught within the retry loop, allowing for potential retries.
- **Timeout Errors:** The `AbortController` ensures that requests are aborted after the specified timeout period (`this.timeout`). This prevents the application from hanging indefinitely if a request takes too long to complete.
- **Invalid HTTP Responses:** If the server returns an HTTP status code outside the 200-299 range, an error is thrown indicating the specific status code.



