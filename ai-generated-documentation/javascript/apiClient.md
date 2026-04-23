![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.js Documentation

**1. Overview:**

This JavaScript code defines a class named `ApiClient` that provides a simplified interface for making HTTP GET requests to an API. It includes features like caching, timeout handling, and retry mechanisms to improve performance and robustness. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.js

**4. Detailed Documentation:**

   - **`ApiClient(baseUrl, options = {})` Constructor:**
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters.
     - **Parameters:** 
        - `baseUrl`: The base URL of the API (String). Required.
        - `options`: An object containing optional configuration settings (Object, default is empty object).
           - `timeout`:  The maximum time in milliseconds to wait for a response before aborting the request (Number, default is 5000).
           - `retries`: The number of times to retry a failed request (Number, default is 2).
     - **Return Values:** None.

   - **`async get(endpoint)` Method:**
     - **Description:** Makes an asynchronous GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved reliability.
     - **Parameters:** 
        - `endpoint`: The relative path to the API endpoint (String). Required.
     - **Return Values:** An object containing:
           - `fromCache`: A boolean indicating whether the data was retrieved from the cache (Boolean).
           - `data`: The parsed JSON response data (Object or Array).
     - **Important Logic:**
        1. Constructs the full API URL by combining the `baseUrl` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with up to `retries` attempts.
        4. Uses an `AbortController` to handle timeouts and abort requests after `timeout` milliseconds.
        5. Throws an error if the HTTP response status code is not in the 200-299 range.
        6. Parses the JSON response data and stores it in the cache for future use.

**5. Key Variables and Data Structures:**

   - **`baseUrl`**: A private string variable storing the base URL of the API.
   - **`cache`**: A private `Map` object used to store cached API responses based on their URLs.
   - **`timeout`**: A private number variable representing the maximum request timeout in milliseconds.
   - **`retries`**: A private number variable representing the maximum number of retry attempts for failed requests.

**6. Dependencies and Libraries:**

   - **fetch API**: This built-in JavaScript API is used to make HTTP requests.


**7. Assumptions:**

   - The `baseUrl` provided during initialization points to a valid API endpoint.
   - The API returns JSON data in the response body.



**8. Pseudo Code:**



```
// Class: ApiClient

// Constructor: ApiClient(baseUrl, options = {})
  1. Set 'baseUrl' to the provided value.
  2. Create a new Map object and store it as 'cache'.
  3. Set 'timeout' to 5000 milliseconds if not provided in 'options', otherwise use the provided value.
  4. Set 'retries' to 2 if not provided in 'options', otherwise use the provided value.

// Method: get(endpoint)
  1. Construct the full API URL by concatenating 'baseUrl' and 'endpoint'.
  2. Check if the constructed URL exists in the 'cache':
    - If yes, return an object with 'fromCache' set to true and the cached data.
  3. Initialize 'attempt' counter to 0.
  4. While 'attempt' is less than or equal to 'retries':
    - Create a new AbortController object.
    - Set a timeout using setTimeout:
      - If the timeout expires, abort the request using controller.abort().
    - Make an asynchronous GET request to the constructed URL using fetch API with the signal from the AbortController.
    - Clear the timeout using clearTimeout.
    - Check if the response is successful (status code in the 200-299 range):
      - If yes:
        - Parse the JSON response data.
        - Store the parsed data in the 'cache' with the constructed URL as the key.
        - Return an object with 'fromCache' set to false and the parsed data.
    - If no, increment 'attempt' counter.
    - If 'attempt' exceeds 'retries', throw an error indicating that all retries failed.



```

