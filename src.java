import java.util.LinkedList;
import java.util.Queue;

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

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " requested " + roomType);
    }
}

class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    // Add booking request to queue
    public void addRequest(Reservation reservation) {
        bookingQueue.add(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // Display all queued requests
    public void displayQueue() {

        System.out.println("\nCurrent Booking Queue:");

        for (Reservation reservation : bookingQueue) {
            reservation.displayReservation();
        }
    }
}

public class BookingQueueApp {

    public static void main(String[] args) {

        System.out.println("Book My Stay - Booking Request Queue\n");

        BookingRequestQueue queue = new BookingRequestQueue();

        Reservation r1 = new Reservation("Alice", "Single Room");
        Reservation r2 = new Reservation("Bob", "Double Room");
        Reservation r3 = new Reservation("Charlie", "Suite Room");

        // Guest submits booking requests
        queue.addRequest(r1);
        queue.addRequest(r2);
        queue.addRequest(r3);

        // Show queue order (FIFO)
        queue.displayQueue();
    }
}