package pl.hubertowo.repo;


import java.time.Instant;

public class Reservation {
    private final int id;
    private final int carId;

    private Instant start;
    private Instant end;

    private final Customer customer;

    public Reservation(int id, int carId, Instant start, Instant end, Customer customer) {
        if(!end.isAfter(start)) throw new IllegalArgumentException("Reservation cannot end before it starts");
        this.id = id;
        this.carId = carId;
        this.start = start;
        this.end = end;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public int getCarId() {
        return carId;
    }

    public Customer getCustomer(){
        return customer;
    }

    public Instant getStart() {
        return start;
    }

    public void setStart(Instant start) {
        this.start = start;
    }

    public Instant getEnd() {
        return end;
    }

    public void setEnd(Instant end) {
        this.end = end;
    }

    public boolean isCurrent(){
        return end.isBefore(Instant.now());
    }

    public boolean overlaps(Instant start, Instant end) {
        return this.start.isBefore(end) && this.end.isAfter(start);
    }
}
