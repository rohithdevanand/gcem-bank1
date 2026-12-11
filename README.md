# Bank Management System & ATM Simulator

A desktop retail banking and ATM simulation application built with Java (Swing/AWT), JDBC, and MySQL. Designed to replicate core retail banking workflows—from multi-step customer onboarding and KYC registration to real-time ATM transactions, micro-credit management, and an integrated AI help interface.

---

## Key Features

### 1. Customer Onboarding & Authentication
* **Multi-Step Registration (`Signup.java`, `Signup2.java`, `Signup3.java`):** Guides new users through a 3-stage onboarding workflow collecting personal demographics, KYC/income details, and account preferences (Savings, Current, Fixed Deposit, Recurring Deposit), while automatically generating unique card numbers and PINs.
* **Secure Login (`Login.java`):** Entry point of the application that authenticates customers using their card number and PIN before granting access to the ATM dashboard.
* **PIN Management (`Pin.java`):** Allows account holders to securely update and reset their ATM PIN.

### 2. Core ATM Operations
* **Main ATM Dashboard (`main_Class.java`):** Central transaction hub providing navigation to all banking operations.
* **Cash Deposit (`Deposit.java`) & Withdrawal (`Withdrawl.java`):** Processes real-time cash deposits and withdrawals with balance validation to prevent overdrafts.
* **Fast Cash (`FastCash.java`):** Enables quick one-click withdrawals for preset denomination amounts.
* **Balance Enquiry (`BalanceEnquriy.java`) & Mini Statement (`mini.java`):** Displays current available account balance and a chronological log of recent transactions.

### 3. Credit & Repayment Modules
* **Credit Facility (`Credit.java`, `Minicredit.java`):** Allows eligible account holders to check credit eligibility, request micro-credit, and monitor active credit utilization.
* **Credit Repayment (`Repay.java`):** Processes direct repayments against outstanding credit balances and updates account records.

### 4. Interactive Assistance
* **AI Help Assistant (`AI_Help_UI.java`):** Built-in GUI assistant designed to guide users through banking workflows and assist with transaction-related queries[cite: 1].

---

## Tech Stack & Dependencies

* **Programming Language:** Java (JDK 8 or higher)
* **GUI Framework:** Java Swing & AWT
* **Database Management System:** MySQL
* **Database Schema File:** `mini3rd.sql`
* **External Libraries (JARs):** `mysql-connector-java-8.0.28.jar`, `jcalendar-tz-1.3.3-4.jar`[cite: 1]

---

## Database & External Dependencies

### SQL Schema File
* **`mini3rd.sql`:** Contains the complete MySQL database setup script and table definitions (`signup`, `signuptwo`, `signupthree`, `login`, `bank`, and credit-related tables) required for persisting customer profiles, login credentials, account balances, transaction histories, and micro-credit records[cite: 1].

### External Libraries (JAR Files)
The repository includes two pre-bundled JAR dependencies in the root directory that must be added to your project's classpath:

| JAR File | Library | Purpose in Project |
| :--- | :--- | :--- |
| `mysql-connector-java-8.0.28.jar` | MySQL Connector/J (JDBC Driver) | Establishes the database connection in `Connn.java` (`com.mysql.cj.jdbc.Driver`) and executes all SQL queries against the schema defined in `mini3rd.sql`. |
| `jcalendar-tz-1.3.3-4.jar` | JCalendar Swing UI Library | Provides the `JDateChooser` interactive calendar widget used in `Signup.java` for selecting the customer's Date of Birth. |
[cite: 1]

---

## Project Structure

```text
gcem-bank1-main/
├── Connn.java                      # JDBC database connection configuration
├── Login.java                      # Entry point & user authentication screen
├── Signup.java                     # Step 1: Personal details & DOB registration
├── Signup2.java                    # Step 2: Additional KYC & income details
├── Signup3.java                    # Step 3: Account type & card/PIN generation
├── main_Class.java                 # Main ATM transaction menu
├── Deposit.java                    # Cash deposit module
├── Withdrawl.java                  # Cash withdrawal module
├── FastCash.java                   # Quick preset cash withdrawal
├── BalanceEnquriy.java             # Current balance viewer
├── mini.java                       # Mini-statement transaction log
├── Pin.java                        # ATM PIN change module
├── Credit.java                     # Credit line management
├── Minicredit.java                 # Micro-credit request & summary
├── Repay.java                      # Credit repayment processing
├── AI_Help_UI.java                 # In-app AI help interface
├── mini3rd.sql                     # MySQL database schema & table definitions
├── mysql-connector-java-8.0.28.jar # MySQL JDBC driver
└── jcalendar-tz-1.3.3-4.jar        # Calendar UI library
