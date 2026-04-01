import java.util.LinkedList;
import java.util.Queue;

/**
 * Book My Stay App - Use Case 5
 * Booking Request Queue (First-Come-First-Served)
 */

// Reservation class
class Reservation {
    private String guestName;
    private String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    String getGuestName() {
        return guestName;
    }

    String getRoomType() {
        return roomType;
    }

    void display() {
        System.out.println("Guest: " + guestName + ", Requested Room: " + roomType);
    }
}

// Booking Queue class
class BookingQueue {
    private Queue<Reservation> queue;

    BookingQueue() {
        queue = new LinkedList<>();
    }

    // Add request (enqueue)
    void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    // Display all requests
    void displayQueue() {
        System.out.println("\nCurrent Booking Queue (FIFO):");
        for (Reservation r : queue) {
            r.display();
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v5.0");

        BookingQueue bookingQueue = new BookingQueue();

        // Simulating booking requests
        bookingQueue.addRequest(new Reservation("Alice", "Single Room"));
        bookingQueue.addRequest(new Reservation("Bob", "Double Room"));
        bookingQueue.addRequest(new Reservation("Charlie", "Suite Room"));

        // Display queue
        bookingQueue.displayQueue();
    }
}
