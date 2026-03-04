# 🅿️ Parking Garage System

A Java-based console application that simulates a **parking garage management system**.  
The system manages vehicle entry, parking spot allocation, ticket generation, and payment processing when vehicles exit the parking lot.

This project demonstrates **Object-Oriented Programming (OOP)** principles and modular system design.

---

## 📌 Features

- Vehicle entry and exit management
- Parking spot allocation
- Ticket generation for parked vehicles
- Parking duration tracking
- Automatic fee calculation
- Payment processing
- Spot availability management

---

## ⚙️ Tech Stack

- Java
- Object-Oriented Programming (OOP)
- Java Time API (`LocalDateTime`, `Duration`)
- Modular package architecture

---

## 🏗 System Architecture

The system is designed using modular classes representing real-world components.

Main Components:

- **Vehicle** – Stores vehicle details
- **ParkingSpot** – Represents a parking space
- **Ticket** – Generated when a vehicle enters
- **Tariff** – Calculates parking fee
- **Payment** – Handles payment processing
- **ExitGate** – Calculates payment and processes exit

---

## 📂 Project Structure

```
ParkingGarage
│
└── src
    │
    ├── com.parkinggarage.model
    │       Vehicle.java
    │       ParkingSpot.java
    │       Ticket.java
    │       Tariff.java
    │       Payment.java
    │       ExitGate.java
    │
    └── Main.java
```

---

## 🚗 How It Works

1. A vehicle enters the parking garage.
2. The system assigns an available parking spot.
3. A parking ticket is generated with entry time.
4. When the vehicle exits:
   - Parking duration is calculated.
   - Fee is calculated based on tariff rules.
   - Payment is processed.
   - Parking spot becomes available again.

---

## 💰 Fee Calculation

Parking fee is calculated based on:

- Vehicle type
- Parking duration

The tariff system determines the total amount to be paid.

---

## ▶️ How to Run

Compile the project:

```
javac Main.java
```

Run the application:

```
java Main
```

Or run directly from IDE:

```
Right Click → Main.java → Run As → Java Application
```

---

## 📈 Future Improvements

- Add graphical interface (JavaFX / Swing)
- Store parking records in a database
- Implement multiple parking floors
- Add reservation system
- Integrate online payment gateway

---

## 👨‍💻 Author

Developed by **Surender**  
Java Developer | Backend Systems | OOP & DSA
