package domain;

import valueobjects.Money;

public class RoomType {
    private final String kind;
    private final Money cost;
    public RoomType(String kind, Money cost) {
        if (kind == null || kind.isEmpty()) throw new IllegalArgumentException();
        this.kind = kind;
        this.cost = cost;
    }
    public String getKind() { return kind; }
    public Money getCost() { return cost; }
    @Override
public String toString() {
    return "RoomType{kind=" + kind + ", cost=" + cost + "}";
}
}

