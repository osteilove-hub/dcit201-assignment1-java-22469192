# DCIT 201 Programming I - Assignment 1

**Name:** Steilove Ohene-sabi  
**Student ID:** 22469192  
**University:** University of Ghana, Department of Computer Science  
**Academic Year:** 2026/2027, First Semester  
**Repository:** https://github.com/osteilove-hub/dcit201-assignment1-java-22469192

This assignment covers encapsulation, inheritance, polymorphism and abstraction in Java. Each question is in its own folder.

## How to run

Open a terminal in the repository folder. Run one question at a time. Return to the main folder before moving to another question.

**Question 1**
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

**Question 2**
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

**Question 3**
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

**Question 4**
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation

I kept the wallet's balance and PIN private so they cannot be accessed or changed directly from outside the class.

**Why no `setBalance()`?** The balance should only change through deposit, withdraw and transfer methods, because those methods check whether an operation is allowed.

**Why no `getPin()`?** Other classes should not be able to read someone's PIN. The wallet only checks a PIN when it is needed.

**What if `balance` were public?** Another class could change it without making a deposit or checking the rules.

### WalletTest output

```text
===== MOBILE MONEY WALLET TEST =====

1. Valid Deposit:
Deposited GHS 7000.00. New balance: GHS 7000.00

2. Invalid Deposit:
Invalid deposit amount.

3. Withdrawal with Wrong PIN:
Incorrect PIN.

4. Successful Withdrawal:
Withdrew GHS 1000.00. New balance: GHS 6000.00

5. Transfer Between Wallets:
Transferred GHS 500.00 to Kwame Asante. New balance: GHS 5500.00

6. Withdrawal Larger Than Balance:
Insufficient balance.

7. Daily Withdrawal Limit Test:
Daily withdrawal limit exceeded.

8. PIN Change:
PIN changed successfully.

Testing New PIN:
Withdrew GHS 100.00. New balance: GHS 5400.00

9. Invalid Phone Number Test:
Invalid phone number caught: Invalid phone number

===== FINAL WALLET DETAILS =====
Owner: Ama Mensah | Phone: 0241234567 | Balance: GHS 5400.00
Owner: Kwame Asante | Phone: 0559876543 | Balance: GHS 500.00

===== TRANSACTION COUNTS =====
Ama Mensah: 4 transactions
Kwame Asante: 1 transactions
```

## Question 2: Inheritance

All the vehicles inherit common details from `Vehicle`. Each type can calculate its fare differently.

### Class hierarchy

```text
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

### Why can't Taxi override `getRegistrationNumber()`?

I tried adding this method inside `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```
**Compiler error:**

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
It fails because `getRegistrationNumber()` is marked `final` in `Vehicle`. Subclasses can use that method but cannot replace it with their own version.

### VehicleTest output
===== TRANSPORT FARE SYSTEM =====

Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
Fare for 20 km: GHS 21.00

Reg: GR-5678-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 72.00

Reg: GR-9012-26 | Capacity: 50 | Company: VIP Jeoun Transport
Fare for 20 km: GHS 110.00

Reg: GR-3456-27 | Capacity: 40 | Company: STC Transport | Wi-Fi: Yes
Fare for 20 km: GHS 195.00
```

## Question 3: Polymorphism

The payroll uses one `Employee[]` array for different types of workers.

**Compile-time polymorphism:** `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` have the same name but different parameters. This is method overloading, and Java chooses which one to call based on the arguments.

**Runtime polymorphism:** Hourly and commission employees override `calculatePay()`, and the different employee types override `getRole()` where needed. Java calls the version that belongs to the actual object.

**Why does each employee show the right role?** Even though the array is `Employee[]`, it still contains different employee objects. The `toString()` method calls `getRole()` and `calculatePay()`, so each employee's own methods are used.

### PayrollTest output

```text
===== STAFF PAYROLL SYSTEM =====
Staff ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.00
Staff ID: EMP002 | Name: Fiifi codjoe | Role: Hourly | Pay: GHS 3500.00
Staff ID: EMP003 | Name: Ruskin Kudah | Role: Commission | Pay: GHS 2500.00
Staff ID: EMP004 | Name: Thomas Appaih | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 10200.00
Default Bonus (10%): GHS 300.00
Custom Bonus (15%): GHS 450.00

===== EMPLOYEE DESCRIPTIONS =====
Ama Mensah receives a fixed amount.
Fiifi codjoe worked 170.0 hours.
Ruskin Kudah made GHS 10000.0 in sales.
Thomas Appaih receives a fixed amount.
```

## Question 4: Abstraction

The `Notification` class holds the details shared by SMS, email and push notifications. Each type handles its own validation and cost.

### Why can't I create `new Notification(...)`?

This is the line to test:

```java
Notification n = new Notification("0241234567", "Hello");
```

**Compiler error:**

```text
error: Notification is abstract; cannot be instantiated
```

`Notification` is abstract, so I cannot create an object from it directly. I have to create an SMS, email or push notification instead.

### Why an abstract class and an interface?

I used an **abstract class** for `Notification` because all notification types share a recipient, message and `send()` method.

I used the **`Schedulable` interface** because only SMS and email need scheduling. Push notifications do not implement it.

### NotificationTest output

```text
===== SENDING NOTIFICATIONS =====
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable has... | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Your semester results are now ... | Cost: GHS 0.00
Channel: Push | Recipient: tok_123456789 | Message: You have a new faculty announc... | Cost: GHS 0.00
FAILED: Invalid recipient - 12345
Channel: SMS | Recipient: 0551234567 | Message: Important faculty announcement... | Cost: GHS 0.10

Total Cost: GHS 0.15

===== SCHEDULING NOTIFICATIONS =====
SMS scheduled for 0241234567 at 2026-12-30 10:00
Email scheduled for student@gmail.com at 2026-12-30 10:00
SMS scheduled for 0551234567 at 2026-12-30 10:00
```
