# Advance-Java

# JDBC Training — Core Concepts & Console Projects

A Java **JDBC (Java Database Connectivity)** training repository containing core JDBC concept assignments (`pack1`) and two full end-to-end console database applications (`task`): **SmartBank Database System** and **Food Order System**.

---

## Repository Structure

```text
jdbc-training/
├── src/
│   ├── pack1/                  # Core JDBC assignments (7 Steps, Architecture, Interfaces & Classes)
│   │   └── *.java              # Add/list your pack1 assignment files here
│   └── task/                   # Capstone JDBC console projects
│       ├── smartbank/          # SmartBank - Console Banking System
│       └── foodorder/          # FoodOrder - Console Food Ordering System
├── sql/
│   ├── smartbank_schema.sql    # Database schema for SmartBank
│   └── food_order_schema.sql   # Database schema for Food Order System
├── docs/
│   └── images/
│       ├── smartbank-architecture.jpg
│       └── food-order-architecture.jpg
└── README.md
```

---

## Part 1: `pack1` — Core JDBC Concepts (7 Principles & API Architecture)

### 1. JDBC Architecture (2-Tier & 3-Tier)
JDBC acts as a database-independent bridge between a Java application and a relational database (Oracle / MySQL):

```text
Java Application  ──▶  JDBC API (java.sql / javax.sql)  ──▶  DriverManager  ──▶  JDBC Driver  ──▶  Database (Oracle / MySQL)
```

- **2-Tier Architecture**: Java application communicates directly with the database through a JDBC driver (`Client -> JDBC Driver -> Database`).
- **3-Tier Architecture**: Java application sends requests to a middle-tier server/DAO layer, which communicates with the database (`Client -> Application Server / DAO -> JDBC Driver -> Database`).
- **JDBC Driver Types (1–4)**:
  1. **Type 1** — JDBC-ODBC Bridge Driver *(deprecated/removed in Java 8+)*
  2. **Type 2** — Native-API / Partly Java Driver
  3. **Type 3** — Network Protocol / Middleware Pure Java Driver
  4. **Type 4** — Thin / Pure Java Database-Protocol Driver *(standard in modern apps: `com.mysql.cj.jdbc.Driver`, `oracle.jdbc.driver.OracleDriver`)*

### 2. The 7 Steps / Principles of JDBC

| Step | Principle / Stage | Key Class / Interface Used | Purpose |
| :--- | :--- | :--- | :--- |
| **1** | Import JDBC Packages | `import java.sql.*;` | Makes JDBC classes and interfaces available. |
| **2** | Load & Register Driver | `Class.forName(...)` / `Driver` (interface) | Registers the database driver with `DriverManager` (auto-loaded via SPI since JDBC 4.0). |
| **3** | Establish Connection | `DriverManager.getConnection(...)` → `Connection` (interface) | Opens a session with the target database. |
| **4** | Create Statement | `Statement`, `PreparedStatement`, `CallableStatement` (interfaces) | Prepares static SQL, parameterized SQL, or stored procedure calls. |
| **5** | Execute Query / Update | `executeQuery()`, `executeUpdate()`, `execute()` | Sends SQL statements to the database and returns results or affected row counts. |
| **6** | Process Results | `ResultSet`, `ResultSetMetaData`, `DatabaseMetaData` (interfaces) | Iterates through returned rows (`next()`) or inspects schema/table metadata. |
| **7** | Close Resources | `close()` (or `try-with-resources` via `AutoCloseable`) | Releases `ResultSet`, `Statement`, and `Connection` safely to avoid leaks. |

```java
// 7-Step JDBC Flow Example
import java.sql.*;                                        // Step 1: Import packages

Class.forName("com.mysql.cj.jdbc.Driver");                // Step 2: Load & register driver
try (Connection con = DriverManager.getConnection(url, user, pass); // Step 3: Connection
     PreparedStatement ps = con.prepareStatement("SELECT * FROM CUSTOMER WHERE customer_id = ?")) { // Step 4: Statement
    ps.setString(1, "CUST1001");
    try (ResultSet rs = ps.executeQuery()) {              // Step 5: Execute query
        while (rs.next()) {                               // Step 6: Process ResultSet
            System.out.println(rs.getString("name"));
        }
    }
}                                                         // Step 7: Auto-close resources
```

