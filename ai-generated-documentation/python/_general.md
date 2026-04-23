![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionality, usage, and underlying components. The package includes tools for interacting with APIs, demonstrating basic API interaction principles through a concrete example.  The `ApiClient` class serves as a foundation for making HTTP requests, handling responses, implementing retries, and potentially caching results to improve performance. 

The `main.py` script showcases how to utilize the `ApiClient` class to fetch data from a public API (JSONPlaceholder). It highlights the benefits of caching by demonstrating two API calls to the same endpoint: the first request retrieves data directly from the API, while the second leverages the cache for faster retrieval.

The package emphasizes best practices for API interaction, including error handling and efficient resource utilization.


## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This file details the `ApiClient` class, outlining its functionality for interacting with APIs. It covers aspects like constructor parameters, methods (including `get()`), caching mechanisms, retry strategies, and error handling.
- [main.md](main.md) 
  - **Description:** This file demonstrates a practical use case of the `ApiClient` class. It showcases how to fetch data from a public API endpoint, highlighting the benefits of caching for repeated requests to the same resource.


