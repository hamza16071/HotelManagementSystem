package domain;

import java.util.ArrayList;
import java.util.List;
import valueobjects.Name;

public class ReservationPayer {

    private final Name name;
    private final List<Reservation> reservations = new ArrayList<>();

    public ReservationPayer(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Payer name cannot be null");
        }
        this.name = name;
    }

    public void addReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        reservations.add(reservation);
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    @Override
    public String toString() {
        return "ReservationPayer{name=" + name +
               ", reservations=" + reservations.size() + "}";
    }
}
