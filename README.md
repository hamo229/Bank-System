# 🏦 Java Banking System

A simple **Bank Management System** built with **Java**, applying OOP concepts, data persistence, and transaction management.  
This project simulates a basic banking environment where customers can create accounts, deposit/withdraw money, and view their transactions.

---

## 📂 Project Structure

BankSystem/
├── src/
│ ├── model/
│ │ ├── Account.java
│ │ ├── Customer.java
│ │ ├── Transaction.java
│ │ └── AccountType.java
│ ├── service/
│ │ ├── BankService.java
│ │ └── FileDataService.java
│ └── Main.java

---

## ⚙️ Features

- 👤 **Customer Management**
  - Create new customers with ID, password, and personal details.
- 💳 **Account Management**
  - Multiple account types (`Savings`, `Current`, `Fixed Deposit`).
  - Each account has its own password.
- 💰 **Transactions**
  - Deposit & Withdraw money securely.
  - Each account maintains a **transaction history**.
- 💾 **Data Persistence**
  - Data stored in binary files using Java Serialization.
  - Customers, Accounts, and Transactions are reloaded when system restarts.
- 🔐 **Basic Authentication**
  - Password protection for both customers and accounts.
- 📊 **Transaction Tracking**
  - View all transactions per account.

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/YourUserName/BankSystem.git
cd BankSystem/src


```

2. Compile the Code
   javac -d . Main.java

3. Run the Program
   java Main

📋 Menu Options

Banking System Menu

1. Create Customer
2. Create Account
3. Deposit
4. Withdraw
5. View Account
6. View Transactions
7. Exit

🛠️ Technologies Used

Java 17
OOP Principles
Serialization (for file-based persistence)

👨‍💻 Author

Developed by Mohamed Saad ✨

📌 Feel free to fork & contribute!
