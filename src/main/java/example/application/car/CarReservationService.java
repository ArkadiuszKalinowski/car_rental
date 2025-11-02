package example.application.car;

import example.domain.car.CarReservation;
import example.domain.car.CarType;
import example.exception.CarTypeNotAvailableException;
import example.exception.InvalidNumberOfDaysException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CarReservationService {
    private final CarReservationRepository carReservationRepository;

    public CarReservationService(CarReservationRepository carReservationRepository) {
        this.carReservationRepository = carReservationRepository;
    }

    public CarReservation reserve(CarType carType, LocalDateTime start, int numberOfDays) {
        if (numberOfDays <= 0) {
            throw new InvalidNumberOfDaysException("Number of days must be greater than 0");
        }

        var reservation = carReservationRepository.reserve(carType, start, start.plusDays(numberOfDays));
        if (reservation == null) {
            throw new CarTypeNotAvailableException("Car type " + carType + " is not available for given time period");
        }

        return reservation;
    }
}
