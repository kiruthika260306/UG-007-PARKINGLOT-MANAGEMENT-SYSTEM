
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ParkingRepository repo = new ParkingRepository();

        // Initialize slots
        repo.addSlot(new ParkingSlot("S1", SlotType.SMALL));
        repo.addSlot(new ParkingSlot("S2", SlotType.MEDIUM));
        repo.addSlot(new ParkingSlot("S3", SlotType.LARGE));

        ParkingService parkingService = new ParkingService(repo);
        TicketService ticketService = new TicketService();
        BillingService billingService = new BillingService();
        PaymentService paymentService = new PaymentService();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Entry\n2. Exit\n3. Exit App");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Vehicle Number: ");
                String num = sc.next();

                Vehicle v = new Vehicle(num, VehicleType.FOUR_WHEELER);

                ParkingSlot slot = parkingService.allocateSlot(v);

                if (slot == null) {
                    System.out.println("Parking Full");
                    continue;
                }

                slot.occupy();
                Ticket ticket = ticketService.createTicket(v, slot);
                repo.saveTicket(ticket);

                System.out.println("Allocated Slot: " + slot.getSlotId());
                System.out.println("Ticket ID: " + ticket.getId());
            }

            else if (choice == 2) {
                System.out.print("Enter Ticket ID: ");
                String id = sc.next();

                Ticket ticket = repo.getTicket(id);

                if (ticket == null) {
                    System.out.println("Invalid Ticket");
                    continue;
                }

                ticket.close();

                double amount = billingService.calculate(ticket);
                paymentService.pay(amount);

                ticket.getSlot().vacate();
                repo.removeTicket(id);

                System.out.println("Exit Done");
            }

            else {
                break;
            }
        }
    }
}
//javac */*.java Main.java