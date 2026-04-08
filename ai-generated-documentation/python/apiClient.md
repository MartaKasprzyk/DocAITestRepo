![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## Documentation for apiClient.py

**1. Overview:**

This Python script defines an `ApiClient` class that simplifies interactions with a REST API. It provides a `get` method to retrieve data from specified endpoints, incorporating features like caching, retry mechanisms, and error handling. 

**2. Package/module name:**  None specified in the code.

**3. Class/file name:** apiClient.py

**4. Detailed Documentation:**

* **`ApiClient(self, base_url, timeout=5, retries=2)`:**
    - **Description:** Constructor for the `ApiClient` class. Initializes instance variables:
        - `base_url`: The base URL of the API.
        - `timeout`: Timeout in seconds for API requests (default 5).
        - `retries`: Number of times to retry a failed request (default 2).
        - `cache`: An empty dictionary used for caching API responses.

* **`get(self, endpoint)`:**
    - **Description:** Sends a GET request to the specified API endpoint and returns the response data. It utilizes caching and retries to improve performance and robustness.
    - **Parameters:** 
        - `endpoint`: The relative path to the API endpoint (string).
    - **Return Values:** A dictionary containing:
        - `"from_cache"`: Boolean indicating whether the data was retrieved from cache.
        - `"data"`: The JSON response data if successful.
    - **Important Logic:**
        1. Constructs the full URL by combining `base_url` and `endpoint`.
        2. Checks if the URL is already in the `cache`. If so, returns cached data.
        3. Implements a retry mechanism with exponential backoff (0.5 seconds delay between retries).
        4. Sends a GET request using `requests.get()` with specified timeout.
        5. Raises an exception if the HTTP status code is not 200.
        6. Parses the JSON response and stores it in the `cache`.

**5. Key Variables and Data Structures:**

* **`base_url`:** A string representing the base URL of the API.
* **`timeout`:** An integer representing the timeout for API requests (in seconds).
* **`retries`:** An integer representing the number of retries allowed for failed requests.
* **`cache`:** A dictionary used to store previously retrieved API responses for caching purposes.

**6. Dependencies and Libraries:**

* **requests:** This Python library is used for making HTTP requests. Equivalent libraries in other languages include:
    - Java: `OkHttp`, `Apache HttpClient`
    - Python: `urllib` (built-in)
    - C++: `libcurl`



**7. Assumptions and Considerations:**

* The code assumes that the API follows standard REST principles and uses JSON for data exchange.
* It relies on the `requests` library being installed in the environment where it's executed.


**8. Pseudo Code:**




```
// Class: ApiClient

// Constructor: __init__(self, base_url, timeout=5, retries=2)
  1. Set instance variable 'base_url' to the provided value.
  2. Set instance variable 'timeout' to 5 seconds if no value is provided.
  3. Set instance variable 'retries' to 2 if no value is provided.
  4. Initialize an empty dictionary 'cache' to store API responses.

// Method: get(self, endpoint)
  1. Construct the full URL by combining 'base_url' and 'endpoint'.
  2. Check if the constructed URL exists in the 'cache':
    - If yes, return the cached data along with a "from_cache" flag set to True.
  3. Set attempt counter to 0.
  4. While the attempt counter is less than or equal to 'retries':
    - Try:
      1. Send a GET request to the constructed URL using the 'requests' library with the specified timeout.
      2. Check if the HTTP status code is 200 (successful):
        - If yes, parse the JSON response and store it in the 'cache'.
        - Return the parsed data along with a "from_cache" flag set to False.
      3. If the HTTP status code is not 200:
        - Raise an exception indicating an HTTP error with the status code.
    - Except Exception as e:
      1. Increment the attempt counter.
      2. If the attempt counter exceeds 'retries':
        - Raise a RuntimeError indicating that all retries failed and include the error message.
      3. Wait for 0.5 seconds before retrying.



```




