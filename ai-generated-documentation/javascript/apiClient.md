![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.js Documentation

**1. Overview:**

This JavaScript code defines a class named `ApiClient` that provides a simplified interface for making HTTP GET requests to a remote API. It incorporates features like caching, timeout handling, and retry mechanisms to enhance reliability and performance. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})`:**
     - **Description:** Constructor for the `ApiClient` class. Initializes an instance with a base URL for API requests and optional configuration parameters.
     - **Parameters:** 
         - `baseUrl`: The base URL of the API (String). Required.
         - `options`: An object containing optional configuration settings (Object, default: {}).
             - `timeout`:  The maximum time in milliseconds to wait for a response (Number, default: 5000).
             - `retries`: The number of times to retry a failed request (Number, default: 2).
     - **Return Values:** None.

   - **`async get(endpoint)`:**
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

**5. Key Variables and Data Structures:**

   - **`baseUrl`**: A string storing the base URL of the API.
   - **`cache`**: A Map object used to store cached API responses based on their URLs.
   - **`timeout`**: A number representing the maximum time (in milliseconds) allowed for a request to complete before timing out.
   - **`retries`**: A number indicating the maximum number of times to retry a failed request.

**6. Dependencies and Libraries:**

   - **fetch API**: This code relies on the built-in `fetch` API in modern web browsers for making HTTP requests.


**7. Assumptions and Constraints:**

   - The code assumes that the provided `baseUrl` points to a valid and accessible API endpoint.
   - It expects API responses to be in JSON format.



**8. Pseudo Code:**

```
// Class: ApiClient

// Constructor: ApiClient(baseUrl, options)
  1. Set instance variable 'baseUrl' to the input 'baseUrl'.
  2. Create a new Map object and assign it to the 'cache' instance variable.
  3. If 'options' is provided:
     - Set instance variable 'timeout' to the value of 'options.timeout', or default to 5000 milliseconds if not specified.
     - Set instance variable 'retries' to the value of 'options.retries', or default to 2 if not specified.

// Method: get(endpoint)
  1. Construct the full API URL by concatenating 'baseUrl' and 'endpoint'.
  2. Check if the 'cache' contains the constructed URL:
     - If yes, return an object with 'fromCache': true and 'data': the cached data.
  3. Initialize a counter variable 'attempt' to 0.
  4. While 'attempt' is less than or equal to 'retries':
     1. Create a new AbortController object.
     2. Set a timeout using setTimeout:
        - If the timeout expires, abort the request using controller.abort().
     3. Make an asynchronous GET request to the constructed URL using fetch:
        - Pass the signal from the AbortController to allow for cancellation.
     4. Clear the timeout if the request completes successfully.
     5. Check the response status code:
        - If not successful (status code outside 200-299 range):
           - Throw an error with the HTTP status code.
     6. Parse the response body as JSON and store it in the 'cache' using the constructed URL as the key.
     7. Increment 'attempt'.
     8. If 'attempt' exceeds 'retries':
        - Throw an error indicating that all retries failed.

```



