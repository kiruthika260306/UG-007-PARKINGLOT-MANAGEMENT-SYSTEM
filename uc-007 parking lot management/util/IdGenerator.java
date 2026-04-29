
package util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Utility class for generating unique IDs.
 * Thread-safe implementation using counters.
 */
public class IdGenerator {

    private static final AtomicInteger ticketCounter = new AtomicInteger(0);
    private static final AtomicInteger slotCounter = new AtomicInteger(0);

    private IdGenerator() {
        // prevent instantiation
    }

    /**
     * Generates unique Ticket ID
     * Example: T-1, T-2, T-3
     */
    public static String generateTicketId() {
        return "T-" + ticketCounter.incrementAndGet();
    }

    /**
     * Generates unique Slot ID
     * Example: S-1, S-2
     */
    public static String generateSlotId() {
        return "S-" + slotCounter.incrementAndGet();
    }
}