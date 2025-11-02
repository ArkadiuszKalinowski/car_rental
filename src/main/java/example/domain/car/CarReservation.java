package example.domain.car;

import java.time.LocalDateTime;

public record CarReservation(Car car, LocalDateTime start, LocalDateTime end) {

    public boolean overlaps(LocalDateTime requestedStart, LocalDateTime requestedEnd) {
        // Probably this logic should consider some pause period between reservations?
        return !(requestedEnd.isBefore(start) && requestedStart.isAfter(end));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (!(obj instanceof CarReservation(Car car1, LocalDateTime start1, LocalDateTime end1)))
            return false;

        return ((car1.equals(this.car))
            && (start1.equals(this.start))
            && (end1.equals(this.end)));
    }
}
