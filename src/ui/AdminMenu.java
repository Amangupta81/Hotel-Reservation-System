package ui;

import api.AdminResource;
import model.Customer;
import model.IRoom;
import model.Room;
import model.FreeRoom;
import model.RoomType;

import java.util.Collections;
import java.util.Scanner;
import java.util.Collection;

/**
 * CLI component for Admin tasks.
 */
public class AdminMenu {
    private static final AdminResource adminResource = AdminResource.getInstance();

    public static void start(Scanner scanner) {
        boolean keepRunning = true;

        while (keepRunning) {
            try {
                System.out.println("\n-----------------------------------------");
                System.out.println("             ADMIN MENU                  ");
                System.out.println("-----------------------------------------");
                System.out.println("1. See all Customers");
                System.out.println("2. See all Rooms");
                System.out.println("3. See all Reservations");
                System.out.println("4. Add a Room");
                System.out.println("5. Back to Main Menu");
                System.out.println("-----------------------------------------");
                System.out.print("Please select a number: ");

                String input = scanner.nextLine();
                int selection = Integer.parseInt(input);

                switch (selection) {
                    case 1:
                        displayAllCustomers();
                        break;
                    case 2:
                        displayAllRooms();
                        break;
                    case 3:
                        adminResource.displayAllReservations();
                        break;
                    case 4:
                        addARoom(scanner);
                        break;
                    case 5:
                        keepRunning = false;
                        break;
                    default:
                        System.out.println("Please enter a valid number between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred in the Admin Menu: " + e.getMessage());
            }
        }
    }

    private static void displayAllCustomers() {
        Collection<Customer> customers = adminResource.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers are currently in the system.");
        } else {
            for (Customer customer : customers) {
                System.out.println(customer);
            }
        }
    }

    private static void displayAllRooms() {
        Collection<IRoom> rooms = adminResource.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms are currently in the system.");
        } else {
            for (IRoom room : rooms) {
                System.out.println(room);
            }
        }
    }

    private static void addARoom(Scanner scanner) {
        boolean loopRooms = true;
        while (loopRooms) {
            try {
                System.out.print("Enter room number: ");
                String roomNumber = scanner.nextLine().trim();

                if (roomNumber.isEmpty()) {
                    System.out.println("Room number cannot be empty.");
                    continue;
                }

                if (adminResource.getARoom(roomNumber) != null) {
                    System.out.println("Room already exists!");
                    continue;
                }

                System.out.print("Enter price per night: ");
                double roomPrice = Double.parseDouble(scanner.nextLine());
                if (roomPrice < 0) {
                    System.out.println("Price cannot be negative.");
                    continue;
                }

                System.out.print("Enter room type (1 for single, 2 for double): ");
                String typeInput = scanner.nextLine();
                RoomType roomType = null;
                if ("1".equals(typeInput)) {
                    roomType = RoomType.SINGLE;
                } else if ("2".equals(typeInput)) {
                    roomType = RoomType.DOUBLE;
                } else {
                    System.out.println("Invalid room type. Must be 1 or 2.");
                    continue;
                }

                IRoom room;
                if (roomPrice == 0.0) {
                    room = new FreeRoom(roomNumber, roomType);
                } else {
                    room = new Room(roomNumber, roomPrice, roomType);
                }

                adminResource.addRoom(Collections.singletonList(room));
                System.out.println("Room successfully added!");

                boolean promptAgain = true;
                while (promptAgain) {
                    System.out.print("Would you like to add another room? (Y/N): ");
                    String addAnother = scanner.nextLine().trim().toUpperCase();
                    if ("N".equals(addAnother) || "NO".equals(addAnother)) {
                        loopRooms = false;
                        promptAgain = false;
                    } else if ("Y".equals(addAnother) || "YES".equals(addAnother)) {
                        promptAgain = false;
                    } else {
                        System.out.println("Please enter Y (Yes) or N (No).");
                    }
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter valid numeric values for price.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
