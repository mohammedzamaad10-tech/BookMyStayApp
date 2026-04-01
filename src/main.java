import java.util.HashMap;
import java.util.Map;

/**
 * Book My Stay App - Use Case 4
 * Room Search & Availability Check
 */

// Abstract Room class
abstract class Room {
    String type;
    double price;

    Room(String type, double price) {
        this.type = type;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Room Type: " + type + ", Price: " + price);
    }
}

// Concrete Rooms
class SingleRoom extends Room {
    SingleRoom() {
        super("Single Room", 1000);
    }
}

class DoubleRoom extends Room {
    DoubleRoom() {
        super("Double Room", 2000);
    }
}

class SuiteRoom extends Room {
    SuiteRoom() {
        super("Suite Room", 5000);
    }
}

// Inventory Class
class RoomInventory {
    private HashMap<String, Integer> inventory;

    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 0); // unavailable
        inventory.put("Suite Room", 2);
    }

    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    Map<String, Integer> getAllRooms() {
        return inventory;
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v4.0");

        // Room objects
        Room single = new SingleRoom();
        Room dbl = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Inventory
        RoomInventory inventory = new RoomInventory();

        System.out.println("\nAvailable Rooms:");

        // Search (read-only)
        for (Map.Entry<String, Integer> entry : inventory.getAllRooms().entrySet()) {
            if (entry.getValue() > 0) {
                if (entry.getKey().equals("Single Room")) {
                    single.displayDetails();
                } else if (entry.getKey().equals("Double Room")) {
                    dbl.displayDetails();
                } else if (entry.getKey().equals("Suite Room")) {
                    suite.displayDetails();
                }
                System.out.println("Available: " + entry.getValue());
                System.out.println();
            }
        }
    }
}