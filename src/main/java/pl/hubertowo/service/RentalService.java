package pl.hubertowo.service;

import pl.hubertowo.repo.Car;
import pl.hubertowo.repo.Customer;
import pl.hubertowo.repo.Reservation;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Optional;

public class RentalService {
    private final ArrayList<Car> inventory = new ArrayList<>();
    private final ArrayList<Reservation> reservations = new ArrayList<>();

    private static RentalService instance;

    public static RentalService getInstance() {
        if (instance == null) {
            instance = new RentalService();
        }
        return instance;
    }

    public void addCar(Car car){
        inventory.add(car);
    }

    public void removeCar(Car car){
        inventory.remove(car);
    }

    public void ClearInventory(){
        inventory.clear();
    }

    public void ClearReservations(){
        reservations.clear();
    }

    public Reservation getReservationById(int id){
        var result = reservations.stream().filter(r -> r.getId() == id).findFirst();
        return result.orElse(null);
    }

    public ReservationResult reserveCarByCategory(Customer customer, String category, Instant start, Instant end){
        ReservationResult result = null;
        Optional<Car> candidate = inventory.stream().filter(car -> car.getCategory().equals(category)
                                        && car.getNextTechInspection().isAfter(end)
                                        && reservations.stream().noneMatch(r -> r.getCarId() == car.getId()
                                                                                        && r.overlaps(start, end)))
                                                    .findFirst();
        if(candidate.isPresent()){
            Reservation reservation = new Reservation(reservations.size(), candidate.get().getId(), start, end, customer);
            reservations.add(reservation);
            result = new ReservationResult(true, "Car successfully reserved",reservation.getId());
        } else {
            result = new ReservationResult(false, "No car of category "+category+" available", -1);
        }
        return result;
    }

    public ReservationResult reserveCarByCategory(Customer customer, String category, Instant start, int numberOfDays){
        Instant end = start.plus(numberOfDays, ChronoUnit.DAYS);
        return reserveCarByCategory(customer, category, start, end);
    }

}
