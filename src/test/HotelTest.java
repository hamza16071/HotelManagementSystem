package test;

import domain.*;
import valueobjects.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HotelTest {

    @Test
    void hotelStoresRoomsCorrectly() {
        Hotel hotel = new Hotel(new Name("City Hotel"));
        hotel.addRoom(new Room(1, new RoomType("Standard", new Money(3000))));
        assertEquals(1, hotel.getRooms().size());
    }

    @Test
    void duplicateRoomNumberIsRejected() {
        Hotel hotel = new Hotel(new Name("City Hotel"));
        RoomType type = new RoomType("Standard", new Money(3000));

        hotel.addRoom(new Room(1, type));
        assertThrows(IllegalArgumentException.class,
                () -> hotel.addRoom(new Room(1, type)));
    }

    @Test
    void hotelNameIsCorrect() {
        Hotel hotel = new Hotel(new Name("Beach Resort"));
        assertEquals("Beach Resort", hotel.getName().getValue());
    }
}
