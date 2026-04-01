import java.util.*;

/**
 * Book My Stay App - Use Case 6
 * Reservation Confirmation & Room Allocation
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

// Booking Queue (FIFO)
class BookingQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    void addRequest(Reservation r) {
        queue.offer(r);
    }

    Reservation getNextRequest() {
        return queue.poll(); // FIFO
    }

    boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Inventory Service
class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void decreaseAvailability(String type) {
        inventory.put(type, inventory.get(type) - 1);
    }
}

// Booking Service (Allocation Logic)
class BookingService {

    private RoomInventory inventory;

    // Track allocated room IDs
    private Set<String> allocatedRoomIds = new HashSet<>();

    // Map room type → assigned room IDs
    private HashMap<String, Set<String>> allocationMap = new HashMap<>();

    BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    void processBooking(Reservation r) {

        String type = r.getRoomType();

        if (inventory.getAvailability(type) > 0) {

            // Generate unique room ID
            String roomId = type.substring(0, 2).toUpperCase() + "-" + UUID.randomUUID().toString().substring(0, 5);

            // Ensure uniqueness (extra safety)
            while (allocatedRoomIds.contains(roomId)) {
                roomId = type.substring(0, 2).toUpperCase() + "-" + UUID.randomUUID().toString().substring(0, 5);
            }

            // Add to allocated set
            allocatedRoomIds.add(roomId);

            // Map room type to IDs
            allocationMap.putIfAbsent(type, new HashSet<>());
            allocationMap.get(type).add(roomId);

            // Decrease inventory
            inventory.decreaseAvailability(type);

            System.out.println("Booking Confirmed!");
            System.out.println("Guest: " + r.getGuestName());
            System.out.println("Room Type: " + type);
            System.out.println("Allocated Room ID: " + roomId);
            System.out.println("--------------------------------");

        } else {
            System.out.println("Booking Failed for " + r.getGuestName() + " (No rooms available)");
            System.out.println("--------------------------------");
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v6.0");

        // Initialize
        BookingQueue queue = new BookingQueue();
        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Add booking requests
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Single Room"));
        queue.addRequest(new Reservation("Charlie", "Single Room")); // should fail
        queue.addRequest(new Reservation("David", "Suite Room"));

        // Process queue (FIFO)
        while (!queue.isEmpty()) {
            Reservation r = queue.getNextRequest();
            service.processBooking(r);
        }
    }
}