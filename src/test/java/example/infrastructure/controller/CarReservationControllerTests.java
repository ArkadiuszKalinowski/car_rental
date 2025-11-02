package example.infrastructure.controller;

import example.application.car.CarReservationService;
import example.domain.car.CarReservation;
import example.domain.car.CarType;
import example.domain.car.Sedan;
import example.exception.CarTypeNotAvailableException;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CarReservationControllerTests {
    @LocalServerPort
    private int port;
    @MockitoBean
    private CarReservationService carReservationService;

    @BeforeEach
    public void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    public void returnsOkWhenCarReserved() {
        CarType type = CarType.SEDAN;
        LocalDateTime start = LocalDateTime.of(2025, 11, 2, 10, 0, 0);
        int days = 3;

        Mockito.when(carReservationService.reserve(type, start, days))
            .thenReturn(new CarReservation(new Sedan( 1), start, start.plusDays(days)));

        given()
            .accept(MediaType.APPLICATION_JSON_VALUE)
            .queryParam("type", type)
            .queryParam("start", start.format(DateTimeFormatter.ISO_DATE_TIME))
            .queryParam("days", days)
            .when()
            .post("/api/car/reservations/reserve")
            .then()
            .statusCode(200)
            .contentType(MediaType.APPLICATION_JSON_VALUE)
            .body("car.id", equalTo(1))
            .body("car.type", equalTo(CarType.SEDAN.toString()))
            .body("start", equalTo(start.format(DateTimeFormatter.ISO_DATE_TIME)))
            .body("end", equalTo(start.plusDays(days).format(DateTimeFormatter.ISO_DATE_TIME)));
    }

    @Test
    public void throwsBadRequestWhenNoCarAvailable() {
        CarType type = CarType.SUV;
        LocalDateTime start = LocalDateTime.of(2025, 11, 2, 10, 0, 0);
        int days = 5;

        Mockito.when(carReservationService.reserve(type, start, days))
            .thenThrow(new CarTypeNotAvailableException("Car type SUV is not available for given time period"));

        given()
            .accept(MediaType.APPLICATION_JSON_VALUE)
            .queryParam("type", type)
            .queryParam("start", start.format(DateTimeFormatter.ISO_DATE_TIME))
            .queryParam("days", days)
            .when()
            .post("/api/car/reservations/reserve")
            .then()
            .statusCode(404)
            .contentType(MediaType.APPLICATION_JSON_VALUE);
    }
}
