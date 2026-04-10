![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionalities, usage examples, and underlying principles. The package encompasses two primary components: `apiClient.py` and `main.py`.  `apiClient.py` defines a custom class named `ApiClient`, which simplifies asynchronous HTTP GET requests to APIs. It incorporates features like caching, timeout handling, and retry mechanisms to ensure reliable data retrieval. 

The `main.py` script demonstrates the usage of the `ApiClient` class by making two identical requests to retrieve data about a specific todo item from the JSONPlaceholder API. The second request leverages the cache implemented within `apiClient.py`, showcasing faster retrieval times due to cached responses.  This package emphasizes best practices for API interaction, including robust error handling and efficient data management.

## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This file details the functionality and usage of the `ApiClient` class, which simplifies asynchronous HTTP GET requests to APIs with features like caching, timeout handling, and retry mechanisms.
- [main.md](main.md) 
  - **Description:** This file demonstrates the usage of the `ApiClient` class in a practical scenario, showcasing how to retrieve data from an API and leverage caching for improved performance.



