import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Reservation> reservations = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Initialize some rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        int choice;
        do {
            System.out.println("\n=== Hotel Reservation System ===");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewReservations();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }

    private static void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room r : rooms) {
            if (!r.isBooked()) {
                System.out.println("Room " + r.getRoomNumber() + " (" + r.getCategory() + ")");
            }
        }
    }

    private static void bookRoom() {
        sc.nextLine(); // consume newline
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        viewAvailableRooms();
        System.out.print("Enter room number to book: ");
        int roomNumber = sc.nextInt();

        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && !r.isBooked()) {
                r.setBooked(true);
                reservations.add(new Reservation(name, roomNumber, r.getCategory()));
                System.out.println("✅ Booking successful for " + name + " in Room " + roomNumber);
                return;
            }
        }
        System.out.println("❌ Room not available or invalid number!");
    }

    private static void cancelReservation() {
        sc.nextLine(); // consume newline
        System.out.print("Enter your name to cancel reservation: ");
        String name = sc.nextLine();

        for (Reservation res : reservations) {
            if (res.getCustomerName().equalsIgnoreCase(name)) {
                reservations.remove(res);
                // free the room
                for (Room r : rooms) {
                    if (r.getRoomNumber() == res.getRoomNumber()) {
                        r.setBooked(false);
                        break;
                    }
                }
                System.out.println("✅ Reservation cancelled for " + name);
                return;
            }
        }
        System.out.println("❌ No reservation found for " + name);
    }

    private static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found!");
            return;
        }
        System.out.println("\n--- Current Reservations ---");
        for (Reservation res : reservations) {
            System.out.println(res.getCustomerName() + " -> Room " + res.getRoomNumber() + " (" + res.getCategory() + ")");
        }
    }
}
