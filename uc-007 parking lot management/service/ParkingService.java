public ParkingSlot findAvailableSlot(Vehicle vehicle) {
    for (Floor floor : repo.getFloors()) {
        for (ParkingSlot slot : floor.getSlots()) {

            if (!slot.isAvailable()) continue;

            // Matching logic
            if (vehicle.getType() == VehicleType.TWO_WHEELER 
                && slot.getType() == SlotType.SMALL) return slot;

            if (vehicle.getType() == VehicleType.FOUR_WHEELER 
                && slot.getType() == SlotType.MEDIUM) return slot;
        }
    }
    return null;
}
