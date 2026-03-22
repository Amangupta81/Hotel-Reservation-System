package model;
import java.util.Objects;
public class Room implements IRoom {
    private final String roomNumber;
    private final Double price;
    private final RoomType roomType;
    public Room(String roomNumber, Double price, RoomType roomType) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty.");
        }
        if (price == null || price < 0) {
            throw new IllegalArgumentException("Room price must be greater than or equal to 0.");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type must be defined (SINGLE or DOUBLE).");
        }
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }
    @Override
    public String getRoomNumber() {
        return roomNumber;
    }
    @Override
    public Double getRoomPrice() {
        return price;
    }
    @Override
    public RoomType getRoomType() {
        return roomType;
    }
    @Override
    public boolean isFree() {
        return price != null && price == 0.0;
    }
    @Override
    public String toString() {
        return "Room Number: " + roomNumber + "\n" +
                "Price: $" + price + "\n" +
                "Type: " + roomType;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return Objects.equals(roomNumber, room.roomNumber);
    }
    @Override
    public int hashCode() {
        return Objects.hash(roomNumber);
    }
}