### 3. Interfaces, Sub-Interfaces & Implementation Classes Used in JDBC

JDBC relies on **interface-based polymorphism**: your Java code programs against standard `java.sql` / `javax.sql` interfaces, while the database vendor JAR provides the concrete implementation subclasses at runtime.

#### Interface Hierarchy (Sub-Interfaces)
```text
AutoCloseable, Wrapper
 ├── Connection
 ├── Statement
 │    └── PreparedStatement (sub-interface of Statement)
 │         └── CallableStatement (sub-interface of PreparedStatement)
 └── ResultSet
      └── RowSet (javax.sql, sub-interface of ResultSet)
           ├── JdbcRowSet
           ├── CachedRowSet
           ├── WebRowSet
           ├── FilteredRowSet
           └── JoinRowSet
```

#### Core Interfaces, Standard Classes & Vendor Implementations

| Category | Name | Role & Vendor Implementation Examples |
| :--- | :--- | :--- |
| **Interface** | `java.sql.Driver` | Implemented by vendor drivers (`com.mysql.cj.jdbc.Driver`, `oracle.jdbc.OracleDriver`). |
| **Class** | `java.sql.DriverManager` | Concrete utility class managing registered drivers and returning `Connection` instances. |
| **Interface** | `java.sql.Connection` | Active DB session & transaction control (`setAutoCommit`, `commit`, `rollback`). Vendor subclasses: `ConnectionImpl` (MySQL), `T4CConnection` (Oracle). |
| **Interface** | `java.sql.Statement` | Executes static SQL (`StatementImpl` in MySQL, `OracleStatement` in Oracle). |
| **Interface** | `java.sql.PreparedStatement` | Sub-interface of `Statement`; precompiled parameterized SQL (`ClientPreparedStatement` / `OraclePreparedStatement`). |
| **Interface** | `java.sql.CallableStatement` | Sub-interface of `PreparedStatement`; calls stored procedures/functions. |
| **Interface** | `java.sql.ResultSet` | Cursor over query rows (`ResultSetImpl` / `OracleResultSetImpl`). Supports `TYPE_FORWARD_ONLY`, `TYPE_SCROLL_INSENSITIVE`, `CONCUR_UPDATABLE`. |
| **Interface** | `java.sql.ResultSetMetaData` | Column count, names, and SQL types of a `ResultSet`. |
| **Interface** | `java.sql.DatabaseMetaData` | Database-level metadata (product version, driver info, tables). |
| **Interface** | `java.sql.Savepoint` | Intermediate rollback markers inside a transaction. |
| **Class** | `java.sql.Types` | Concrete class holding JDBC SQL type constants (`INTEGER`, `VARCHAR`, `DATE`, etc.). |
| **Class** | `java.sql.SQLException` | Checked exception class (`Exception` subclass) reporting SQL state & vendor error codes. |

> **Note:** Update the list below with your exact `.java` filenames inside `src/pack1/` before pushing to GitHub:
> - `Program01_JdbcConnection.java` — Basic connection & 7 JDBC steps
> - `Program02_StatementCRUD.java` — `Statement` CRUD operations
> - `Program03_PreparedStatement.java` — Parameterized queries
> - `Program04_CallableStatement.java` — Stored procedures
> - `Program05_TransactionManagement.java` — `commit()`, `rollback()`, `Savepoint`
> - `Program06_BatchProcessing.java` — `addBatch()` / `executeBatch()`
> - `Program07_MetadataAndRowSet.java` — `ResultSetMetaData` / `DatabaseMetaData`

---

## Part 2: `task` Projects

### Project 1: SmartBank — Console Banking System

A console-based banking application built with Java & JDBC supporting customer onboarding, authentication, ACID-compliant transactions, mini statements, and admin operations.

