import java.util.*;

public class SeatLedger {
    record Booking(int seat, String passenger) {}
    private final Map<Integer, Booking> seats = new TreeMap<>();
    private final int capacity;

    SeatLedger(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Invalid capacity");
        this.capacity = capacity;
    }

    Booking reserve(int seat, String passenger) {
        if (seat < 1 || seat > capacity || passenger.isBlank())
            throw new IllegalArgumentException("Check seat and name");
        Booking booking = new Booking(seat, passenger.strip());
        if (seats.putIfAbsent(seat, booking) != null)
            throw new IllegalStateException("Already booked");
        return booking;
    }

    boolean cancel(int seat) { return seats.remove(seat) != null; }
    List<Booking> roster() { return List.copyOf(seats.values()); }

    public static void main(String[] args) {
        SeatLedger bus = new SeatLedger(34);
        if (Arrays.asList(args).contains("--test")) {
            bus.reserve(1, "A");
            try { bus.reserve(1, "B"); throw new AssertionError(); }
            catch (IllegalStateException expected) {}
            if (!bus.cancel(1) || bus.cancel(1)) throw new AssertionError();
            bus.reserve(1, "C");
            System.out.println(bus.roster());
            return;
        }
        System.out.println("book 4 Sam | cancel 4 | list | quit   (34 seats)");
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String[] parts = input.nextLine().strip().split("\\s+", 3);
            try {
                switch (parts[0]) {
                    case "book" -> System.out.println(bus.reserve(Integer.parseInt(parts[1]), parts[2]));
                    case "cancel" -> System.out.println(bus.cancel(Integer.parseInt(parts[1])) ? "Cancelled" : "No booking");
                    case "list" -> System.out.println(bus.roster());
                    case "quit" -> { return; }
                    default -> System.out.println("Unknown command");
                }
            } catch (IllegalArgumentException | IllegalStateException | IndexOutOfBoundsException e) {
                System.out.println("Check your command or seat availability");
            }
        }
    }
}
