import java.util.*;

/**
 * Book My Stay App - Use Case 11
 * Concurrent Booking Simulation (Thread Safety)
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
}

// Thread-safe Booking Queue
class BookingQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    // synchronized add
    synchronized void addRequest(Reservation r) {
        queue.offer(r);
    }

    // synchronized remove
    synchronized Reservation getNextRequest() {
        return queue.poll();
    }

    synchronized boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Shared Inventory (Critical Section)
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 2);
    }

    // synchronized method → critical section
    synchronized boolean allocateRoom(String type) {
        int count = inventory.getOrDefault(type, 0);

        if (count > 0) {
            inventory.put(type, count - 1);
            return true;
        }
        return false;
    }
}

// Booking Processor (Thread)
class BookingProcessor extends Thread {

    private BookingQueue queue;
    private RoomInventory inventory;

    BookingProcessor(BookingQueue queue, RoomInventory inventory) {
        this.queue = queue;
        this.inventory = inventory;
    }

    public void run() {
        while (true) {

            Reservation r;

            // synchronized queue access
            synchronized (queue) {
                if (queue.isEmpty()) {
                    break;
                }
                r = queue.getNextRequest();
            }

            if (r != null) {
                processBooking(r);
            }
        }
    }

    private void processBooking(Reservation r) {

        boolean success = inventory.allocateRoom(r.getRoomType());

        if (success) {
            System.out.println(Thread.currentThread().getName() +
                    " → Booking Confirmed for " + r.getGuestName());
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " → Booking Failed for " + r.getGuestName());
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v11.0");

        BookingQueue queue = new BookingQueue();
        RoomInventory inventory = new RoomInventory();

        // Add requests (more than available rooms)
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Single Room"));
        queue.addRequest(new Reservation("Charlie", "Single Room"));
        queue.addRequest(new Reservation("David", "Single Room"));

        // Create multiple threads
        BookingProcessor t1 = new BookingProcessor(queue, inventory);
        BookingProcessor t2 = new BookingProcessor(queue, inventory);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        // Start threads
        t1.start();
        t2.start();
    }
}
