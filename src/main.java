import java.io.*;
import java.util.*;

/**
 * Book My Stay App - Use Case 12
 * Data Persistence & System Recovery
 */

// Reservation (Serializable)
class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String guestName;
    private String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String toString() {
        return guestName + " booked " + roomType;
    }
}

// System State (Serializable)
class SystemState implements Serializable {
    private static final long serialVersionUID = 1L;

    Map<String, Integer> inventory;
    List<Reservation> bookings;

    SystemState(Map<String, Integer> inventory, List<Reservation> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "hotel_data.ser";

    // SAVE DATA
    public static void save(SystemState state) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(state);
            System.out.println("✅ Data saved successfully!");

        } catch (IOException e) {
            System.out.println("❌ Error saving data: " + e.getMessage());
        }
    }

    // LOAD DATA
    public static SystemState load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("✅ Data loaded successfully!");
            return (SystemState) ois.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("⚠ No previous data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("❌ Error loading data: " + e.getMessage());
        }

        return null;
    }
}

// Main Class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v12.0");

        Map<String, Integer> inventory;
        List<Reservation> bookings;

        // STEP 1: LOAD PREVIOUS STATE
        SystemState state = PersistenceService.load();

        if (state != null) {
            inventory = state.inventory;
            bookings = state.bookings;
            System.out.println("🔄 System state restored!");
        } else {
            // Fresh start
            inventory = new HashMap<>();
            inventory.put("Single Room", 2);

            bookings = new ArrayList<>();
            System.out.println("🆕 New system initialized!");
        }

        // STEP 2: SIMULATE BOOKING
        Reservation r1 = new Reservation("Alice", "Single Room");

        int available = inventory.getOrDefault("Single Room", 0);

        if (available > 0) {
            inventory.put("Single Room", available - 1);
            bookings.add(r1);
            System.out.println("✔ Booking confirmed: " + r1);
        } else {
            System.out.println("❌ No rooms available!");
        }

        // STEP 3: DISPLAY CURRENT STATE
        System.out.println("\n📊 Current Inventory: " + inventory);
        System.out.println("📚 Booking History: " + bookings);

        // STEP 4: SAVE STATE BEFORE EXIT
        PersistenceService.save(new SystemState(inventory, bookings));
    }
}