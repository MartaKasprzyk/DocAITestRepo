![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python code defines a class named `ApiClient` that simplifies making API requests with features like caching, timeout handling, and retries for improved reliability. It utilizes the `requests` library to interact with APIs. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient(self, base_url, timeout=5, retries=2)` Constructor**:
     - **Description:** Initializes an `ApiClient` object with a base URL for API requests and optional configuration parameters. 
     - **Parameters:**
        - `base_url`: The base URL of the API (String). Required.
        - `timeout`:  The maximum time in seconds to wait for a response before aborting the request (Number, default is 5).
        - `retries`: The number of times to retry a failed request (Number, default is 2).
     - **Return Values:** None.

   - **`get(self, endpoint)` Method**:
     - **Description:** Makes an asynchronous GET request to the specified API endpoint and returns the response data. It utilizes caching, timeout handling, and retries for improved reliability.
     - **Parameters:** 
        - `endpoint`: The relative path to the API endpoint (String). Required.
     - **Return Values:** An object containing:
           - `from_cache`: A boolean indicating whether the data was retrieved from the cache (Boolean).
           - `data`: The parsed JSON response data (Object or Array).
     - **Important Logic:**
        1. Constructs the full API URL by combining the `base_url` and `endpoint`.
        2. Checks if the request URL is already cached. If so, returns the cached data.
        3. Implements a retry mechanism with up to `retries` attempts.
        4. Uses a timeout of `self.timeout` seconds for each request.
        5. Throws an exception if the HTTP response status code is not 200 (OK).
        6. Parses the JSON response data and stores it in the cache for future use.

   - **`cache` Attribute**:
     - **Description:** A dictionary used to store cached API responses, keyed by the request URL.


**5. Dependencies and Libraries:**

   - **requests**: This Python library is used for making HTTP requests. 

**6. Assumptions:**

   - The code assumes that the `requests` library is installed and available.
   - It assumes that the target API returns valid JSON data in its responses.



**7. Pseudo Code:**


```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Set `self.base_url` to the provided `base_url`.
  2. Set `self.timeout` to the provided `timeout` value (default 5 seconds).
  3. Set `self.retries` to the provided `retries` value (default 2).
  4. Initialize an empty dictionary `self.cache` to store cached responses.

// Method: get(self, endpoint)
  1. Construct the full API URL by combining `self.base_url` and `endpoint`.
  2. Check if the constructed URL exists in `self.cache`:
     - If yes, return a dictionary with `from_cache` set to True and the cached data.
  3. Set `attempt` counter to 0.
  4. While `attempt` is less than or equal to `self.retries`:
     - Try:
       - Make a GET request to the constructed URL using `requests.get()`, with timeout set to `self.timeout`.
       - Check if the response status code is 200 (OK):
         - If yes, parse the JSON response data and store it in `self.cache` using the constructed URL as the key.
         - Return a dictionary with `from_cache` set to False and the parsed data.
       - If no:
         - Raise an exception indicating an HTTP error with the status code.
     - Except Exception as e:
       - Increment `attempt` counter.
       - If `attempt` exceeds `self.retries`:
         - Raise a RuntimeError indicating that all retries failed, including the original exception message.
       - Otherwise, wait for 0.5 seconds before retrying.



```