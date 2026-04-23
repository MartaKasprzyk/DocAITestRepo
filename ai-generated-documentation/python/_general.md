![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This documentation provides a comprehensive overview of the Python package, detailing its functionalities, usage examples, and underlying concepts. The package includes two primary components: `apiClient.py` which defines a custom class for interacting with APIs, and `main.py` which demonstrates the usage of this API client to fetch data from a public API (JSONPlaceholder). 

The `ApiClient` class simplifies API interactions by incorporating features like caching, timeout handling, and retries, ensuring reliable and efficient communication with external services. The `main.py` script showcases how to utilize the `ApiClient` to retrieve data from an API endpoint twice, highlighting the performance benefits of caching for subsequent requests to the same endpoint.

The package relies on the `requests` library for making HTTP requests, and its functionality assumes the availability of this library. 


## Table of Contents
- [apiClient.md](apiClient.md)
  - **Description:** This file details the functionalities of the `ApiClient` class, including its constructor, methods, attributes, and underlying logic. It provides a comprehensive understanding of how to interact with APIs using this custom class.
- [main.md](main.md)
  - **Description:** This document demonstrates the usage of the `ApiClient` class in a practical scenario. It showcases how to fetch data from a public API endpoint, highlighting the benefits of caching for improved performance. 



