![Capgemini Logo](https://www.capgemini.com/wp-content/themes/capgemini2020/assets/images/logo.svg)

### Make it real.

---
## build.gradle Documentation

**1. Overview:**

This Gradle build script defines a basic Java project structure, sets up dependencies, and includes a custom task named "hello" that prints a message to the console. 

**2. Build Tool:** Gradle

**3. Script/File Name:** build.gradle

**4. Detailed Documentation:**

   - **`plugins { ... }` (Plugin Application):**
     - **Description:**  Applies the Java plugin to the project, enabling features like compiling Java code and managing dependencies.
     - **Parameters:** 
        - `id 'java'`: Specifies the Java plugin.
     - **Important Logic:** This section configures Gradle to use the Java plugin for building the project.

   - **`group = 'com.example'` (Project Group):**
     - **Description:** Sets the group identifier for the project, used in artifact coordinates and package names.
     - **Parameters:** 
        - `'com.example'`: The desired group ID.
     - **Important Logic:** Defines the organizational structure of the project within a larger repository or ecosystem.

   - **`version = '1.0.0'` (Project Version):**
     - **Description:** Sets the version number for the project, used in artifact identification and release management.
     - **Parameters:** 
        - `'1.0.0'`: The desired version number.
     - **Important Logic:**  Indicates the current state of development and helps track releases.

   - **`repositories { ... }` (Dependency Repositories):**
     - **Description:** Configures repositories where Gradle will search for dependencies.
     - **Parameters:** 
        - `mavenCentral()`: Adds Maven Central as a dependency repository, providing access to a vast collection of open-source libraries.
     - **Important Logic:** Defines the sources from which Gradle will download required dependencies.

   - **`dependencies { ... }` (Dependency Management):**
     - **Description:** Specifies the project's dependencies on other libraries or modules.
     - **Parameters:** 
        - `implementation 'com.google.guava:guava:33.0.0-jre'`: Includes the Guava library as an implementation dependency, meaning it's required for running the application.
     - **Important Logic:**  Manages external libraries used by the project and ensures they are correctly downloaded and integrated.

   - **`tasks.register('hello') { ... }` (Custom Task):**
     - **Description:** Defines a custom task named "hello" that prints a message to the console.
     - **Parameters:** 
        - `'hello'`: The name of the custom task.
     - **Important Logic:**  Uses the `doLast` block to execute code after all other tasks have completed, printing "Hello from Gradle" to the console.

**5. Language Version:** Groovy (used for scripting in Gradle)

**6. Dependency Versions:**

   - `com.google.guava:guava:33.0.0-jre`

**7. Pseudo Code:**

```
// Initialize Gradle build process
1. Apply the Java plugin to configure project settings and tasks.
2. Set project group identifier ("com.example").
3. Set project version number ("1.0.0").
4. Configure repositories for dependency resolution (e.g., Maven Central).

// Define dependencies
5. Add Guava library as an implementation dependency (version 33.0.0-jre).

// Register custom task "hello"
6. Create a new task named "hello".
7. Within the "hello" task:
   - Print "Hello from Gradle" to the console.

// Execute build process
8. Build all tasks, including the custom "hello" task.



```


**8. Dependencies and Plugins Equivalents:**

* **Gradle:** 
    -  `java` plugin is a core Gradle plugin for Java projects. There are no direct equivalents in other build tools as each has its own way of handling Java project configurations.
    - `mavenCentral()` repository configuration is common across various build tools, including Maven and npm (using the `npm install --registry https://repo1.maven.org/maven2` command).

* **Maven:** 
    -  The equivalent plugin in Maven would be the `java` plugin declared within the `<build>` section of your `pom.xml`.
    -  Dependency management in Maven is handled through the `<dependencies>` section within the `pom.xml`.

* **npm (Node.js):**
    - npm doesn't have a direct equivalent to Gradle's plugins system. 
    - Dependency management in npm is done using `package.json` and the `npm install` command.



