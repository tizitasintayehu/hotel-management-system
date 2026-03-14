import java.io.*;
import java.util.*;

public class HotelManagementSystem {
    private static final String ROOM_FILE = "rooms.txt";
    private static final String GUEST_FILE = "guests.txt";
    private static final String ROOM_RES_FILE = "room_reservations.txt";
    private static final String SERVICE_RES_FILE = "service_reservations.txt";

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        if (!authenticate()) return;

        while (true) {
            System.out.println("\n===== Hotel Management System Menu =====");
            System.out.println("1. Add Guest");
            System.out.println("2. View Guests");
            System.out.println("3. Add Room");
            System.out.println("4. View Rooms");
            System.out.println("5. Reserve Room");
            System.out.println("6. Reserve Service");
            System.out.println("7. Generate Bill");
            System.out.println("8. Exit");
            System.out.print("Select an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addGuest(); break;
                case "2": viewGuests(); break;
                case "3": addRoom(); break;
                case "4": viewRooms(); break;
                case "5": reserveRoom(); break;
                case "6": reserveService(); break;
                case "7": generateBill(); break;
                case "8": System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }
    private static boolean authenticate() {
        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        if (user.equals("admin") && pass.equals("1234")) {
            return true;
        } else {
            System.out.println("Authentication failed.");
            return false;
        }
    }

    private static void addGuest() {
        System.out.print("Enter Guest ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Guest Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        try (PrintWriter out = new PrintWriter(new FileWriter(GUEST_FILE, true))) {
            out.println(id + "," + name + "," + phone);
            System.out.println("Guest added successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    private static void viewGuests() {
        System.out.println("----- Guest List -----");
        try (Scanner fileReader = new Scanner(new File(GUEST_FILE))) {
            while (fileReader.hasNextLine()) {
                String[] parts = fileReader.nextLine().split(",");
                Guest guest = new Guest(parts[0], parts[1], parts[2]);
                guest.displayGuest();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Guest file not found.");
        }
    }

    private static void addRoom() {
        System.out.print("Enter Room Number: ");
        String roomNo = scanner.nextLine();
        System.out.print("Enter Room Status (premium/normal): ");
        String status = scanner.nextLine().toLowerCase();

        try (PrintWriter out = new PrintWriter(new FileWriter(ROOM_FILE, true))) {
            out.println(roomNo + "," + status + ",true");
            System.out.println("Room added successfully.");
        } catch (IOException e) {
            System.out.println("Error writing room.");
        }
    }

    private static void viewRooms() {
        System.out.println("----- Room List -----");
        try (Scanner fileReader = new Scanner(new File(ROOM_FILE))) {
            while (fileReader.hasNextLine()) {
                String[] parts = fileReader.nextLine().split(",");
                Room room = new Room(parts[0], parts[1], Boolean.parseBoolean(parts[2]));
                room.displayRoom();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Room file not found.");
        }
    }

    private static void reserveRoom() {
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine();
        System.out.print("Enter Room Status to Reserve (premium/normal): ");
        String status = scanner.nextLine().toLowerCase();

        List<String> updatedRooms = new ArrayList<>();
        String reservedRoom = null;

        try (Scanner fileReader = new Scanner(new File(ROOM_FILE))) {
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");

                if (parts[1].equalsIgnoreCase(status) && Boolean.parseBoolean(parts[2]) && reservedRoom == null) {
                    reservedRoom = parts[0];
                    updatedRooms.add(parts[0] + "," + parts[1] + ",false");
                } else {
                    updatedRooms.add(line);
                }
            }

            if (reservedRoom != null) {
                try (PrintWriter out = new PrintWriter(new FileWriter(ROOM_FILE))) {
                    for (String room : updatedRooms) out.println(room);
                }
                try (PrintWriter out = new PrintWriter(new FileWriter(ROOM_RES_FILE, true))) {
                    out.println(guestId + "," + status + "," + reservedRoom);
                    System.out.println("Room " + reservedRoom + " reserved for Guest ID: " + guestId);
                }
            } else {
                System.out.println("No available " + status + " rooms.");
            }

        } catch (IOException e) {
            System.out.println("Error reading or writing room file.");
        }
    }

    private static void reserveService() {
        System.out.print("Enter Guest ID: ");
        String guestId = scanner.nextLine();
        System.out.print("Enter Service Status (premium/normal): ");
        String status = scanner.nextLine().toLowerCase();

        try (PrintWriter out = new PrintWriter(new FileWriter(SERVICE_RES_FILE, true))) {
            out.println(guestId + "," + status);
            System.out.println("Service reservation recorded.");
        } catch (IOException e) {
            System.out.println("Error writing service reservation.");
        }
    }

    private static void generateBill() {
        System.out.print("Enter Guest ID to generate bill: ");
        String guestId = scanner.nextLine();

        List<Reservation> reservations = new ArrayList<>();

        try (Scanner rScan = new Scanner(new File(ROOM_RES_FILE))) {
            while (rScan.hasNextLine()) {
                String[] parts = rScan.nextLine().split(",");
                if (parts[0].equals(guestId)) {
                    reservations.add(new RoomReservation(parts[0], parts[1], parts[2]));
                }
            }
        } catch (FileNotFoundException ignored) {}

        try (Scanner sScan = new Scanner(new File(SERVICE_RES_FILE))) {
            while (sScan.hasNextLine()) {
                String[] parts = sScan.nextLine().split(",");
                if (parts[0].equals(guestId)) {
                    reservations.add(new ServiceReservation(parts[0], parts[1]));
                }
            }
        } catch (FileNotFoundException ignored) {}

        if (reservations.isEmpty()) {
            System.out.println("No reservations found for Guest ID: " + guestId);
        } else {
            Bill bill = new Bill(guestId, reservations);
            bill.generateBill();
        }
    }
}
