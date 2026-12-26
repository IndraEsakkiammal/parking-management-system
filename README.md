# Parking Management System

## About the Project

A console-based Parking Management System developed using Java. This application manages parking slots, vehicle allocation, parking duration, and fare calculation.

Users can book available parking slots, release occupied slots, and view parking details through a simple menu-driven interface.

## Features

- **Parking Slot Initialization:** Create the required number of parking slots, each with a unique slot ID and fare.
- **Slot Booking:** Allocate an available parking slot to a vehicle.
- **Slot Status Management:** Update slot status between `OCCUPIED` and `UNOCCUPIED`.
- **Parking Duration:** Record the parking duration provided during booking.
- **Fare Calculation:** Calculate the parking fee when a vehicle is released.
- **Slot Release:** Release an occupied parking slot after vehicle checkout.
- **Display Parking Details:** View slot ID, vehicle number, parking duration, and slot status.
- **Edge Case Handling:** Handle scenarios such as unavailable parking spaces and invalid vehicle numbers.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- VS Code

## Project Structure

Parking/
├── parking.java
├── slot.java
├── README.md
└── .gitignore