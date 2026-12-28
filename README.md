# DCIT201 Assignment 1 – Object-Oriented Programming

**Name:** Acheampong Desiree Kurang  
**Student ID:** 22481047  
**GitHub Repository:** https://github.com/des-i-ray/dcit201-assignment1-java-22481047

## Project Overview

This assignment demonstrates the four major principles of Object-Oriented Programming (OOP) using Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is organised in a separate folder and includes its own test program.

## Project Structure

```text
dcit201-assignment1-java/
│
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
├── q4-abstraction/
│
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) 21 or later
- A Java-compatible code editor or terminal

## How to Compile and Run

Open the terminal in the folder for the question you want to run.

For Question 1:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

For the other questions, use their respective folders and test classes:

| Question | Folder | Test class |
|---|---|---|
| 1 | q1-encapsulation | WalletTest |
| 2 | q2-inheritance | VehicleTest |
| 3 | q3-polymorphism | EmployeeTest |
| 4 | q4-abstraction | NotificationTest |

## Question 1 – Encapsulation

**Topic:** Mobile Money Wallet

This question implements a mobile money wallet using encapsulation. Sensitive information such as the PIN and balance is kept private, and changes to the wallet are controlled through methods.

The test program demonstrates deposits, withdrawals, transfers, PIN changes, invalid inputs and transaction limits.

### Explanation

- **Why is there no `setBalance()` method?**  
  A public setter would allow the balance to be changed without checking the wallet's rules. The deposit and withdrawal methods provide controlled ways to update it.

- **Why is there no `getPin()` method?**  
  The PIN is sensitive information and should not be exposed through a getter.

- **What is the risk of making the balance public?**  
  Any part of the program could directly change the balance, even without a valid transaction. This would compromise the security and integrity of the wallet.

### Test Output

```text
Deposits
Ama deposits 10000 -> SUCCESS
Ama deposits -50 (invalid) -> REJECTED
Kofi deposits 500 -> SUCCESS

Withdrawals
Ama withdraws 100 with wrong PIN -> REJECTED
Ama withdraws 300 with correct PIN -> SUCCESS

Transfer
Ama sends 700 to Kofi -> SUCCESS
Ama sends to herself -> REJECTED
Ama sends to null -> REJECTED

Limits
Ama withdraws 20000 (more than balance) -> REJECTED
Ama withdraws 4500 (breaks daily limit of 5000) -> REJECTED

PIN change
Ama changes PIN with wrong old PIN -> REJECTED
Ama changes PIN to 12 (not 4 digits) -> REJECTED
Ama changes PIN 1234 -> 5678 -> SUCCESS
Ama withdraws 50 with old PIN -> REJECTED
Ama withdraws 50 with new PIN -> SUCCESS

Final state
Ama Mensah (024****567): GHS 8950.00 | transactions: 4
Kofi Boateng (055****890): GHS 1200.00 | transactions: 2
```

## Question 2 – Inheritance

**Topic:** Vehicle Fare Management System

This question demonstrates inheritance in Java through a vehicle fare management system.

The `Vehicle` class serves as the parent class, while `Trotro`, `Taxi`, and `IntercityBus` inherit from it. `VipBus` inherits from `IntercityBus`.

The different vehicle types calculate fares according to their specific requirements. The test program stores all five vehicle types in a `Vehicle` array and demonstrates runtime polymorphism.

### Final Method Experiment

An attempt was made to override `getRegistrationNumber()` in the `Taxi` class. The compiler produced the following error:

```text
overridden method is final
1 error
```

This demonstrates that a method declared `final` in a parent class cannot be overridden by its subclasses.

### Test Output

The program was tested using a 20 km journey.

| Vehicle | Fare |
|---|---:|
| Vehicle | GHS 35.00 |
| Trotro | GHS 18.00 |
| Taxi | GHS 48.00 |
| IntercityBus | GHS 50.00 |
| VipBus | GHS 75.00 |

All five vehicle types produced the expected details and fares.

## Question 3 – Polymorphism

**Topic:** Employee Payroll Management System

This question demonstrates polymorphism in Java through an employee payroll management system.

The `Employee` class is the parent class. `HourlyEmployee`, `CommissionEmployee`, and `Intern` extend it and provide their own implementations where necessary.

### Polymorphism Demonstrated

- **Runtime polymorphism:** The `calculatePay()` and `getRole()` methods are overridden by subclasses. An `Employee` reference can therefore call the appropriate subclass implementation at runtime.
- **Compile-time polymorphism:** The `calculateBonus()` method is overloaded. It can calculate a default 10% bonus or a custom percentage bonus.

The `Payroll` class also calculates the total payroll and describes employees using pattern matching with `instanceof`.

### Test Output

```text
Staff
[S001] Kwame Asante | Salaried | GHS 4500.00
[H002] Abena Osei | Hourly | GHS 3800.00
[C003] Yaw Darko | Commission | GHS 4500.00
[I004] Efua Quaye | Intern | GHS 1200.00

