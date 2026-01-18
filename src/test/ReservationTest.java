package test;

import domain.*;
import valueobjects.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {

    @Test
    void reservationIsCreatedSuccessfully() {
        Guest guest = new Guest(new Name("Ali"), new Address("Karachi"));
        Room room = new Room(1, new RoomType("Deluxe", new Money(7000)));

        Reservation r = new Reservation(
                guest, room,
                LocalDate.now(),
                LocalDate.now().plusDays(2)
        );

        assertNotNull(r);
    }

    @Test
    void reservationOccupiesRoom() {
        Guest guest = new Guest(new Name("Ali"), new Address("Karachi"));
        Room room = new Room(2, new RoomType("Standard", new Money(4000)));

        new Reservation(
                guest, room,
                LocalDate.now(),
                LocalDate.now().plusDays(1)
        );

        assertTrue(room.isOccupied());
    }

    @Test
    void doubleReservationIsNotAllowed() {
        Guest g1 = new Guest(new Name("Ali"), new Address("Karachi"));
        Guest g2 = new Guest(new Name("Ahmed"), new Address("Lahore"));
        Room room = new Room(3, new RoomType("Standard", new Money(4000)));

        new Reservation(g1, room, LocalDate.now(), LocalDate.now().plusDays(1));

        assertThrows(IllegalStateException.class, () ->
                new Reservation(g2, room, LocalDate.now(), LocalDate.now().plusDays(2)));
    }
}
