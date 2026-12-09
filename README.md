Vehicle Parking Management System (VPMS)

Project Description

The Vehicle Parking Management System is a console-based Java application developed to manage vehicle parking activities. It helps the admin add customers, register vehicles, check parking slot availability, generate parking tickets, manage payments, and view parking summaries.

Technologies Used

- Java (Core Java)
- Eclipse IDE
- ArrayList
- Scanner
- Object-Oriented Programming (OOP)

Project Structure

VehicleParkingManagementSystem
│
└── src
    └── com.vpms
        ├── Customer.java
        ├── Vehicle.java
        ├── ParkingSlot.java
        ├── ParkingTicket.java
        └── Test.java

Features

1. Admin Login – Secure access using username and password.
2. Add Customer – Store customer ID, name, and phone number.
3. Add Vehicle – Register vehicle number, type, and model.
4. View Parking Slots – Check available and occupied parking slots.
5. Generate Parking Ticket – Generate tickets with ticket ID, vehicle number, slot number, and parking fee.
6. Close Parking Ticket – Close the parking ticket and make the slot available.
7. Payment Details – Manage parking fee payments.
8. Parking Summary – Display customer, vehicle, slot, ticket, and payment details.

OOP Concepts Used

- Encapsulation: Private variables with getters and setters.
- Classes and Objects: Customer, Vehicle, ParkingSlot, and ParkingTicket.
- Constructors: Initialize object details.
- Methods: Perform different parking operations.

Default Login Details

Username: admin
Password: admin123

Parking Details

- Total Parking Slots: 5
- Parking Fee: Rs.100 per ticket
- Storage: ArrayList
- Application Type: Console-Based

How to Run the Project

1. Open Eclipse IDE.
2. Create a Java project.
3. Create a package named "com.vpms".
4. Create the five Java files listed above.
5. Copy the project code into the respective files.
6. Run "Test.java".
7. Enter the admin login details.
8. Select the required option from the main menu.

Sample Main Menu

******** MAIN MENU ********
1. Add Customer
2. Add Vehicle
3. View Parking Slots
4. Generate Parking Ticket
5. Close Parking Ticket
6. Payment Details
7. Parking Summary
8. Exit

Enter Your Choice:

Future Enhancements

- Database connectivity using MySQL.
- Online payment integration.
- Graphical User Interface (GUI).
- Real-time parking slot tracking.

Author

Kicchala Nehasree

Project Type

Core Java | Console-Based Application