Total payroll
GHS 14000.00

Bonus for Abena Osei
Default (10%): GHS 380.00
Custom  (15%): GHS 570.00

describe()
Kwame Asante is paid a fixed amount.
Abena Osei worked 180.0 hours.
Yaw Darko sold GHS 50000.00 this month.
Efua Quaye is paid a fixed amount.
```

The successful output demonstrates that each employee receives the correct pay according to their employee type.

## Question 4 – Abstraction

**Topic:** Notification Management System

This question demonstrates abstraction using an abstract class and an interface to build a notification management system.

The abstract `Notification` class contains shared recipient and message information, as well as common sending behaviour. `SmsNotification`, `EmailNotification`, and `PushNotification` extend this class and provide their own implementations of the abstract methods.

### Abstraction Demonstrated

- **Abstract class:** `Notification` defines common properties and methods while requiring subclasses to implement `getChannel()`, `isValidRecipient()`, and `getCost()`.
- **Interface:** `Schedulable` defines the scheduling capability. SMS and Email notifications implement this interface, while Push notifications do not.
- **Final method:** The `send()` method in `Notification` is declared `final`, preventing subclasses from changing the sending process.
- **Runtime polymorphism:** `NotificationService` manages different notification types through a `List<Notification>`.

The system validates recipients, calculates notification costs, sends notifications and schedules only valid notifications that support scheduling.

### Test Output

```text
Long SMS length: 253 characters

sendAll()
SENT [SMS] to 0241234567 | "Lectures resume on Monday at 8..." | Cost: GHS 0.05
SENT [SMS] to 0551234890 | "Reminder: end of semester exam..." | Cost: GHS 0.10
SENT [Email] to ama.mensah@school.edu.gh | "Your results are ready." | Cost: GHS 0.00
SENT [Push] to tok_abc123def456 | "Library closes at 6pm today." | Cost: GHS 0.00
FAILED [SMS]: invalid recipient "12345"
FAILED [Email]: invalid recipient "kofi.school.edu"
FAILED [Push]: invalid recipient "tok_short"

Total cost of valid notifications: GHS 0.15

scheduleAll()
SMS to 0241234567 scheduled for 2027-01-05 08:00
SMS to 0551234890 scheduled for 2027-01-05 08:00
Email to ama.mensah@school.edu.gh scheduled for 2027-01-05 08:00
Skipped Push to tok_abc123def456 (not schedulable)
Skipped SMS to 12345 (invalid recipient)
Skipped Email to kofi.school.edu (invalid recipient)
Skipped Push to tok_short (invalid recipient)
Scheduled: 3
```

The successful output demonstrates recipient validation, cost calculation, notification sending and scheduling restrictions.

## AI Assistance Declaration

AI tools were used for explanations, clarification of Java concepts and assistance with understanding errors. The implementation and testing of the assignment were carried out by the student.