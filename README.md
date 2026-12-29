# Console-Based Banking Application

A simple console-based banking system written in Java with role-based menus for **Admin** and **Customer (`user`)** accounts.

## Features

### Customer (`user`)
- Check account balance
- Transfer funds to another user
- View transaction history
- Raise a cheque book request (and check approval status)

### Admin (`admin`)
- Create a new customer account
- View all transactions of a user
- Check the account balance of a user
- Approve pending cheque book requests

## Project Structure

```text
src/
└── com/bank/
    ├── entity/
    │   ├── Account.java        # Account model (credentials, role, balance)
    │   └── Transaction.java    # Transaction record (debit/credit details)
    ├── main/
    │   └── Main.java           # Entry point & console menus
    ├── repository/
    │   └── UserRepository.java # In-memory storage for accounts, transactions, and requests
    └── service/
        └── UserService.java    # Service layer delegating to UserRepository
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) installed (`javac` and `java` available in `PATH`)

### From the Terminal

Compile all Java source files into the `out/` directory and run `Main`:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.bank.main.Main
```

### From IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA (`BANKING_APPLICATION.iml` configures `src` as the sources root).
2. Open `src/com/bank/main/Main.java` and run `Main.main()`.

## Sample Accounts

The application pre-loads the following accounts in `UserRepository.java`:

| Username | Password | Role | Initial Balance |
| :--- | :--- | :--- | :--- |
| `Saravanan` | `s` | `admin` | `0.0` |
| `Rithish` | `r` | `user` | `1000.0` |
| `Saroja` | `s` | `user` | `2000.0` |
| `Nandhini` | `n` | `user` | `3000.0` |
