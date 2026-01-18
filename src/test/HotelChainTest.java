package test;

import domain.*;
import valueobjects.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HotelChainTest {

    @Test
    void hotelChainAddsHotels() {
        HotelChain chain = new HotelChain(new Name("Global Chain"));
        chain.addHotel(new Hotel(new Name("City Hotel")));
        assertEquals(1, chain.getHotels().size());
    }

    @Test
    void duplicateHotelIsRejected() {
        HotelChain chain = new HotelChain(new Name("Global Chain"));
        Hotel hotel = new Hotel(new Name("City Hotel"));

        chain.addHotel(hotel);
        assertThrows(IllegalArgumentException.class, () -> chain.addHotel(hotel));
    }

    @Test
    void chainNameIsCorrect() {
        HotelChain chain = new HotelChain(new Name("Luxury Chain"));
        assertEquals("Luxury Chain", chain.getName().getValue());
    }
    
}
