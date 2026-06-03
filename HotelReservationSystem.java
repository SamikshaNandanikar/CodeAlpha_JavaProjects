import java.util.*;

class Room {
    int roomNumber;
    String category;
    boolean booked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.booked = false;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();

    public static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    public static void displayRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {
            if (!room.booked) {
                System.out.println(
                        room.roomNumber + " - " + room.category);
            }
        }
    }

    public static void bookRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && !room.booked) {
                room.booked = true;
                System.out.println("Room booked successfully.");
                return;
            }
        }
        System.out.println("Room not available.");
    }

    public static void cancelBooking(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && room.booked) {
                room.booked = false;
                System.out.println("Booking cancelled.");
                return;
            }
        }
        System.out.println("No booking found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initializeRooms();

        while (true) {
            System.out.println("\n1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayRooms();
                    break;

                case 2:
                    System.out.print("Enter Room Number: ");
                    int bookRoom = sc.nextInt();
                    bookRoom(bookRoom);
                    break;

                case 3:
                    System.out.print("Enter Room Number: ");
                    int cancelRoom = sc.nextInt();
                    cancelBooking(cancelRoom);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}