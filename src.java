import java.util.*;

/* Reservation represents a guest booking request */
class Reservation {

    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

/* BookingRequestQueue stores booking requests using FIFO */
class BookingRequestQueue {

    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation reservation) {
        queue.add(reservation);
    }

    public Reservation getNextRequest() {
        return queue.poll();
    }

    public boolean hasRequests() {
        return !queue.isEmpty();
    }
}

/* RoomInventory manages room availability */
class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 3);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decreaseAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }
}

/* BookingService processes requests and allocates rooms */
class BookingService {

    private RoomInventory inventory;

    // Map room type -> allocated room IDs
    private HashMap<String, Set<String>> allocatedRooms = new HashMap<>();

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void processReservation(Reservation reservation) {

        String roomType = reservation.getRoomType();

        if (inventory.getAvailability(roomType) <= 0) {
            System.out.println("No rooms available for " + roomType);
            return;
        }

        String roomId = generateRoomId(roomType);

        allocatedRooms.putIfAbsent(roomType, new HashSet<>());

        Set<String> assignedRooms = allocatedRooms.get(roomType);

        if (assignedRooms.contains(roomId)) {
            System.out.println("Room ID already allocated.");
            return;
        }

        assignedRooms.add(roomId);

        inventory.decreaseAvailability(roomType);

        System.out.println("Reservation confirmed for "
                + reservation.getGuestName()
                + " | Room Type: " + roomType
                + " | Room ID: " + roomId);
    }

    private String generateRoomId(String roomType) {
        return roomType.substring(0, 1).toUpperCase() + UUID.randomUUID().toString().substring(0, 5);
    }
}

/* Main application */
public class RoomAllocationApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        BookingService bookingService = new BookingService(inventory);

        queue.addRequest(new Reservation("Alice", "Single"));
        queue.addRequest(new Reservation("Bob", "Double"));
        queue.addRequest(new Reservation("Charlie", "Suite"));
        queue.addRequest(new Reservation("David", "Single"));

        while (queue.hasRequests()) {
            Reservation reservation = queue.getNextRequest();
            bookingService.processReservation(reservation);
        }
    }
}