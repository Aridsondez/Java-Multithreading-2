Project 3 — Two-Tier Java Client using MySQL + JDBC

A two-tier Java GUI client that connects to MySQL via JDBC, executes DDL/DML for different users with role-based permissions, and maintains an operations log in a separate database. A second, specialized GUI is provided for an accountant user to query the operations log only.

High-level components

Main GUI Client (project3app)

Java desktop app that connects to project3 and bikedb through JDBC.

Accepts a single SQL command at a time and displays results with table metadata.

Handles both queries and non-queries. Queries use executeQuery, all other DDL/DML use executeUpdate.

Uses PreparedStatement for all client commands. Required.

Operations Logging (Business Logic)

On each successful command, app increments per-user counts in operationslog.operationscount using a dedicated service account project3app.

Logging is invisible to end users and uses its own properties file with special app-level privileges.

Specialized Accountant GUI (theaccountant)

Separate Java app, minimal variant of the main UI.

Hardcodes its properties file selection, verifies credentials, and allows only SELECT queries on operationslog.

Used to view counts like num_queries and complete table contents.

MySQL Databases and Users

Databases: project3, bikedb (from notes), and operationslog.

Users: root (all), client1 (select), client2 (select, update), project3app (select, insert, update on operationslog), theaccountant (select on operationslog).

Users are created and permissions assigned via provided scripts. Passwords match usernames.

Features and requirements

GUI

Inputs for username and password.

Dropdowns to pick databasename.properties and username.properties (main app only).

Buttons: Connect, Disconnect, Execute, Clear Command, Clear Results, Close Application.

Show connection status and render results with column metadata.

Enforce credentials match between text fields and selected username.properties before connecting. If mismatch, show message and do not connect.

SQL execution

Exactly one command at a time.

Support generic SQL DDL/DML that the user is permitted to run.

For non-queries, display a success message and capture before-and-after screenshots to illustrate effects where required.

PreparedStatement usage

All client commands in the main app must be issued using PreparedStatement. No exceptions.

Operations logging

Count successful queries and updates per login user in operationslog.operationscount.

Do not log failed statements or any theaccountant actions.

Connect to operationslog with project3app via its own secure properties file.

Accountant app

Properties are not user-selectable. The app reads a single theaccountant.properties internally.

Verifies entered credentials against that file before connecting.

Allows SELECT on operationslog only.

Setup

Verify MySQL installation and that you can connect as root from Workbench.

Create databases using the provided scripts:

project3dbscript.sql → creates project3

project3operationslog.sql → creates operationslog

Ensure bikedb exists from notes.

Create users using UserCreationScriptProject3.sql then grant permissions via UserPermissionsScriptProject3.sql.

Place JDBC driver (mysql-connector-j.jar) on your classpath.

Create properties files:

Database URL files: project3.properties, bikedb.properties containing driver and JDBC URL.

User files: root.properties, client1.properties, client2.properties each with username and password only.

App-level: project3app.properties for logging and theaccountant.properties for the accountant app (all connection info in this single file).

Example: project3.properties

driver=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/project3?useSSL=false&serverTimezone=UTC


Example: client1.properties

username=client1
password=client1


Example: project3app.properties

driver=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/operationslog?useSSL=false&serverTimezone=UTC
username=project3app
password=project3app


Example: theaccountant.properties

driver=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/operationslog?useSSL=false&serverTimezone=UTC
username=theaccountant
password=theaccountant

Building and running
# compile
javac -cp .:lib/mysql-connector-j.jar src/**/*.java

# run main app
java -cp .:lib/mysql-connector-j.jar src/com/yourorg/project3/MainClientApp

# run accountant app
java -cp .:lib/mysql-connector-j.jar src/com/yourorg/project3/AccountantApp


Ensure your app can disconnect and reconnect without closing the window, and closes gracefully when the user clicks Close.

Deliverables checklist (what to submit)

Zip named Project3.zip with six folders:

Source Code/ — all .java and needed files.

Root Commands Screenshots/ — 17 screenshots for project3rootscript.sql.

Client1 Commands Screenshots/ — 11 screenshots for project3client1script.sql.

Client2 Commands Screenshots/ — 11 screenshots for project3client2script.sql.

Accountant-OperationsLog Screenshots/ — 3 screenshots:

select num_queries from operationscount where login_username="root@localhost";

select * from operationscount; from the accountant app

select * from operationscount; from Workbench as root

Credentials Mismatch Screenshot/ — one screenshot showing refused connection on credentials mismatch.

Label screenshots like RootCommand1, RootCommand2A, Client1Command3B, etc. Run scripts in order after recreating databases to produce final output.

Milestones and suggested order

Confirm MySQL root connectivity and run creation scripts.

Create users and grant permissions.

Understand and, if desired, reuse DisplayQueryResults and ResultSetTableModel from notes as a base.

Build Main GUI: layout, properties selection, credential verification, connect, execute, results with metadata, disconnect, clear, close.

Enforce PreparedStatement use for all client commands.

Implement logging to operationslog with project3app.

Build Accountant GUI with hardcoded properties choice and select-only.

Recreate DBs, run the three script sets in order, take and label all screenshots.

UI expectations

Your UI should look close to the examples: dropdowns for properties, command and results panes, connection status, and clear buttons. Show helpful messages on syntax errors and permission errors. Include column metadata in query results.

Non-functional requirements

Handle bad credentials by refusing to connect and showing an explanatory message.

Close open connections on exit.

Do not attempt to batch or execute multi-statement scripts inside the client. One command per execution.

Folder structure
Project3/
  README.md
  lib/
    mysql-connector-j.jar
  config/
    project3.properties
    bikedb.properties
    client1.properties
    client2.properties
    root.properties
    project3app.properties
    theaccountant.properties
  src/
    com/yourorg/project3/
      MainClientApp.java
      AccountantApp.java
      db/
        ConnectionManager.java
        PropertiesLoader.java
        QueryExecutor.java
        OperationsLogger.java
      ui/
        MainFrame.java
        AccountantFrame.java
        ResultTableModel.java
  Source Code/
  Root Commands Screenshots/
  Client1 Commands Screenshots/
  Client2 Commands Screenshots/
  Accountant-OperationsLog Screenshots/
  Credentials Mismatch Screenshot/

Grading anchors you must hit

PreparedStatement for all client commands, correct permission enforcement, correct logging behavior, correct accountant-only behavior, proper GUI controls and statuses, and complete labeled screenshots as specified.

Common pitfalls

Forgetting to verify typed credentials against the selected user properties file.

Logging failed statements or logging accountant queries.

Not closing connections on exit.

Executing multiple statements in one go.