package example.infrastructure.car.db;

import example.application.car.CarReservationRepository;
import example.domain.car.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CarReservationDb implements CarReservationRepository {
    private final Map<CarType, List<? extends Car>> carsByType = new ConcurrentHashMap<>();
    private final Map<Car, List<CarReservation>> reservationsByCar = new ConcurrentHashMap<>();
    private int carId = 1;

    public CarReservationDb(
        @Value("${car.sedan-count}") int sedanCount,
        @Value("${car.suv-count}") int suvCount,
        @Value("${car.van-count}") int vanCount
    ) {
        var sedans = new ArrayList<Sedan>(sedanCount);
        var suvs = new ArrayList<Suv>(suvCount);
        var vans = new ArrayList<Van>(vanCount);

        for (int i = 0; i < sedanCount; i++) {
            addCarToList(new Sedan(carId++), sedans);
        }
        carsByType.put(CarType.SEDAN, sedans);

        for (int i = 0; i < suvCount; i++) {
            addCarToList(new Suv(carId++), suvs);
        }
        carsByType.put(CarType.SUV, suvs);

        for (int i = 0; i < vanCount; i++) {
            addCarToList(new Van(carId++), vans);
        }
        carsByType.put(CarType.VAN, vans);
    }

    @Override
    public CarReservation reserve(CarType carType, LocalDateTime start, LocalDateTime end) {
        for (Car car : carsByType.getOrDefault(carType, new ArrayList<>())) {
            boolean dateOverlaps = false;
            for (CarReservation reservation : reservationsByCar.get(car)) {
                if (reservation.overlaps(start, end)) {
                    dateOverlaps = true;
                }
            }

            if (!dateOverlaps) {
                CarReservation carReservation = new CarReservation(car, start, end);
                reservationsByCar.get(car).add(carReservation);
                return carReservation;
            }
        }

        return null;
    }

    private <T extends Car> void addCarToList(T car, List<T> list) {
        list.add(car);
        reservationsByCar.put(car, new ArrayList<>());
    }
}
