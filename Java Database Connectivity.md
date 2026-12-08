# Technical Report: Connecting Microsoft Access Database with Java (Database Connectivity)

This document summarizes the library architecture, Object-Oriented Programming (OOP) project structure, and step-by-step workflow for connecting a Java application (in Visual Studio Code) to a Microsoft Access database file (`test.accdb`).

## 1. Technology Overview & Libraries Used

Since modern versions of Java (Java 8 and above) removed the built-in `JDBC-ODBC Bridge`, this application utilizes the **JDBC (Java Database Connectivity)** standard combined with **UCanAccess** — an open-source, pure-Java JDBC driver that enables direct read/write operations on `.mdb` and `.accdb` files without requiring OS-level ODBC drivers.

### Role of the 5 Library Files (`.jar`) in UCanAccess

For `UCanAccess` to function properly, five interdependent `.jar` files must be added to the project's `Referenced Libraries`:

| Library Filename (`.jar`) | Technical Role in the Connection Process |
| :--- | :--- |
| **`ucanaccess-5.0.1.jar`** | **Main JDBC Driver:** Provides the driver class (`net.ucanaccess.jdbc.UcanaccessDriver`), parses the `jdbc:ucanaccess://...` connection string, and translates SQL queries from Java. |
| **`jackcess-3.0.1.jar`** | **Access File Format Reader/Writer:** The core library responsible for parsing the binary structure of `.accdb`/`.mdb` files, directly reading tables, columns, data types, and foreign keys from disk. |
| **`hsqldb-2.5.0.jar`** | **In-Memory Database Engine:** Upon connection, UCanAccess loads data from the Access file into an HSQLDB in-memory buffer to execute complex SQL queries (`JOIN`, `GROUP BY`, aggregate functions, etc.) efficiently. |
| **`commons-lang3-3.8.1.jar`** | **String & Data Type Utility Library:** Assists Jackcess and UCanAccess in string manipulation, date/time handling, and data type conversion between Access and Java. |
| **`commons-logging-1.2.jar`** | **Logging Library:** Manages the output of status messages, warnings, and error logs while the underlying libraries operate. |

## 2. Project Directory Structure (OOP Standard)

The project follows a Layered Architecture to ensure **Encapsulation**, maintainability, and a clean separation between business logic and the data access layer:

```text
AccessDBDemo/
├── lib/                          # Contains the 5 UCanAccess .jar files
│   ├── ucanaccess-5.0.1.jar
│   ├── jackcess-3.0.1.jar
│   ├── hsqldb-2.5.0.jar
│   ├── commons-lang3-3.8.1.jar
│   └── commons-logging-1.2.jar
├── src/
│   ├── db/
│   │   └── DatabaseConnection.java   # Configures and opens the JDBC connection
│   ├── model/
│   │   └── Custom.java               # Entity class mapping the Custom table
│   ├── dao/
│   │   └── CustomDAO.java            # Data Access Object (DAO) for SQL operations
│   └── App.java                      # Main entry point & connection test
└── test.accdb                        # Microsoft Access database file
```

## 3. Five-Step Database Connectivity Workflow

### Step 1: Set Up the Environment and Add Libraries to the Classpath
1. Create a standard Java project (`No build tools`) in Visual Studio Code.
2. Copy all **5 `.jar` files** into the `lib/` directory and place the **`test.accdb`** database file in the project root directory (alongside `src/`).
3. Add the libraries to **Referenced Libraries** under the `JAVA PROJECTS` panel (or configure `"java.project.referencedLibraries": ["lib/**/*.jar"]` in `.vscode/settings.json`) so the Java compiler recognizes the driver at runtime.

### Step 2: Build the Connection Manager Class (`db/DatabaseConnection.java`)
Isolate the connection string in a dedicated utility class to avoid code duplication:
* **Connection String:** `jdbc:ucanaccess://test.accdb`
* **Mechanism:** Calls `DriverManager.getConnection(URL)` to instantiate a `Connection` object representing the active session between Java and the Access database.

### Step 3: Map Database Tables to Objects (`model/Custom.java`)
Translate the `Custom` table schema inside `test.accdb` into a Java Object (POJO):
* Declare `private` attributes corresponding to the table columns: `id`, `cusname`, `address`, `tel`, and `fax`.
* Provide a `Constructor` for object instantiation, `Getter/Setter` methods for controlled data access, and an overridden `toString()` method for formatted console output.

### Step 4: Execute Queries and Map Data (`dao/CustomDAO.java`)
Apply the **DAO (Data Access Object)** design pattern to encapsulate all SQL operations:
1. Open a connection using `DatabaseConnection.getConnection()`.
2. Create a `Statement` (or `PreparedStatement`) object to send the `SELECT id, cusname, address, tel, fax FROM Custom` query to the database.
3. Iterate through the returned `ResultSet` cursor (`while (rs.next())`), extract column values, encapsulate them into `Custom` objects, and populate a `List<Custom>`.

### Step 5: Resource Management and Exception Handling (`try-with-resources`)
* Wrap `Connection`, `Statement`, and `ResultSet` instances in a **`try-with-resources`** block. This guarantees that database resources are automatically closed once execution completes, preventing memory leaks and avoiding file locks (`.laccdb`) on `test.accdb`.
* Catch and handle `SQLException` to provide clear diagnostics if an error occurs (e.g., invalid file path, missing table/column names, or data type mismatches).

## 4. Practical Operational Notes
* **File Locking Conflicts (`.laccdb`):** Ensure `test.accdb` is closed in Microsoft Access before running Java write/update operations to prevent lock file conflicts.
* **Database File Path Verification:** If the connection string points to a non-existent path, UCanAccess will automatically generate a new, blank `.accdb` file instead of throwing a file-not-found error. Always verify that `test.accdb` resides in the project root directory.