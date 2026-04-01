import java.util.*;

/**
 * Book My Stay App - Use Case 7
 * Add-On Service Selection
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

    String getGuestName() {
        return guestName;
    }

    String getRoomType() {
        return roomType;
    }
}

// Add-On Service class
class AddOnService {
    private String serviceName;
    private double cost;

    AddOnService(String serviceName, double cost) {
        this.serviceName = serviceName;
        this.cost = cost;
    }

    double getCost() {
        return cost;
    }

    String getServiceName() {
        return serviceName;
    }
}

// Add-On Service Manager
class AddOnServiceManager {

    // Map<ReservationID, List of Services>
    private HashMap<String, List<AddOnService>> serviceMap = new HashMap<>();

    // Add service to reservation
    void addService(String reservationId, AddOnService service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);
    }

    // Calculate total cost
    double calculateTotalCost(String reservationId) {
        double total = 0;

        List<AddOnService> services = serviceMap.get(reservationId);
        if (services != null) {
            for (AddOnService s : services) {
                total += s.getCost();
            }
        }
        return total;
    }

    // Display services
    void displayServices(String reservationId) {
        List<AddOnService> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services selected.");
            return;
        }

        System.out.println("Selected Add-On Services:");
        for (AddOnService s : services) {
            System.out.println("- " + s.getServiceName() + " (₹" + s.getCost() + ")");
        }
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v7.0");

        // Simulated confirmed reservation
        Reservation r1 = new Reservation("RES-101", "Alice", "Single Room");

        // Add-On Manager
        AddOnServiceManager manager = new AddOnServiceManager();

        // Guest selects services
        manager.addService(r1.getReservationId(), new AddOnService("Breakfast", 200));
        manager.addService(r1.getReservationId(), new AddOnService("Airport Pickup", 500));
        manager.addService(r1.getReservationId(), new AddOnService("Extra Bed", 300));

        // Display services
        System.out.println("\nGuest: " + r1.getGuestName());
        System.out.println("Reservation ID: " + r1.getReservationId());

        manager.displayServices(r1.getReservationId());

        // Total cost
        double totalCost = manager.calculateTotalCost(r1.getReservationId());
        System.out.println("Total Add-On Cost: ₹" + totalCost);
    }
}