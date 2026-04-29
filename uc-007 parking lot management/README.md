# 🚗 Parking Lot Management System

## 📌UG-007 Problem Statement

Design and implement a Parking Lot Management System that handles vehicle entry, slot allocation, ticket generation, billing, and exit in a multi-floor parking structure.

---

## ⚙️ Approach / Logic

The system is designed using Object-Oriented Programming principles:

* **Model Layer**: Represents core entities like Vehicle, ParkingSlot, Ticket, and Floor.
* **Service Layer**: Handles business logic such as slot allocation, billing, and ticket generation.
* **Repository Layer**: Stores parking data (floors and active tickets).
* **Utility Layer**: Generates unique IDs.

### 🔄 Flow:

1. Vehicle enters → system captures vehicle number
2. Finds nearest available slot
3. Allocates slot and generates ticket
4. On exit → calculates duration and billing
5. Payment processed → slot freed

---

## 🧠 Concepts Used

* Encapsulation (private variables with getters)
* Modular design (separate layers)
* Exception handling
* DRY principle (reusable logic)

---

## ▶️ Steps to Execute

### 1. Compile

```
javac model/*.java enums/*.java service/*.java repository/*.java util/*.java Main.java
```

### 2. Run

```
java Main
```

---

## 🖥️ Sample Output

```
1.Entry  2.Exit  3.Exit App

Vehicle Number: TN01AB1234
Allocated: F1-S1
Ticket: T-1

Ticket ID: T-1
Payment successful: ₹50
Exit Done
```

---

## ⚠️ Edge Cases Handled

* Invalid ticket ID
* Parking lot full
* Slot already occupied
* Ticket already closed

---

## ✅ Conclusion

The system efficiently manages parking operations with proper slot tracking, billing, and error handling.
