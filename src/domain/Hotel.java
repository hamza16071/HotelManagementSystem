package domain;

import java.util.ArrayList;
import java.util.List;
import valueobjects.Name;

public class Hotel {
    private final Name name;
    private final List<Room> rooms = new ArrayList<>();
    public Hotel(Name name) { this.name = name; }
    public void addRoom(Room room) { rooms.add(room); }
    public List<Room> getRooms() { return rooms; }
    @Override
public String toString() {
    return "Hotel{name=" + name + ", rooms=" + rooms.size() + "}";
}

public Name getName() {
    return name;
}

}

