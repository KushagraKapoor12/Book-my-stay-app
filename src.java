import java.util.*;

/* Reservation object */
class Reservation {

    private String reservationId;
    private String guestName;
    private String roomType;
    private String roomId;

    public Reservation(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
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

    public String getRoomId() {
        return roomId;
    }
}

/* Inventory management */
class RoomInventory {

    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public void increaseAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) + 1);
    }

    public void decreaseAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " Available: " + inventory.get(type));
        }
    }
}

/* Booking history */
class BookingHistory {

    private Map<String, Reservation> history = new HashMap<>();

    public void addReservation(Reservation reservation) {
        history.put(reservation.getReservationId(), reservation);
    }

    public Reservation getReservation(String reservationId) {
        return history.get(reservationId);
    }

    public void removeReservation(String reservationId) {
        history.remove(reservationId);
    }
}

/* Cancellation service */
class CancellationService {

    private RoomInventory inventory;
    private BookingHistory history;

    // stack for rollback tracking
    private Stack<String> releasedRoomIds = new Stack<>();

    public CancellationService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
    }

    public void cancelReservation(String reservationId) {

        Reservation reservation = history.getReservation(reservationId);

        if (reservation == null) {
            System.out.println("Cancellation failed: Reservation not found.");
            return;
        }

        // push released room ID
        releasedRoomIds.push(reservation.getRoomId());

        // restore inventory
        inventory.increaseAvailability(reservation.getRoomType());

        // remove reservation from history
        history.removeReservation(reservationId);

        System.out.println("Reservation cancelled successfully.");
        System.out.println("Released Room ID: " + reservation.getRoomId());
    }

    public void displayRollbackStack() {
        System.out.println("\nRollback Stack (Released Room IDs): " + releasedRoomIds);
    }
}

/* Main application */
public class BookingCancellationApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();

        Reservation r1 = new Reservation("RES101", "Alice", "Single", "S101");
        Reservation r2 = new Reservation("RES102", "Bob", "Double", "D201");

        history.addReservation(r1);
        history.addReservation(r2);

        inventory.decreaseAvailability("Single");
        inventory.decreaseAvailability("Double");

        CancellationService cancellationService = new CancellationService(inventory, history);

        cancellationService.cancelReservation("RES101");

        inventory.displayInventory();

        cancellationService.displayRollbackStack();
    }
}