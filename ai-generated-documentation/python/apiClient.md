![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a simple `ApiClient` class for interacting with an API. It provides a basic implementation for making GET requests to a specified base URL, handling retries in case of errors, and implementing a rudimentary caching mechanism. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)`:**
     - **Description:** Constructor for the `ApiClient` class. Initializes instance variables: 
         - `base_url`: The base URL of the API.
         - `timeout`: Timeout in seconds for each request (default is 5).
         - `retries`: Number of retries to attempt if a request fails (default is 2).
         - `cache`: An empty dictionary used for caching API responses.

     - **Parameters:**
         - `base_url`: The base URL of the API (string).
         - `timeout`: Timeout in seconds for each request (integer, default is 5).
         - `retries`: Number of retries to attempt if a request fails (integer, default is 2).

     - **Return Values:** None.

   - **`get(self, endpoint)`:**
     - **Description:** Sends a GET request to the specified API endpoint and returns the response data. It first checks if the response for this endpoint is already cached. If so, it returns the cached data. Otherwise, it attempts to make the request up to `retries` times, handling potential errors and timeouts.

     - **Parameters:**
         - `endpoint`: The API endpoint path (string).

     - **Return Values:** A dictionary containing:
         - `"from_cache"`: Boolean indicating whether the data was retrieved from cache (True) or fetched fresh (False).
         - `"data"`: The JSON response data from the API.

     - **Important Logic:**
         - Implements a retry mechanism with exponential backoff (waiting 0.5 seconds between retries).
         - Raises a `RuntimeError` if all retries fail.
         - Caches successful responses in the `cache` dictionary for future use.


**5. Key Variables and Data Structures:**

   - **`base_url`**: A string representing the base URL of the API.
   - **`timeout`**: An integer representing the timeout duration (in seconds) for each request.
   - **`retries`**: An integer representing the maximum number of retries allowed for a failed request.
   - **`cache`**: A dictionary used to store cached API responses, keyed by the URL endpoint.

**6. Dependencies and Libraries:**

   - **requests**: This Python library is used for making HTTP requests. Equivalent libraries in other languages include:
      - Java: `OkHttp`, `Apache HttpClient`
      - JavaScript (Node.js): `axios`, `node-fetch`
      - C++: `libcurl`



**7. Assumptions and Constraints:**

   - The API follows standard HTTP conventions for GET requests and JSON responses.
   - The code assumes that the provided `base_url` is a valid URL.


**8. Pseudo Code:**

```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Set instance variable 'base_url' to the provided value.
  2. Set instance variable 'timeout' to 5 seconds if not provided, otherwise use the given value.
  3. Set instance variable 'retries' to 2 if not provided, otherwise use the given value.
  4. Initialize an empty dictionary 'cache' to store API responses.

// Method: get(self, endpoint)
  1. Construct the full URL by combining 'base_url' and 'endpoint'.
  2. Check if the constructed URL exists in the 'cache':
     - If yes:
        - Return a dictionary containing "from_cache": True and the cached data from 'cache'.
     - If no:
        1. Set attempt counter to 0.
        2. While attempt is less than or equal to 'retries':
           - Try to send a GET request to the constructed URL using the 'requests' library with the specified timeout.
           - Check the response status code:
              - If status code is 200 (OK):
                 - Parse the JSON response data.
                 - Store the parsed data in the 'cache' dictionary using the constructed URL as the key.
                 - Return a dictionary containing "from_cache": False and the parsed data.
              - Otherwise:
                 - Increment the attempt counter.
                 - If attempt exceeds 'retries':
                    - Raise a RuntimeError indicating that all retries failed, including the error message from the exception.
                 - Wait for 0.5 seconds before retrying.



```