package domain;

public class Room {
    private final int number;
    private final RoomType type;
    private boolean occupied = false;

    public Room(int number, RoomType type) {
        this.number = number;
        this.type = type;
    }
    public boolean isOccupied() { return occupied; }
    public void occupy() {
        if (occupied) throw new IllegalStateException("Already occupied");
        occupied = true;
    }
    public void vacate() { occupied = false; }
    @Override
public String toString() {
    return "Room{number=" + number + ", type=" + type.getKind()
            + ", occupied=" + occupied + "}";
}
}

