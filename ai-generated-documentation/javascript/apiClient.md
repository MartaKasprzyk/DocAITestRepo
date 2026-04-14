![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.js Documentation

**1. Overview:**

This JavaScript code defines a class named `ApiClient` that provides a simplified interface for making HTTP GET requests to a remote API. It includes features like caching, timeout handling, and retry mechanisms to improve performance and reliability. 

**2. Package/module name:**  None (it's a standalone module)

**3. Class/file name:** apiClient.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})`:**
     - **Description:** Constructor for the `ApiClient` class. Initializes an instance with the base URL of the API and optional configuration parameters.
     - **Parameters:** 
         - `baseUrl`: The base URL of the API (String). Required.
         - `options`: An object containing optional configuration parameters (Object, default is empty object).
             - `timeout`: The maximum time in milliseconds to wait for a response (Number, default is 5000).
             - `retries`: The number of times to retry a failed request (Number, default is 2).
     - **Return Values:** None.

   - **`get(endpoint)`:**
     - **Description:** Makes an asynchronous GET request to the specified endpoint on the API. It utilizes caching, timeout handling, and retries to ensure reliable data retrieval.
     - **Parameters:** 
         - `endpoint`: The relative path to the API endpoint (String). Required.
     - **Return Values:** An object containing:
         - `fromCache`: A boolean indicating whether the data was retrieved from the cache (Boolean).
         - `data`: The response data as a JSON object (Object).
     - **Important Logic:**
         1. Constructs the full URL by combining the `baseUrl` and `endpoint`.
         2. Checks if the request URL is already cached. If so, returns the cached data.
         3. Implements a retry mechanism with a maximum of `retries` attempts.
         4. Uses an `AbortController` to handle timeouts and abort requests after `timeout` milliseconds.
         5. Throws an error if the HTTP response status code is not in the 200-299 range.
         6. Parses the JSON response data and stores it in the cache for future use.

**5. Key Variables and Data Structures:**

   - **`baseUrl`**: A private string variable storing the base URL of the API.
   - **`cache`**: A private `Map` object used to store cached API responses. The keys are URLs, and the values are the corresponding JSON data.
   - **`timeout`**: A private number variable representing the maximum time allowed for a request in milliseconds.
   - **`retries`**: A private number variable representing the maximum number of retries for a failed request.

**6. Dependencies and Libraries:**

   - **fetch API:** This code relies on the built-in `fetch` API provided by modern web browsers for making HTTP requests.


**7. Pseudo Code:**



```
// Class: ApiClient

// Constructor: ApiClient(baseUrl, options)
  1. Set instance variable 'baseUrl' to the provided value.
  2. Create a new Map object and store it in the 'cache' instance variable.
  3. Set instance variable 'timeout' to the value of the 'timeout' option (or 5000 milliseconds if not provided).
  4. Set instance variable 'retries' to the value of the 'retries' option (or 2 if not provided).

// Method: get(endpoint)
  1. Construct the full URL by concatenating 'baseUrl' and 'endpoint'.
  2. Check if the 'cache' contains the constructed URL:
    - If yes, return an object with 'fromCache': true and 'data': the cached data.
  3. Initialize a counter variable 'attempt' to 0.
  4. While 'attempt' is less than or equal to 'retries':
    1. Create a new AbortController object.
    2. Set a timeout using setTimeout:
      - If the timeout expires, abort the request using controller.abort().
    3. Make an asynchronous GET request to the constructed URL using fetch:
      - Pass the signal from the AbortController to control the request's lifetime.
    4. Clear the timeout using clearTimeout.
    5. Check if the response is successful (status code in the 200-299 range):
      - If not, throw an error with the HTTP status code.
    6. Parse the response data as JSON and store it in the 'cache' using the constructed URL as the key.
    7. Return an object with 'fromCache': false and 'data': the parsed JSON data.
    8. Increment the 'attempt' counter if the request fails.
    9. If 'attempt' exceeds 'retries', throw an error indicating all retries failed.



``` 


