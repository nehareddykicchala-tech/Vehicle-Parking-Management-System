package com.vpms;
public class ParkingTicket {

    private int ticketId;
    private String vehicleNumber;
    private int slotNumber;
    private double amount;
    private boolean isPaid;

    public ParkingTicket(int ticketId, String vehicleNumber,
                         int slotNumber, double amount) {
        this.ticketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        this.slotNumber = slotNumber;
        this.amount = amount;
        this.isPaid = false;
    }

    public int getTicketId() {
        return ticketId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return isPaid;
    }

   
    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setSlotNumber(int slotNumber) {
        this.slotNumber = slotNumber;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaid(boolean isPaid) {
        this.isPaid = isPaid;
    }

    public void display() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Parking Slot: " + slotNumber);
        System.out.println("Parking Fee: Rs." + amount);
        System.out.println("Payment Status: " +(isPaid ? "Paid" : "Pending"));
    }

	@Override
	public String toString() {
		return "ParkingTicket [ticketId=" + ticketId + ", vehicleNumber=" + vehicleNumber + ", slotNumber=" + slotNumber
				+ ", amount=" + amount + ", isPaid=" + isPaid + "]";
	}
    
}

	