![SmartBank System Architecture](docs/images/smartbank-architecture.jpg)

#### Modules (12 Modules)
1. **System Overview** — Entry console menu: Customer Registration, Customer Login, Admin Login, Exit.
2. **Customer Registration** — Captures Name, DOB, Mobile, Email, Address, Aadhaar, PAN, Initial Deposit; checks duplicates; generates `Customer ID` (`CUST1001`) and `Account Number` (`SB100001`).
3. **Customer Login** — Authenticates via Account Number and PIN.
4. **Customer Dashboard** — Balance check, Deposit, Withdraw, Fund Transfer, Mini Statement, Change PIN, Update Profile, Close Account, Logout.
5. **Deposit Money** — Validates amount, updates `ACCOUNT` balance, inserts `TRANSACTION` record, commits.
6. **Withdraw Money** — Checks balance and validates amount before debiting `ACCOUNT` and logging `TRANSACTION`.
7. **Fund Transfer** — Executed inside an explicit JDBC transaction (`connection.setAutoCommit(false)`) with `commit()` on success and `rollback()` on failure.
8. **Mini Statement** — Fetches the last 10 transactions (`ORDER BY txn_date DESC`).
9. **Change PIN** — Validates old PIN, confirms new PIN, updates `ACCOUNT`.
10. **Admin Login & Dashboard** — Manage customers, accounts, transactions, freezes, and daily summaries.
11. **Search Customer** — Search by Customer ID, Account Number, Mobile, Email, or PAN.
12. **Freeze / Unfreeze & Daily Summary** — Updates account status (`ACTIVE` / `FROZEN`) and aggregates daily metrics using `COUNT`, `SUM`, and `GROUP BY`.

#### SmartBank Database Structure
Script: [`sql/smartbank_schema.sql`](sql/smartbank_schema.sql)

```text
Project 1: SmartBank — Console Banking System

A console-based banking application built with Java & JDBC supporting customer onboarding, authentication, ACID-compliant transactions, mini statements, and admin operations.

Preview unavailable

Modules (12 Modules)
System Overview — Entry console menu: Customer Registration, Customer Login, Admin Login, Exit.
Customer Registration — Captures Name, DOB, Mobile, Email, Address, Aadhaar, PAN, Initial Deposit; checks duplicates; generates Customer ID (CUST1001) and Account Number (SB100001).
Customer Login — Authenticates via Account Number and PIN.
Customer Dashboard — Balance check, Deposit, Withdraw, Fund Transfer, Mini Statement, Change PIN, Update Profile, Close Account, Logout.
Deposit Money — Validates amount, updates ACCOUNT balance, inserts TRANSACTION record, commits.
Withdraw Money — Checks balance and validates amount before debiting ACCOUNT and logging TRANSACTION.
Fund Transfer — Executed inside an explicit JDBC transaction (connection.setAutoCommit(false)) with commit() on success and rollback() on failure.
Mini Statement — Fetches the last 10 transactions (ORDER BY txn_date DESC).
Change PIN — Validates old PIN, confirms new PIN, updates ACCOUNT.
Admin Login & Dashboard — Manage customers, accounts, transactions, freezes, and daily summaries.
Search Customer — Search by Customer ID, Account Number, Mobile, Email, or PAN.
Freeze / Unfreeze & Daily Summary — Updates account status (ACTIVE / FROZEN) and aggregates daily metrics using COUNT, SUM, and GROUP BY.
SmartBank Database Structure

Script: sql/smartbank_schema.sql

text
CUSTOMER (customer_id PK, name, dob, mobile_number, email, address, aadhaar_number, pan_number, created_at)
   │
   └── 1:N ──▶ ACCOUNT (account_number PK, customer_id FK, pin, balance, status, created_at)
                  │
                  └── 1:N ──▶ TRANSACTION (txn_id PK, account_number FK, related_account, txn_type, amount, balance_after, status, txn_date)
ADMIN (admin_id PK, username, password)







<img width="1085" height="728" alt="Screenshot 2026-12-12 231141" src="https://github.com/user-attachments/assets/d93493e4-ea7a-4a47-8859-be03d5bd1e9f" />

```

