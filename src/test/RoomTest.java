package test;

import domain.*;
import valueobjects.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    void roomIsFreeInitially() {
        Room room = new Room(101, new RoomType("Standard", new Money(3000)));
        assertFalse(room.isOccupied());
    }

    @Test
    void roomBecomesOccupied() {
        Room room = new Room(102, new RoomType("Deluxe", new Money(5000)));
        room.occupy();
        assertTrue(room.isOccupied());
    }

    @Test
    void occupyingRoomTwiceThrowsException() {
        Room room = new Room(103, new RoomType("Deluxe", new Money(5000)));
        room.occupy();
        assertThrows(IllegalStateException.class, room::occupy);
    }
}
