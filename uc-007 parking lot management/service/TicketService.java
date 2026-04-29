public class TicketService {

    public Ticket createTicket(Vehicle v, ParkingSlot slot) {
        String id = "T" + System.currentTimeMillis();
        return new Ticket(id, v.getNumber(), slot);
    }
}