# Bank Management System

A Java Swing desktop application that demonstrates a basic banking/ATM workflow backed by a MySQL database. The application includes customer registration, card/PIN login, transaction navigation, deposits, withdrawals, fast cash, balance enquiry, mini statements and PIN changes.

> **Project status:** This is an educational project, not production banking software. It has not been security-audited and must not be used with real customer information or real money.

## Features

- Multi-step customer registration
- Card number and PIN based login
- Transaction menu
- Cash deposit and withdrawal screens
- Fast-cash withdrawal options
- Balance enquiry and mini statement
- PIN change workflow
- Java Swing desktop UI with ATM-themed images
- MySQL persistence for registration and transaction records

## Tech stack

- Java (Java 8 language level configured in Maven)
- Java Swing and AWT
- JDBC
- MySQL
- Maven
- JCalendar (date chooser in the registration form)

## Project structure

```text
src/main/java/bank/management/system/  Java source files
src/main/resources/icons/              UI images
 database/schema.sql                   MySQL schema
.env.example                           Example database environment variables
pom.xml                                Maven build and dependencies
```

## Prerequisites

- JDK 8 or later
- MySQL Server
- Maven 3.8+
- IntelliJ IDEA (or another Java IDE)

## Database setup

1. Start MySQL Server.
2. Open MySQL Workbench or a MySQL terminal.
3. Run the script in [`database/schema.sql`](database/schema.sql).
4. This creates the `bankmanagementsystem` database and the tables used by the application.

## Configure the database connection

The application reads these environment variables:

| Variable | Default | Description |
|---|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/bankmanagementsystem` | JDBC connection URL |
| `DB_USER` | `root` | MySQL username |
| `DB_PASSWORD` | empty | MySQL password |

Set these variables in your operating system or IntelliJ Run Configuration. Do not commit real credentials. `.env.example` is only a template; it is not loaded automatically by Java.

## Run in IntelliJ IDEA

1. Clone or download this repository.
2. Open the folder containing `pom.xml` as a Maven project.
3. Wait for Maven to download MySQL Connector/J and JCalendar.
4. Configure `DB_URL`, `DB_USER` and `DB_PASSWORD` in the Run Configuration for `bank.management.system.Login`.
5. Ensure MySQL is running and the schema has been created.
6. Run `Login.java`.

You can also run the application from a terminal after Maven is installed:

```bash
mvn clean compile
mvn exec:java
```

## Database tables

The schema defines these tables:

- `signup` — basic customer details
- `signuptwo` — additional customer details
- `signupthree` — account type, card number, PIN and facilities
- `login` — login credentials
- `bank` — deposit and withdrawal transaction records

## Important limitations and next improvements

This codebase is an educational starter project. Before treating it as a polished portfolio project, review and improve the following:

- Use `PreparedStatement` for every SQL operation (some existing screens still build SQL with string concatenation).
- Hash PINs instead of storing them as plain text; add authentication and authorization safeguards.
- Validate transaction amounts and check available balance consistently for all withdrawal paths.
- Use decimal-safe monetary types such as `DECIMAL` in MySQL and `BigDecimal` in Java.
- Add database constraints, transaction boundaries and automated tests.
- Close JDBC resources reliably and improve user-facing error handling.
- Add genuine screenshots after running the application locally.

## Attribution

This repository was assembled from source files provided by a friend, with permission to use and modify them. The bundled database notes also reference the Code For Interview educational project/tutorial. Preserve any applicable third-party notices and licenses associated with the source material and assets.
