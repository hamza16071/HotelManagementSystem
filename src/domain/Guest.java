package domain;

import valueobjects.Name;
import valueobjects.Address;

public class Guest {

    private final Name name;
    private final Address address;
    private Room assignedRoom;

    public Guest(Name name, Address address) {
        if (name == null || address == null) {
            throw new IllegalArgumentException("Guest name and address cannot be null");
        }
        this.name = name;
        this.address = address;
    }
    public Name getName() {
    return name;
}


    public void assignRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        if (room.isOccupied()) {
            throw new IllegalStateException("Room is already occupied");
        }
        room.occupy();
        this.assignedRoom = room;
    }

    public Room getAssignedRoom() {
        return assignedRoom;
    }

    @Override
    public String toString() {
        return "Guest{name=" + name +
               ", room=" + (assignedRoom != null ? assignedRoom : "None") + "}";
    }
}
