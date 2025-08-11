package pl.hubertowo.repo;

import java.time.Instant;
import java.util.Objects;

public abstract class Car {
    private final int id;
    private final String registrationNumber;
    private final String brand;
    private float mileage;
    private float price;
    private Instant nextTechInspection;

    public Car(int id, String registrationNumber, String brand, float mileage, Instant nextTechInspection, float price) {
        this.id = id;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.mileage = mileage;
        this.nextTechInspection = nextTechInspection;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public float getMileage() {
        return mileage;
    }

    public void setMileage(float mileage) {
        this.mileage = mileage;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Instant getNextTechInspection() {
        return nextTechInspection;
    }

    public void setNextTechInspection(Instant nextTechInspection) {
        this.nextTechInspection = nextTechInspection;
    }

    public abstract String getCategory();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return id == car.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
