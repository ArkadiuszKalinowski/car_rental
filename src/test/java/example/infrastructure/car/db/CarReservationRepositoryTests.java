package example.infrastructure.car.db;

import example.application.car.CarReservationRepository;
import example.domain.car.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest()
public class CarReservationRepositoryTests {
    private CarReservationRepository carReservationRepository;

    @BeforeEach
    public void setup() {
        carReservationRepository = new CarReservationDb(1, 1, 1);
    }

    @Test
    public void returnsReservationWhenCarReserved() {
        var end = start.plusDays(1);
        var type = CarType.SEDAN;

        Assertions.assertEquals(
            carReservationRepository.reserve(type, start, end),
            new CarReservation(new Sedan(1), start, end));

        type = CarType.SUV;
        end = start.plusDays(2);
        Assertions.assertEquals(
            carReservationRepository.reserve(type, start, end),
            new CarReservation(new Suv(2), start, end));

        type = CarType.VAN;
        end = start.plusDays(3);
        Assertions.assertEquals(
            carReservationRepository.reserve(type, start, end),
            new CarReservation(new Van(3), start, end));
    }

    @ParameterizedTest
    @EnumSource(value = CarType.class)
    public void returnsNullIfNoCarAvailable(CarType type) {
        var end = start.plusDays(1);
        carReservationRepository.reserve(type, start, end);

        Assertions.assertNull(carReservationRepository.reserve(type, start, end));
    }

    private static final LocalDateTime start = LocalDateTime.of(2025, 11, 2, 10, 0, 0);
}
