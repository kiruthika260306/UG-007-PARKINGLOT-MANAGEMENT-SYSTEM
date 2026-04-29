import java.util.*;

public class ParkingRepository {

    private List<ParkingSlot> slots = new ArrayList<>();
    private Map<String, Ticket> activeTickets = new HashMap<>();

    public void addSlot(ParkingSlot slot) {
        slots.add(slot);
    }

    public List<ParkingSlot> getSlots() {
        return slots;
    }

    public void saveTicket(Ticket ticket) {
        activeTickets.put(ticket.getId(), ticket);
    }

    public Ticket getTicket(String id) {
        return activeTickets.get(id);
    }

    public void removeTicket(String id) {
        activeTickets.remove(id);
    }
}