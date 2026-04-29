package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a floor in the parking lot.
 * Each floor contains multiple parking slots.
 */
public class Floor {

    private final int floorNumber;
    private final List<ParkingSlot> slots;

    public Floor(int floorNumber) {
        if (floorNumber < 0) {
            throw new IllegalArgumentException("Floor number cannot be negative");
        }
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
    }

    /**
     * Adds a parking slot to this floor.
     */
    public void addSlot(ParkingSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null");
        }
        slots.add(slot);
    }

    /**
     * Returns all slots (read-only view).
     */
    public List<ParkingSlot> getSlots() {
        return Collections.unmodifiableList(slots);
    }

    /**
     * Returns available (unoccupied) slots on this floor.
     */
    public List<ParkingSlot> getAvailableSlots() {
        List<ParkingSlot> available = new ArrayList<>();
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable()) {
                available.add(slot);
            }
        }
        return available;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    /**
     * @return total slots on this floor
     */
    public int getTotalSlots() {
        return slots.size();
    }

    /**
     * @return number of occupied slots
     */
    public int getOccupiedCount() {
        int count = 0;
        for (ParkingSlot slot : slots) {
            if (!slot.isAvailable()) {
                count++;
            }
        }
        return count;
    }
}