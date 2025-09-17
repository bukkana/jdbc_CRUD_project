import java.util.*;

class Room {
    private int roomNumber;
    private String category; // Single, Double, Suite
    private boolean isBooked;
    private String bookedBy;

    public Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
        this.bookedBy = null;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public String getBookedBy() {
        return bookedBy;
    }

    public void bookRoom(String customerName) {
        if (!isBooked) {
            isBooked = true;
            bookedBy = customerName;
            System.out.println("✅ Room " + roomNumber + " booked successfully for " + customerName);
        } else {
            System.out.println("❌ Room " + roomNumber + " is already booked!");
        }
    }

    public void cancelBooking() {
        if (isBooked) {
            System.out.println("✅ Booking for Room " + roomNumber + " (by " + bookedBy + ") is cancelled.");
            isBooked = false;
            bookedBy = null;
        } else {
            System.out.println("❌ Room " + roomNumber + " is not booked.");
        }
    }

    @Override
    public String toString() {
        return "Room{" +
                "Number=" + roomNumber +
                ", Category='" + category + '\'' +
                ", Status=" + (isBooked ? "Booked by " + bookedBy : "Available") +
                '}';
    }
}

class Hotel {
    private List<Room> rooms = new ArrayList<>();

    public Hotel() {
        // Initialize rooms
        for (int i = 1; i <= 5; i++) rooms.add(new Room(i, "Single"));
        for (int i = 6; i <= 10; i++) rooms.add(new Room(i, "Double"));
        for (int i = 11; i <= 15; i++) rooms.add(new Room(i, "Suite"));
    }

    public void showAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println(room);
            }
        }
    }

    public void bookRoom(int roomNumber, String customerName) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                room.bookRoom(customerName);
                return;
            }
        }
        System.out.println("❌ Room number " + roomNumber + " not found.");
    }

    public void cancelBooking(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                room.cancelBooking();
                return;
            }
        }
        System.out.println("❌ Room number " + roomNumber + " not found.");
    }

    public void showAllRooms() {
        System.out.println("\n--- All Rooms ---");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {
            System.out.println("\n==== Hotel Reservation System ====");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show All Rooms");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;
                case 2:
                    System.out.print("Enter Room Number to Book: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();
                    hotel.bookRoom(roomNumber, customerName);
                    break;
                case 3:
                    System.out.print("Enter Room Number to Cancel: ");
                    int cancelRoom = sc.nextInt();
                    hotel.cancelBooking(cancelRoom);
                    break;
                case 4:
                    hotel.showAllRooms();
                    break;
                case 5:
                    System.out.println("Thank you! Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again!");
            }
        }
    }
}
