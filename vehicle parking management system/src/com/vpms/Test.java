package com.vpms;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<ParkingSlot> slots = new ArrayList<>();
    static ArrayList<ParkingTicket> tickets = new ArrayList<>();

    static int customerId = 1;
    static int ticketId = 1;
    static double totalPayments = 0;

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            slots.add(new ParkingSlot(i));
        }

        System.out.println("==================================");
        System.out.println(" VEHICLE PARKING MANAGEMENT SYSTEM");
        System.out.println("==================================");

        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (!username.equals("admin") ||!password.equals("admin123")) {
            System.out.println("Invalid Login");
            return;
        }

        System.out.println("Login Successful");

        int choice;

        do {
            System.out.println("******** MAIN MENU ********");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Vehicle");
            System.out.println("3. View Parking Slots");
            System.out.println("4. Generate Parking Ticket");
            System.out.println("5. Close Parking Ticket");
            System.out.println("6. Payment Details");
            System.out.println("7. Parking Summary");
            System.out.println("8. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    addVehicle();
                    break;

                case 3:
                    viewSlots();
                    break;

                case 4:
                    generateTicket();
                    break;

                case 5:
                    closeTicket();
                    break;

                case 6:
                    paymentDetails();
                    break;

                case 7:
                    parkingSummary();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);
    }

    static void addCustomer() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer c = new Customer(customerId++, name, phone);
        customers.add(c);

        System.out.println("Customer Added Successfully");
    }

    static void addVehicle() {

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Vehicle Model: ");
        String model = sc.nextLine();

        Vehicle v = new Vehicle(number, type, model);
        vehicles.add(v);

        System.out.println("Vehicle Added Successfully");
    }

    static void viewSlots() {

        System.out.println("\nParking Slot Details");

        for (ParkingSlot p : slots) {
            p.display();
        }
    }

    static void generateTicket() {

        if (vehicles.isEmpty()) {
            System.out.println("Please Add Vehicle First");
            return;
        }

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        boolean found = false;

        for (Vehicle v : vehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(number)) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Vehicle Not Found");
            return;
        }

        ParkingSlot availableSlot = null;

        for (ParkingSlot p : slots) {
            if (!p.isOccupied()) {
                availableSlot = p;
                break;
            }
        }

        if (availableSlot == null) {
            System.out.println("Parking Slots Full");
            return;
        }

        availableSlot.setOccupied(true);

        ParkingTicket t = new ParkingTicket(ticketId++, number,availableSlot.getSlotNumber(), 100.0);

        tickets.add(t);

        System.out.println("Parking Ticket Generated Successfully");
        t.display();
    }

    static void closeTicket() {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        ParkingTicket ticket = null;

        for (ParkingTicket t : tickets) {
            if (t.getTicketId() == id) {
                ticket = t;
                break;
            }
        }

        if (ticket == null) {
            System.out.println("Ticket Not Found");
            return;
        }

        for (ParkingSlot p : slots) {
            if (p.getSlotNumber() == ticket.getSlotNumber()) {
                p.setOccupied(false);
                break;
            }
        }

        tickets.remove(ticket);

        System.out.println("Parking Ticket Closed Successfully");
    }

    static void paymentDetails() {

        if (tickets.isEmpty()) {
            System.out.println("No Parking Tickets Available");
            return;
        }

        for (ParkingTicket t : tickets) {
            t.display();
        }

        System.out.print("Enter Ticket ID for Payment: ");
        int id = sc.nextInt();

        for (ParkingTicket t : tickets) {

            if (t.getTicketId() == id) {

                if (t.isPaid()) {
                    System.out.println("Already Paid");
                } else {
                    t.setPaid(true);
                    totalPayments += t.getAmount();
                    System.out.println("Payment Successful");
                }

                return;
            }
        }

        System.out.println("Ticket Not Found");
    }

    static void parkingSummary() {

        System.out.println("====== PARKING SUMMARY ======");

        System.out.println("Total Customers: " + customers.size());
        System.out.println("Total Vehicles: " + vehicles.size());
        System.out.println("Total Parking Slots: " + slots.size());

        int occupied = 0;

        for (ParkingSlot p : slots) {
            if (p.isOccupied()) {
                occupied++;
            }
        }

        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + (slots.size() - occupied));

        System.out.println("Total Tickets: " + tickets.size());
        System.out.println("Total Payments: Rs." + totalPayments);
    }
}


