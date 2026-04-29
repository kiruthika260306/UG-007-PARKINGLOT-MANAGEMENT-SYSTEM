import java.time.LocalDateTime;

public class Ticket {
    private String id;
    private String vehicleNumber;
    private ParkingSlot slot;
    private LocalDateTime entry;
    private LocalDateTime exit;

    public Ticket(String id, String vehicleNumber, ParkingSlot slot) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.slot = slot;
        this.entry = LocalDateTime.now();
    }

    public void close() {
        this.exit = LocalDateTime.now();
    }

    public long getDuration() {
        return java.time.Duration.between(entry, exit).toHours();
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public String getId() {
        return id;
    }
}