package ui;
import api.HotelResource;
import model.IRoom;
import model.Reservation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;
public class MainMenu {
    private static final HotelResource hotelResource = HotelResource.getInstance();
    private static final String DEFAULT_DATE_FORMAT = "MM/dd/yyyy";
    public static void start() {
        Scanner scanner = new Scanner(System.in);
        boolean keepRunning = true;
        while (keepRunning) {
            try {
                System.out.println("\n=========================================");
                System.out.println("             MAIN MENU                   ");
                System.out.println("=========================================");
                System.out.println("1. Find and reserve a room");
                System.out.println("2. See my reservations");
                System.out.println("3. Create an account");
                System.out.println("4. Admin");
                System.out.println("5. Exit");
                System.out.println("=========================================");
                System.out.print("Please select a number: ");
                String input = scanner.nextLine();
                int selection = Integer.parseInt(input);
                switch (selection) {
                    case 1:
                        findAndReserveRoom(scanner);
                        break;
                    case 2:
                        seeMyReservations(scanner);
                        break;
                    case 3:
                        createAccount(scanner);
                        break;
                    case 4:
                        AdminMenu.start(scanner);
                        break;
                    case 5:
                        System.out.println("Exiting the application. Goodbye!");
                        keepRunning = false;
                        break;
                    default:
                        System.out.println("Please enter a valid number from 1 to 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
    private static void findAndReserveRoom(Scanner scanner) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(DEFAULT_DATE_FORMAT);
        dateFormat.setLenient(false);
        try {
            System.out.print("Enter Check-In Date (mm/dd/yyyy): ");
            Date checkIn = dateFormat.parse(scanner.nextLine());
            Date today = new Date();
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);
            if (checkIn.before(cal.getTime())) {
                System.out.println("Check-in date cannot be in the past.");
                return;
            }
            System.out.print("Enter Check-Out Date (mm/dd/yyyy): ");
            Date checkOut = dateFormat.parse(scanner.nextLine());
            if (!checkOut.after(checkIn)) {
                System.out.println("Check-out date must be after check-in date.");
                return;
            }
            Collection<IRoom> availableRooms = hotelResource.findARoom(checkIn, checkOut);
            if (availableRooms.isEmpty()) {
                System.out.println("\nNo rooms found for the requested dates.");
                Calendar calendarWrapper = Calendar.getInstance();
                calendarWrapper.setTime(checkIn);
                calendarWrapper.add(Calendar.DAY_OF_MONTH, 7);
                Date altCheckIn = calendarWrapper.getTime();
                calendarWrapper.setTime(checkOut);
                calendarWrapper.add(Calendar.DAY_OF_MONTH, 7);
                Date altCheckOut = calendarWrapper.getTime();
                availableRooms = hotelResource.findARoom(altCheckIn, altCheckOut);
                if (availableRooms.isEmpty()) {
                    System.out.println("No rooms available for the alternative dates ("
                            + dateFormat.format(altCheckIn) + " - " + dateFormat.format(altCheckOut) + ").");
                    return;
                } else {
                    System.out.println("We've found rooms available for alternative dates:");
                    System.out.println("Check-In: " + dateFormat.format(altCheckIn));
                    System.out.println("Check-Out: " + dateFormat.format(altCheckOut));
                    checkIn = altCheckIn;
                    checkOut = altCheckOut;
                }
            }
            System.out.println("\nAvailable Rooms:");
            for (IRoom room : availableRooms) {
                System.out.println(room.toString() + "\n");
            }
            System.out.print("Would you like to book a room? (Y/N): ");
            String wantsToBook = scanner.nextLine().trim().toUpperCase();
            if ("Y".equals(wantsToBook) || "YES".equals(wantsToBook)) {
                System.out.print("Do you have an account with us? (Y/N): ");
                String hasAccount = scanner.nextLine().trim().toUpperCase();
                if ("Y".equals(hasAccount) || "YES".equals(hasAccount)) {
                    System.out.print("Enter Email format: name@domain.com : ");
                    String email = scanner.nextLine();
                    if (hotelResource.getCustomer(email) == null) {
                        System.out.println("Customer not found. Please create an account first.");
                        return;
                    }
                    System.out.print("What room number would you like to reserve? ");
                    String roomNumber = scanner.nextLine();
                    IRoom room = hotelResource.getRoom(roomNumber);
                    if (room == null) {
                        System.out.println("Invalid room number provided.");
                        return;
                    }
                    if (!availableRooms.contains(room)) {
                        System.out.println(
                                "That room is either not available or invalid. Please select from available options.");
                        return;
                    }
                    Reservation reservation = hotelResource.bookARoom(email, room, checkIn, checkOut);
                    System.out.println("\nReservation Successful!");
                    System.out.println(reservation);
                } else {
                    System.out.println("Please create an account from the Main Menu first.");
                }
            } else if (!"N".equals(wantsToBook) && !"NO".equals(wantsToBook)) {
                System.out.println("Please enter Y (Yes) or N (No).");
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use " + DEFAULT_DATE_FORMAT);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void seeMyReservations(Scanner scanner) {
        System.out.print("Enter your Email (name@domain.com): ");
        String email = scanner.nextLine();
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);
        if (reservations.isEmpty()) {
            System.out.println("No reservations found for email: " + email);
        } else {
            System.out.println("\nYour Reservations:");
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }
    private static void createAccount(Scanner scanner) {
        System.out.print("Enter Email format: name@domain.com : ");
        String email = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Account creation failed: " + e.getMessage());
        }
    }
}
