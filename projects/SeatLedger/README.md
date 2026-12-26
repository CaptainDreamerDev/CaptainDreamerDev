# SeatLedger

Prevent double bookings on a 34-seat bus.

## Try it

Use Java 17+ from this directory.

Run `java SeatLedger.java`. Try `book 4 Sam`, `book 4 Lee`, `list`, `cancel 4`, then `quit`. Only Sam should appear. Bookings live in memory. Run `java SeatLedger.java --test` to check rebooking.
