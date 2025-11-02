package example.infrastructure.car.controller;

import example.application.car.CarReservationService;
import example.domain.car.CarReservation;
import example.domain.car.CarType;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("api/car/reservations")
public class CarReservationController {
    private final CarReservationService carReservationService;

    public CarReservationController(CarReservationService carReservationService) {
        this.carReservationService = carReservationService;
    }

    @PostMapping(value = "/reserve", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CarReservation> reserve(
        @RequestParam CarType type,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
        @RequestParam int days
        ) {
        return ResponseEntity.ok().body(carReservationService.reserve(type, start, days));
    }
}


