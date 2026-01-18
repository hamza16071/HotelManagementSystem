package test;

import domain.*;
import valueobjects.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GuestTest {

    @Test
    void guestIsCreatedWithValidData() {
        Guest guest = new Guest(new Name("Ali"), new Address("Karachi"));
        assertEquals("Ali", guest.getName().getValue());
    }

    @Test
    void guestCanBeAssignedRoom() {
        Guest guest = new Guest(new Name("Ali"), new Address("Karachi"));
        RoomType type = new RoomType("Deluxe", new Money(6000));
        Room room = new Room(1, type);

        guest.assignRoom(room);
        assertTrue(room.isOccupied());
    }

    @Test
    void assigningOccupiedRoomThrowsException() {
        Guest g1 = new Guest(new Name("Ali"), new Address("Karachi"));
        Guest g2 = new Guest(new Name("Ahmed"), new Address("Lahore"));

        RoomType type = new RoomType("Standard", new Money(4000));
        Room room = new Room(2, type);

        g1.assignRoom(room);
        assertThrows(IllegalStateException.class, () -> g2.assignRoom(room));
    }
}
