import java.util.*;

/* Reservation object */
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

/* Shared inventory */
class RoomInventory {

    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 2);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    /* synchronized critical section */
    public synchronized boolean allocateRoom(String roomType, String guestName) {

        int available = inventory.getOrDefault(roomType, 0);

        if (available <= 0) {
            System.out.println("No rooms available for " + guestName + " (" + roomType + ")");
            return false;
        }

        inventory.put(roomType, available - 1);

        System.out.println("Room allocated to " + guestName + " | Type: " + roomType +
                " | Remaining: " + inventory.get(roomType));

        return true;
    }
}

/* Shared booking queue */
class BookingQueue {

    private Queue<Reservation> queue = new LinkedList<>();

    public synchronized void addRequest(Reservation reservation) {
        queue.add(reservation);
    }

    public synchronized Reservation getRequest() {
        return queue.poll();
    }
}

/* Booking processor thread */
class BookingProcessor extends Thread {

    private BookingQueue queue;
    private RoomInventory inventory;

    public BookingProcessor(BookingQueue queue, RoomInventory inventory) {
        this.queue = queue;
        this.inventory = inventory;
    }

    public void run() {

        while (true) {

            Reservation reservation;

            synchronized (queue) {
                reservation = queue.getRequest();
            }

            if (reservation == null) {
                break;
            }

            inventory.allocateRoom(reservation.getRoomType(), reservation.getGuestName());
        }
    }
}

/* Main application */
public class ConcurrentBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingQueue queue = new BookingQueue();

        queue.addRequest(new Reservation("Alice", "Single"));
        queue.addRequest(new Reservation("Bob", "Single"));
        queue.addRequest(new Reservation("Charlie", "Single"));
        queue.addRequest(new Reservation("David", "Double"));
        queue.addRequest(new Reservation("Emma", "Suite"));

        BookingProcessor t1 = new BookingProcessor(queue, inventory);
        BookingProcessor t2 = new BookingProcessor(queue, inventory);

        t1.start();
        t2.start();
    }
}