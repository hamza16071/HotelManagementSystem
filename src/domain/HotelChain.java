package domain;

import java.util.ArrayList;
import java.util.List;
import valueobjects.Name;

public class HotelChain {
    private final Name name;
    private final List<Hotel> hotels = new ArrayList<>();
    public HotelChain(Name name) { this.name = name; }
    public void addHotel(Hotel hotel) { hotels.add(hotel); }
    public List<Hotel> getHotels() { return hotels; }
    @Override
public String toString() {
    return "HotelChain{name=" + name + ", hotels=" + hotels.size() + "}";
}
public Name getName() {
    return name;
}

}

