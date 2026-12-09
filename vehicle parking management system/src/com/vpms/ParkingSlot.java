
package com.vpms;

public class ParkingSlot {

    
    private int slotNumber;
    private boolean isOccupied;

  
    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.isOccupied = false;
    }

   
    public int getSlotNumber() {
        return slotNumber;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

   
    public void setSlotNumber(int slotNumber) {
        this.slotNumber = slotNumber;
    }

    public void setOccupied(boolean isOccupied) {
        this.isOccupied = isOccupied;
    }

    
    public void display() {
        System.out.println("Slot: " + slotNumber +  " | Status: " + (isOccupied ? "Occupied" : "Available"));
    }


	@Override
	public String toString() {
		return "ParkingSlot [slotNumber=" + slotNumber + ", isOccupied=" + isOccupied + "]";
	}
    
}
