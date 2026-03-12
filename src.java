import java.util.*;

/* Represents a confirmed reservation */
class Reservation {

    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void displayReservation() {
        System.out.println("Reservation ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room Type: " + roomType);
    }
}

/* Stores confirmed reservations in chronological order */
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    public void addReservation(Reservation reservation) {
        history.add(reservation);
    }

    public List<Reservation> getAllReservations() {
        return history;
    }
}

/* Generates reports from booking history */
class BookingReportService {

    public void generateReport(List<Reservation> reservations) {

        System.out.println("\nBooking History Report\n");

        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation reservation : reservations) {
            reservation.displayReservation();
        }

        System.out.println("\nTotal Bookings: " + reservations.size());
    }
}

/* Main Application */
public class BookingHistoryApp {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();
        BookingReportService reportService = new BookingReportService();

        Reservation r1 = new Reservation("RES101", "Alice", "Single");
        Reservation r2 = new Reservation("RES102", "Bob", "Double");
        Reservation r3 = new Reservation("RES103", "Charlie", "Suite");

        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        reportService.generateReport(history.getAllReservations());
    }
}