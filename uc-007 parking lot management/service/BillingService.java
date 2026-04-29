public class BillingService {

    public double calculate(Ticket ticket) {
        long hours = ticket.getDuration();
        if (hours == 0) hours = 1;
        return hours * 50;
    }
}