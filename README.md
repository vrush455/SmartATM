# SmartATM

SmartATM is a console-based ATM interface project built using Java. It allows users to log in using a user ID and PIN, then perform ATM operations such as viewing transaction history, withdrawing money, depositing money, transferring money, and checking balance.

## Features

- User login with User ID and PIN
- Transaction history
- Withdraw money
- Deposit money
- Transfer money
- Check account balance
- Input validation
- Multiple demo accounts

## Technologies Used

- Java
- Eclipse IDE
- Object-Oriented Programming
- Collections Framework
- LocalDateTime API

## Demo Credentials

| User ID | PIN  | Name |
|--------|------|------|
| 101    | 1234 | Vrushali |
| 102    | 2222 | Aarav |
| 103    | 3333 | Neha |

## How to Run

1. Open the project in Eclipse.
2. Open `Main.java`.
3. Right-click and select `Run As > Java Application`.
4. Enter demo credentials and use the ATM menu.

## Project Structure

```text
SmartATM/
├── src/
│   └── com.smartATM/
│       ├── Main.java
│       ├── ATM.java
│       ├── Account.java
│       ├── Bank.java
│       └── Transaction.java
├── README.md
└── module-info.java