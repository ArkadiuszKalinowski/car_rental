package example.application.car;

import example.domain.car.CarReservation;
import example.domain.car.CarType;

import java.time.LocalDateTime;

public interface CarReservationRepository {
    CarReservation reserve(CarType carType, LocalDateTime start, LocalDateTime end);
}
