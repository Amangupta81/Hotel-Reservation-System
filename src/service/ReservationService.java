package service;
import model.Customer;
import model.IRoom;
import model.Reservation;
import java.util.*;
public class ReservationService {
    private static final ReservationService INSTANCE = new ReservationService();
    private final Map<String, IRoom> rooms = new HashMap<>();
    private final List<Reservation> reservations = new LinkedList<>();
    private ReservationService() {
    }
    public static ReservationService getInstance() {
        return INSTANCE;
    }
    public void addRoom(IRoom room) {
        if (rooms.containsKey(room.getRoomNumber())) {
            throw new IllegalArgumentException("Room already exists!");
        }
        rooms.put(room.getRoomNumber(), room);
    }
    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }
    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        return reservation;
    }
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : rooms.values()) {
            boolean isRoomAvailable = true;
            for (Reservation reservation : reservations) {
                if (reservation.getRoom().equals(room)) {
                    if (checkInDate.before(reservation.getCheckOutDate()) &&
                            checkOutDate.after(reservation.getCheckInDate())) {
                        isRoomAvailable = false;
                        break;
                    }
                }
            }
            if (isRoomAvailable) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public Collection<Reservation> getCustomersReservation(Customer customer) {
        List<Reservation> customerReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().equals(customer)) {
                customerReservations.add(reservation);
            }
        }
        return customerReservations;
    }
    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found in the system.");
        } else {
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }
    Collection<Reservation> getAllReservations() {
        return reservations;
    }
    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }
}
