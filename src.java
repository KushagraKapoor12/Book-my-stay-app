import java.io.*;
import java.util.*;

/* Reservation object */
class Reservation implements Serializable {

    private static final long serialVersionUID = 1L;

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
        System.out.println(reservationId + " | " + guestName + " | " + roomType);
    }
}

/* Inventory state */
class RoomInventory implements Serializable {

    private static final long serialVersionUID = 1L;

    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 3);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}

/* System state container */
class SystemState implements Serializable {

    private static final long serialVersionUID = 1L;

    private RoomInventory inventory;
    private List<Reservation> reservations;

    public SystemState(RoomInventory inventory, List<Reservation> reservations) {
        this.inventory = inventory;
        this.reservations = reservations;
    }

    public RoomInventory getInventory() {
        return inventory;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}

/* Persistence service */
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    public void saveState(SystemState state) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(state);
            System.out.println("System state saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving system state: " + e.getMessage());
        }
    }

    public SystemState loadState() {

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("System state restored from file.");
            return (SystemState) in.readObject();

        } catch (Exception e) {

            System.out.println("No previous state found. Starting fresh.");
            return null;
        }
    }
}

/* Main application */
public class PersistenceApp {

    public static void main(String[] args) {

        PersistenceService persistenceService = new PersistenceService();

        SystemState restoredState = persistenceService.loadState();

        RoomInventory inventory;
        List<Reservation> reservations;

        if (restoredState != null) {

            inventory = restoredState.getInventory();
            reservations = restoredState.getReservations();

        } else {

            inventory = new RoomInventory();
            reservations = new ArrayList<>();

            reservations.add(new Reservation("RES201", "Alice", "Single"));
            reservations.add(new Reservation("RES202", "Bob", "Double"));
        }

        inventory.displayInventory();

        System.out.println("\nBooking History:");
        for (Reservation r : reservations) {
            r.displayReservation();
        }

        SystemState state = new SystemState(inventory, reservations);

        persistenceService.saveState(state);
    }
}