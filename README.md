# DCIT201 – Java OOP Assignment 1

## Student Information

- **Full Name:** Edward Amissah Nunoo
- **Student ID:** 22471365
- **Course:** DCIT201
- **Assignment:** Java Object-Oriented Programming Assignment 1

## GitHub Repository

**Public Repository:**  
https://github.com/nunooedward257/dcit201-assignment1-java-22471365

---

# Question 1: Encapsulation – Mobile Money Wallet

## Description

This program demonstrates encapsulation by implementing a Mobile Money Wallet.

The `MoMoWallet` class uses private fields to protect sensitive information such as the owner's name, phone number, PIN and balance.

It supports deposits, withdrawals, transfers and PIN changes. It also applies a daily withdrawal limit.

## How to Run

Open a terminal inside the `q1-encapsulation` folder and execute:

```bash
javac *.java
java WalletTest
```

## Program Output

Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Excessive withdrawal: false
Daily limit test: false
PIN change: true
Invalid phone caught: Invalid phone number

Final Wallet Details:
Ama Mensah (024****567): GHS 2500.00
Kojo Asare (020****543): GHS 500.00

## Answers to the README Questions

**Why are the fields private?**

The fields are private to protect the wallet's data from direct access and modification by other classes. This helps maintain data security and control.

**Why should there be no setBalance() or getPin() method?**

A `setBalance()` method could allow unauthorised changes to the wallet balance. A `getPin()` method could expose confidential PIN information. The wallet should instead control balance changes through validated transactions.

---

# Question 2: Inheritance – Transport Fares

## Description

This program demonstrates inheritance using a transport fare system.

The abstract-free parent class `Vehicle` provides common vehicle information and fare calculation behaviour. The subclasses are `Trotro`, `Taxi`, `IntercityBus` and `VipBus`.

The subclasses reuse and override methods from the parent class where necessary.

## How to Run

Open a terminal inside the `q2-inheritance` folder and execute:

```bash
javac *.java
java VehicleTest
```

## Program Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GHS 26.00
--------------------------
Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.00
--------------------------
Reg: GC-9876-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 70.00
--------------------------
Reg: GV-4321-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 135.00
--------------------------


## Answers to the README Questions

**What is the purpose of the `extends` keyword?**

The `extends` keyword allows a class to inherit fields and methods from another class. It promotes code reuse and establishes an inheritance relationship.

**What happens if you try to override a final method?**

Java produces a compilation error because a final method cannot be overridden by a subclass. The `getRegistrationNumber()` method is final to prevent subclasses from changing its implementation.

---

# Question 3: Polymorphism – Staff Payroll

## Description

This program demonstrates polymorphism through a staff payroll system.

The program contains an `Employee` parent class and three subclasses: `HourlyEmployee`, `CommissionEmployee` and `Intern`.

It demonstrates method overriding, method overloading and runtime polymorphism. The `Payroll` class calculates employee payments, bonuses and payroll descriptions.

## How to Run

Open a terminal inside the `q3-polymorphism` folder and execute:

```bash
javac *.java
java PayrollTest
```

**Note:** This program uses pattern matching with `instanceof`, so Java 16 or newer is required.

## Program Output

EMPLOYEE PAYROLL
ID: EMP001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: EMP002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3800.00
ID: EMP003 | Name: Akua Boateng | Role: Commission | Pay: GHS 2500.00
ID: EMP004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 12500.00
10% Bonus: GHS 500.00
15% Bonus: GHS 750.00

EMPLOYEE DESCRIPTIONS
Ama Mensah receives a monthly salary.
Kojo Asare worked 180.0 hours.
Akua Boateng made sales of GHS 10000.00
Yaw Owusu receives a fixed amount.


## Answers to the README Questions

**What is method overloading?**

Method overloading occurs when multiple methods have the same name but different parameter lists. In this program, `calculateBonus()` is overloaded to calculate bonuses using either a default percentage or a percentage supplied by the user.

**What is method overriding?**

Method overriding occurs when a subclass provides its own implementation of a method inherited from its parent class.

**What is the difference between compile-time and runtime polymorphism?**

Compile-time polymorphism is demonstrated through method overloading, while runtime polymorphism is demonstrated through method overriding. Java determines the appropriate overridden method based on the actual object at runtime.

---

# Question 4: Abstraction – Student Notification Service

## Description

This program demonstrates abstraction using an abstract class and an interface.

The abstract class `Notification` provides common notification information and behaviour. The `Schedulable` interface defines a scheduling capability.

The program supports SMS, Email and Push notifications. Each notification type has its own recipient validation and cost calculation.

The `NotificationService` class manages notifications, sends them and schedules eligible notifications.

## How to Run

Open a terminal inside the `q4-abstraction` folder and execute:

```bash
javac *.java
java NotificationTest
```

**Note:** This program uses pattern matching with `instanceof`, so Java 16 or newer is required.

## Program Output

=== SENDING NOTIFICATIONS ===
SMS to 0241234567: Your class starts at 9 AM. | Cost: GHS 0.05
SMS to 0201234567: This is a long notification me... | Cost: GHS 0.10
Email to edward@example.com: Your assignment submission was... | Cost: GHS 0.00
Push to tok_1234567890: You have a new notification. | Cost: GHS 0.00
FAILED: Invalid SMS recipient: 1234567890

Total notification cost: GHS 0.15

=== SCHEDULING NOTIFICATIONS ===
SMS to 0241234567 scheduled for 2026-12-27 09:00
SMS to 0201234567 scheduled for 2026-12-27 09:00
Email to edward@example.com scheduled for 2026-12-27 09:00

## Answers to the README Questions

**What happens when you attempt to instantiate the abstract Notification class directly?**

The compiler reports an error because an abstract class cannot be instantiated directly. It is designed to be extended by subclasses that implement its abstract methods.

**Why is Notification an abstract class while Schedulable is an interface?**

`Notification` is an abstract class because all notification types share common fields, constructors, getters and behaviour.

`Schedulable` is an interface because it defines a capability that only certain notification types support. SMS and Email implement it, while Push does not.

---

# Use of Artificial Intelligence

I used ChatGPT as an AI learning assistant during this assignment.

It helped me understand Java OOP concepts, plan the classes, review code, explain errors and understand how the different methods and classes work.

I reviewed and tested the programs and used the explanations to improve my understanding of encapsulation, inheritance, polymorphism and abstraction.

I take responsibility for understanding and being able to explain the submitted work.

---

# Conclusion

This assignment demonstrates the four major principles of Object-Oriented Programming in Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is organised in its own folder and includes its Java source files, test program and individual README file.

## Project Structure

```text
dcit201-assignment1-java-22471365/
├── README.md
├── .gitignore
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
└── q4-abstraction/
