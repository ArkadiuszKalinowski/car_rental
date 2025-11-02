package example.application.car;

import example.domain.car.CarReservation;
import example.domain.car.CarType;
import example.domain.car.Suv;
import example.exception.CarTypeNotAvailableException;
import example.exception.InvalidNumberOfDaysException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;

@SpringBootTest()
public class CarReservationServiceTests {
    @MockitoBean
    private CarReservationRepository carReservationRepository;
    @Autowired
    private CarReservationService carReservationService;

    @Test
    public void returnsReservationWhenCarReserved() {
        var end = start.plusDays(1);
        var reservation = new CarReservation(new Suv(1), start, end);

        Mockito.when(carReservationRepository.reserve(type, start, end))
            .thenReturn(reservation);

        Assertions.assertEquals(carReservationService.reserve(type, start, 1), reservation);
        Mockito.verify(carReservationRepository, Mockito.times(1)).reserve(type, start, end);
    }

    @ParameterizedTest
    @ValueSource(ints = {-2, 0})
    public void throwsNumberOfDaysInvalidException(int numberOfDays) {
        var exc = Assertions.assertThrows(
            InvalidNumberOfDaysException.class,
            () -> carReservationService.reserve(type, start, numberOfDays)
        );
        Assertions.assertEquals("Number of days must be greater than 0", exc.getMessage());
        Mockito.verify(carReservationRepository, Mockito.times(0)).reserve(any(), any(),  any());
    }

    @Test
    public void throwsCarTypeNotAvailableException() {
        var end = start.plusDays(1);

        Mockito.when(carReservationRepository.reserve(type, start, end))
            .thenReturn(null);

        var exc = Assertions.assertThrows(
            CarTypeNotAvailableException.class,
            () -> carReservationService.reserve(type, start, 1)
        );
        Assertions.assertEquals("Car type SUV is not available for given time period", exc.getMessage());
        Mockito.verify(carReservationRepository, Mockito.times(1)).reserve(any(), any(),  any());
    }

    private static final CarType type = CarType.SUV;
    private static final LocalDateTime start = LocalDateTime.of(2025, 11, 2, 10, 0, 0);
}
