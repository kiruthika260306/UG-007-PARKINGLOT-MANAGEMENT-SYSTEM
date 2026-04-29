public class ParkingSlot {
    private String slotId;
    private SlotType type;
    private boolean occupied;

    public ParkingSlot(String slotId, SlotType type) {
        this.slotId = slotId;
        this.type = type;
        this.occupied = false;
    }

    public boolean isAvailable() {
        return !occupied;
    }

    public void occupy() {
        occupied = true;
    }

    public void vacate() {
        occupied = false;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getType() {
        return type;
    }
}