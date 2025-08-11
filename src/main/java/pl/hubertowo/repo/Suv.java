package pl.hubertowo.repo;

import java.time.Instant;

public class Suv extends Car{
    public Suv(int id, String registrationNumber, String brand, float mileage, Instant nextTechInspection, float price) {
        super(id, registrationNumber, brand, mileage, nextTechInspection, price);
    }

    @Override
    public String getCategory() {
        return "Suv";
    }
}
