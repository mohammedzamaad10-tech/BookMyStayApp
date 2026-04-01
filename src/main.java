import java.util.*;

/**
 * Book My Stay App - Use Case 10
 * Booking Cancellation & Inventory Rollback
 */

// Reservation class
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    String getReservationId() {
        return reservationId;
    }

    String getRoomType() {
        return roomType;
    }

    String getGuestName() {
        return guestName;
    }
}

// Inventory Service
class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void decrease(String type) {
        inventory.put(type, getAvailability(type) - 1);
    }

    void increase(String type) {
        inventory.put(type, getAvailability(type) + 1);
    }
}

// Booking Service (Allocation)
class BookingService {
    private RoomInventory inventory;
    private Map<String, String> reservationRoomMap = new HashMap<>(); // reservationId → roomType
    private Stack<String> rollbackStack = new Stack<>(); // room IDs

    BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    // Confirm booking
    void confirmBooking(Reservation r) {

        if (inventory.getAvailability(r.getRoomType()) > 0) {

            String roomId = r.getRoomType().substring(0, 2).toUpperCase()
                    + "-" + UUID.randomUUID().toString().substring(0, 4);

            inventory.decrease(r.getRoomType());

            reservationRoomMap.put(r.getReservationId(), r.getRoomType());
            rollbackStack.push(roomId);

            System.out.println("Booking Confirmed: " + r.getGuestName()
                    + " → Room ID: " + roomId);

        } else {
            System.out.println("Booking Failed: No rooms available for "
                    + r.getRoomType());
        }
    }

    // Cancel booking (Rollback)
    void cancelBooking(String reservationId) {

        if (!reservationRoomMap.containsKey(reservationId)) {
            System.out.println("Cancellation Failed: Invalid Reservation ID");
            return;
        }

        String roomType = reservationRoomMap.get(reservationId);

        // Rollback using Stack (LIFO)
        if (!rollbackStack.isEmpty()) {
            String releasedRoomId = rollbackStack.pop();

            inventory.increase(roomType);
            reservationRoomMap.remove(reservationId);

            System.out.println("Booking Cancelled: " + reservationId);
            System.out.println("Released Room ID: " + releasedRoomId);
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v10.0");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Create reservations
        Reservation r1 = new Reservation("RES-101", "Alice", "Single Room");
        Reservation r2 = new Reservation("RES-102", "Bob", "Double Room");

        // Confirm bookings
        service.confirmBooking(r1);
        service.confirmBooking(r2);

        // Cancel booking
        service.cancelBooking("RES-101");

        // Invalid cancellation
        service.cancelBooking("RES-999");
    }
}