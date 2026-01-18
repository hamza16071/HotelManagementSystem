import domain.*;
import valueobjects.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // ===============================
        // Create hotel chain
        // ===============================
        HotelChain chain = new HotelChain(new Name("Global Hotels"));

        // ===============================
        // Create hotels
        // ===============================
        Hotel hotel1 = new Hotel(new Name("City Hotel"));
        Hotel hotel2 = new Hotel(new Name("Beach Resort"));

        // ===============================
        // Create room types
        // ===============================
        RoomType deluxe = new RoomType("Deluxe", new Money(8000));
        RoomType standard = new RoomType("Standard", new Money(4000));

        // ===============================
        // Add rooms
        // ===============================
        hotel1.addRoom(new Room(101, deluxe));
        hotel1.addRoom(new Room(102, standard));
        hotel2.addRoom(new Room(201, deluxe));

        // ===============================
        // Add hotels to chain
        // ===============================
        chain.addHotel(hotel1);
        chain.addHotel(hotel2);

        // ===============================
        // Create guest
        // ===============================
        Guest guest = new Guest(
                new Name("Ali"),
                new Address("Karachi")
        );

        // ===============================
        // Select room
        // ===============================
        Room room = hotel1.getRooms().get(0);

        // ===============================
        // Create reservation (ONLY place room is assigned)
        // ===============================
        Reservation reservation = new Reservation(
                guest,
                room,
                LocalDate.of(2025, 1, 10),
                LocalDate.of(2025, 1, 15)
        );

        // ===============================
        // Create reservation payer
        // ===============================
        ReservationPayer payer = new ReservationPayer(
                new Name("Ali (Self)")
        );
        payer.addReservation(reservation);

        // ===============================
        // Output system state
        // ===============================
        System.out.println(chain);
        System.out.println(guest);
        System.out.println(reservation);
        System.out.println(payer);
    }
}
