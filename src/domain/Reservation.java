package domain;

import java.time.LocalDate;

public class Reservation {

    private final Guest guest;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;

    public Reservation(Guest guest, Room room,
                       LocalDate checkIn, LocalDate checkOut) {

        if (guest == null || room == null) {
            throw new IllegalArgumentException("Guest and Room cannot be null");
        }
        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("Check-out must be after check-in");
        }
        if (room.isOccupied()) {
            throw new IllegalStateException("Room already occupied");
        }

        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;

        // SINGLE authority for room assignment
        // room.occupy();
        // guest.assignRoom(room);
    }

    public Room getRoom() {
        return room;
    }

    public Guest getGuest() {
        return guest;
    }

    @Override
    public String toString() {
        return "Reservation{guest=" + guest +
               ", room=" + room +
               ", from=" + checkIn +
               ", to=" + checkOut + "}";
    }
}
