import java.util.*;

/**
 * Book My Stay App - Use Case 9
 * Error Handling & Validation
 */

// Custom Exception
class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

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

// Inventory class
class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0); // no availability
    }

    boolean isValidRoomType(String type) {
        return inventory.containsKey(type);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void decreaseAvailability(String type) throws InvalidBookingException {
        int count = getAvailability(type);

        if (count <= 0) {
            throw new InvalidBookingException("No rooms available for " + type);
        }

        inventory.put(type, count - 1);
    }
}

// Validator class
class BookingValidator {

    static void validate(Reservation r, RoomInventory inventory)
            throws InvalidBookingException {

        // Check null or empty name
        if (r.getGuestName() == null || r.getGuestName().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty");
        }

        // Check valid room type
        if (!inventory.isValidRoomType(r.getRoomType())) {
            throw new InvalidBookingException("Invalid room type: " + r.getRoomType());
        }

        // Check availability
        if (inventory.getAvailability(r.getRoomType()) <= 0) {
            throw new InvalidBookingException("Room not available: " + r.getRoomType());
        }
    }
}

// Booking Service
class BookingService {

    private RoomInventory inventory;

    BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    void confirmBooking(Reservation r) {
        try {
            // Validate first (Fail-Fast)
            BookingValidator.validate(r, inventory);

            // If valid → allocate
            inventory.decreaseAvailability(r.getRoomType());

            System.out.println("Booking Confirmed for " + r.getGuestName() +
                    " (" + r.getRoomType() + ")");

        } catch (InvalidBookingException e) {
            // Graceful error handling
            System.out.println("Booking Failed: " + e.getMessage());
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v9.0");

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        // Test cases
        Reservation r1 = new Reservation("Alice", "Single Room");   // valid
        Reservation r2 = new Reservation("", "Double Room");        // invalid name
        Reservation r3 = new Reservation("Bob", "Luxury Room");     // invalid type
        Reservation r4 = new Reservation("Charlie", "Suite Room");  // no availability

        service.confirmBooking(r1);
        service.confirmBooking(r2);
        service.confirmBooking(r3);
        service.confirmBooking(r4);
    }
}