---

### Project 2: FoodOrder — Console Food Ordering System

A console-based food ordering and restaurant management application built with Java & JDBC supporting menu browsing, cart management, transactional order checkout, payments, order tracking, and admin reporting.

![FoodOrder System Architecture](docs/images/food-order-architecture.jpg)

#### Modules (12 Modules)
1. **System Overview** — Entry console menu: Customer Registration, Customer Login, Browse Menu, Admin Login, Exit.
2. **Customer Registration** — Validates mobile/email, checks duplicates, generates `Customer ID` (`CUST101`), saves to `CUSTOMER`.
3. **Customer Login** — Authenticates with Email/Mobile and Password.
4. **Customer Dashboard** — View Menu, Search Food, Add to Cart, View/Update Cart, Place Order, Track Order, Order History, Update Profile, Logout.
5. **Browse & Search Menu** — Filters `MENU_ITEM` by category (`Veg`, `Non-Veg`, `Drinks`) or item name.
6. **Add & Manage Cart** — Checks stock availability, calculates subtotals, and persists items in `CART`.
7. **Place Order (Transaction)** — Executed inside a JDBC transaction (`setAutoCommit(false)`) to validate stock, insert into `ORDERS` and `ORDER_ITEMS`, clear `CART`, and `commit()` or `rollback()`.
8. **Payment & Billing** — Supports UPI, Card, and Cash on Delivery (COD); records receipts in `PAYMENT`.
9. **Order History & Tracking** — Fetches customer orders sorted by `ORDER BY order_date DESC`.
10. **Admin Login & Dashboard** — Menu management, order management, customer view, and sales analytics.
11. **Manage Menu Items (Admin)** — Adds, updates pricing/stock, or removes items in `MENU_ITEM`.
12. **Order Status & Daily Sales Summary** — Updates order lifecycle (`PENDING` → `PREPARING` → `DELIVERED`) and computes daily totals via `COUNT`, `SUM`, and `GROUP BY`.

#### Food Order Database Structure
Script: [`sql/food_order_schema.sql`](sql/food_order_schema.sql)

```text
CUSTOMER (customer_id PK, name, mobile_number, email, address, password, created_at)
   ├── 1:N ──▶ CART (cart_id PK, customer_id FK, item_id FK, quantity, added_at)
   └── 1:N ──▶ ORDERS (order_id PK, customer_id FK, delivery_address, total_amount, order_status, order_date)
                  ├── 1:N ──▶ ORDER_ITEMS (order_item_id PK, order_id FK, item_id FK, quantity, unit_price, subtotal)
                  └── 1:1 ──▶ PAYMENT (payment_id PK, order_id FK, payment_mode, amount, payment_status, paid_at)

MENU_ITEM (item_id PK, item_name, category, price, stock_qty, is_available)
ADMIN (admin_id PK, username, password)
```

---

## Setup & How to Run

### Prerequisites
- **Java JDK 8+** (JDK 17+ recommended)
- **Eclipse IDE** (or any Java IDE)
- **MySQL 8.x** or **Oracle Database**
- **JDBC Driver JAR** (`mysql-connector-j-*.jar` or `ojdbc*.jar`) added to your project Build Path

### 1. Create the Databases
Run the schema scripts in MySQL Workbench or CLI:

```sql
SOURCE sql/smartbank_schema.sql;
SOURCE sql/food_order_schema.sql;
```

### 2. Configure Database Credentials
Update your JDBC connection constants (URL, username, password) in your Java connection utility:

```java
// MySQL Example
private static final String URL = "jdbc:mysql://localhost:3306/smartbank_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

*(For Food Order System, point the URL to `jdbc:mysql://localhost:3306/food_order_db`.)*

### 3. Run in Eclipse
1. Right-click the project → **Build Path → Configure Build Path → Libraries → Add External JARs** → select your JDBC Driver `.jar`.
2. Run any assignment class in `src/pack1/` or the main launcher class in `src/task/`.
