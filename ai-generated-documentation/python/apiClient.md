![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## apiClient.py Documentation

**1. Overview:**

This Python script defines a simple `ApiClient` class that provides a basic interface for interacting with an API. It handles making GET requests to specified endpoints, caching responses for efficiency, and implementing retry logic in case of temporary errors. 

**2. Package/module name:**  None (assumed to be in the current directory)

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

   - **`ApiClient` Class:**
     - **Description:** A class that encapsulates API interaction logic, including request handling, caching, and retry mechanisms.
     - **Parameters:**
        - `base_url`: (str) The base URL of the API being accessed.
        - `timeout`: (int, optional) Timeout for requests in seconds (default: 5).
        - `retries`: (int, optional) Number of retries on request failures (default: 2).

     - **Attributes:**
        - `base_url`: (str) The base URL of the API.
        - `timeout`: (int) Timeout for requests in seconds.
        - `retries`: (int) Number of retries on request failures.
        - `cache`: (dict) A dictionary to store cached responses, keyed by URL.

   - **`get(self, endpoint)` Method:**
     - **Description:** Sends a GET request to the specified API endpoint and returns the response data. Utilizes caching for efficiency and retries on errors.
     - **Parameters:**
        - `endpoint`: (str) The relative path to the API endpoint.
     - **Return Values:**
        - A dictionary containing:
           - `"from_cache"`: (bool) True if the response was retrieved from cache, False otherwise.
           - `"data"`: (dict/list) The parsed JSON data from the API response.
     - **Important Logic:**
       1. Checks if the request URL is already in the `cache`. If so, returns the cached data.
       2. Implements a retry loop with exponential backoff (0.5 seconds delay between retries).
       3. Sends a GET request using `requests.get` with specified timeout.
       4. Raises an exception if the HTTP status code is not 200.
       5. Parses the JSON response data and stores it in the `cache`.



**5. Pseudo Code:**

```python
// Class: ApiClient

// Method: __init__(self, base_url, timeout=5, retries=2)
  1. Initialize self.base_url to base_url
  2. Initialize self.timeout to timeout (default 5 seconds)
  3. Initialize self.retries to retries (default 2)
  4. Initialize self.cache as an empty dictionary

// Method: get(self, endpoint)
  1. Construct the full URL by combining self.base_url and endpoint
  2. Check if the constructed URL is in self.cache:
    - If True:
      - Return a dictionary with "from_cache": True and "data": self.cache[URL]
    - If False:
      1. Initialize attempt counter to 0
      2. While attempt <= self.retries:
        - Try:
          - Send a GET request to the constructed URL using requests.get() with timeout=self.timeout
          - Check if the response status code is 200:
            - If True:
              - Parse the JSON data from the response
              - Store the parsed data in self.cache[URL]
              - Return a dictionary with "from_cache": False and "data": parsed data
            - If False:
              - Raise an Exception with HTTP Error message
        - Except Exception as e:
          - Increment attempt counter
          - If attempt > self.retries:
            - Raise RuntimeError with error message including all attempts and the exception
          - Sleep for 0.5 seconds



**Dependencies and Libraries:**

- **requests:** This Python library is used to make HTTP requests. Equivalent libraries in other languages include:
    - **Java:** `OkHttp`, `Apache HttpClient`
    - **Python:** `urllib` (built-in)
    - **JavaScript:** `axios`, `fetch`



