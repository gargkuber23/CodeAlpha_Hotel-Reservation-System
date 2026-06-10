import java.util.*;
import java.io.*;
class Room {
    int roomNo;
    String category;
    boolean booked;
    Room(int roomNo, String category) {
        this.roomNo = roomNo;
        this.category = category;
        this.booked = false;
    }
}
public class Task4 {
    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
        rooms.add(new Room(302, "Suite"));
    }
    public static void viewRooms() {
        System.out.println("\n===== AVAILABLE ROOMS =====");
        for (Room r : rooms) {
            if (!r.booked) {
                System.out.println("Room No: " + r.roomNo +
                        " | Category: " + r.category);
            }
        }
    }
    public static void bookRoom() {
        System.out.print("Enter Customer Name: ");
        String name = sc.next();
        viewRooms();
        System.out.print("Enter Room Number to Book: ");
        int roomNo = sc.nextInt();
        for (Room r : rooms) {
            if (r.roomNo == roomNo && !r.booked) {
                r.booked = true;
                double amount = 0;
                if (r.category.equals("Standard"))
                    amount = 2000;
                else if (r.category.equals("Deluxe"))
                    amount = 4000;
                else
                    amount = 6000;
                System.out.println("Payment Amount: ₹" + amount);
                System.out.println("Payment Successful!");
                try {
                    FileWriter fw = new FileWriter("bookings.txt", true);
                    fw.write("Customer: " + name +
                            ", Room: " + roomNo +
                            ", Category: " + r.category +
                            ", Amount: ₹" + amount + "\n");
                    fw.close();
                } catch (Exception e) {
                    System.out.println("File Error!");
                }
                System.out.println("Room Booked Successfully!");
                return;
            }
        }
        System.out.println("Room Not Available!");
    }
    public static void cancelBooking() {
        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();
        for (Room r : rooms) {
            if (r.roomNo == roomNo && r.booked) {

                r.booked = false;

                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Booking Not Found!");
    }
    public static void viewBookings() {
        System.out.println("\n===== BOOKING DETAILS =====");
        try {
            BufferedReader br =
                    new BufferedReader(new FileReader("bookings.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No Bookings Found!");
        }
    }
    public static void main(String[] args) {
        initializeRooms();
        int choice;
        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
    }
}