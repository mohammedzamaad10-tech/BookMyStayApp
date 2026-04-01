import java.util.HashMap;
import java.util.Map;

/**
 * Book My Stay App - Use Case 3
 * Centralized Room Inventory Management
 *
 * @author Student
 * @version 3.1
 */

// Inventory Class
class RoomInventory {

    private HashMap<String, Integer> inventory;

    // Constructor to initialize inventory
    RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    // Get availability
    int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability
    void updateAvailability(String roomType, int count) {
        inventory.put(roomType, count);
    }

    // Display inventory
    void displayInventory() {
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " Available: " + entry.getValue());
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v3.1");

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Display inventory
        System.out.println("Current Room Availability:");
        inventory.displayInventory();

        // Update availability
        inventory.updateAvailability("Single Room", 4);

        System.out.println("\nUpdated Room Availability:");
        inventory.displayInventory();
    }
}