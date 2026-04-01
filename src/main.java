import java.util.*;

/**
 * Book My Stay App - Use Case 8
 * Booking History & Reporting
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

    void display() {
        System.out.println("ID: " + reservationId +
                ", Guest: " + guestName +
                ", Room: " + roomType);
    }
}

// Booking History (stores confirmed bookings)
class BookingHistory {
    private List<Reservation> history = new ArrayList<>();

    void addReservation(Reservation r) {
        history.add(r); // maintains order
    }

    List<Reservation> getAllReservations() {
        return history;
    }
}

// Report Service
class BookingReportService {

    // Display all bookings
    void showAllBookings(List<Reservation> list) {
        System.out.println("\n=== Booking History ===");
        for (Reservation r : list) {
            r.display();
        }
    }

    // Generate summary report
    void generateSummary(List<Reservation> list) {

        System.out.println("\n=== Booking Summary Report ===");

        Map<String, Integer> countMap = new HashMap<>();

        for (Reservation r : list) {
            String type = r.getRoomType();
            countMap.put(type, countMap.getOrDefault(type, 0) + 1);
        }

        for (String type : countMap.keySet()) {
            System.out.println(type + " Bookings: " + countMap.get(type));
        }

        System.out.println("Total Bookings: " + list.size());
    }
}

// Main Class
public class main {
    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");
        System.out.println("Hotel Booking System v8.0");

        BookingHistory history = new BookingHistory();
        BookingReportService report = new BookingReportService();

        // Simulated confirmed bookings
        Reservation r1 = new Reservation("RES-101", "Alice", "Single Room");
        Reservation r2 = new Reservation("RES-102", "Bob", "Double Room");
        Reservation r3 = new Reservation("RES-103", "Charlie", "Single Room");
        Reservation r4 = new Reservation("RES-104", "David", "Suite Room");

        // Add to history
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);
        history.addReservation(r4);

        // Display history
        report.showAllBookings(history.getAllReservations());

        // Generate report
        report.generateSummary(history.getAllReservations());
    }
}