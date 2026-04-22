![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## General Documentation for python package 

This Python package provides tools for interacting with APIs, including a basic `ApiClient` class for making requests and handling caching. The `main.py` script demonstrates how to use the `ApiClient` to fetch data from the JSONPlaceholder API, showcasing the benefits of caching for subsequent requests to the same endpoint.  The `apiClient.py` file contains the implementation of the `ApiClient` class, which handles request construction, retries, timeouts, and caching.

## Table of Contents
- [apiClient.md](apiClient.md) 
  - **Description:** This document details the functionality of the `ApiClient` class, including its constructor parameters, methods (`get`), and internal data structures (like the cache). It provides a comprehensive understanding of how to use this class for making API requests.
- [main.md](main.md) 
  - **Description:** This script demonstrates a practical use case of the `ApiClient` class. It fetches data from the JSONPlaceholder API twice, highlighting how caching improves performance for repeated requests to the same endpoint.


