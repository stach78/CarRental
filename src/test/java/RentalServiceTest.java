import org.junit.jupiter.api.*;
import pl.hubertowo.Util;
import pl.hubertowo.repo.*;
import pl.hubertowo.service.RentalService;
import pl.hubertowo.service.ReservationResult;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class RentalServiceTest {

    private Customer customer;

    @BeforeEach
    void setup() {
        // Fleet: 2 sedans, 2 suv, 1 van
        RentalService.getInstance().ClearInventory();
        RentalService.getInstance().addCar(new Sedan(1, "S-001", "Toyota", 1000, Util.prepareDate(2026,11,1,1,10),200));
        RentalService.getInstance().addCar(new Sedan(2, "S-002", "VW", 2000, Util.prepareDate(2026,11,1,1,10),200));
        RentalService.getInstance().addCar(new Suv(3, "U-001", "Kia", 3000,Util.prepareDate(2023,11,1,1,10),30));
        RentalService.getInstance().addCar(new Suv(4, "U-001", "Subaru", 3000,Util.prepareDate(2028,11,1,1,10),30));
        RentalService.getInstance().addCar(new Van(5, "V-001", "Ford", 50000, Util.prepareDate(2026,11,1,1,10),200));
        customer = new Customer(1,"Jane Doe");
    }

    @Test
    void reservesWhenAvailable() {
        Instant start = Util.prepareDate(2025,9,1, 1,1);
        Instant end = Util.prepareDate(2025, 9,3, 12,0);
        ReservationResult result = RentalService.getInstance().reserveCarByCategory(customer, "Sedan", start, end);
        assertTrue(result.isSuccess());
    }

    @Test
    void cannotReserveWhenUnavailable() {
        Instant start = Util.prepareDate(2025,9,1, 1,1);
        Instant end = Util.prepareDate(2025, 9,3, 12,0);
        ReservationResult result = RentalService.getInstance().reserveCarByCategory(customer, "Suv", start, end);
        result = RentalService.getInstance().reserveCarByCategory(customer, "Suv", start, end);
        assertFalse(result.isSuccess());
    }

    @Test
    void reserveUsingDays(){
        Instant start = Util.prepareDate(2025,9,1, 1,1);
        Instant expected = Util.prepareDate(2025,9,11, 1,1);
        ReservationResult result = RentalService.getInstance().reserveCarByCategory(customer, "Sedan", start, 10);
        assertTrue(result.isSuccess());
        //make sure end date calculated correctly
        Reservation r = RentalService.getInstance().getReservationById(result.getReservationId());
        assertEquals(r.getEnd(), expected);
    }

    @Test
    void disallowIncorrectDates() {
        Instant start = Util.prepareDate(2025, 9,3, 12,0);
        Instant end = Util.prepareDate(2025,9,1, 1,1);
        assertThrows(IllegalArgumentException.class, ()->RentalService.getInstance().reserveCarByCategory(customer, "Suv", start, end));
    }

    @Test
    void allowBackToBackReservation() {
        Instant start = Util.prepareDate(2025,9,1, 1,1);
        Instant end = Util.prepareDate(2025, 9,3, 12,0);
        Instant start2 = Util.prepareDate(2025, 9,3, 12,0);
        Instant end2 = Util.prepareDate(2025, 9,12, 12,0);
        ReservationResult result = RentalService.getInstance().reserveCarByCategory(customer, "Van", start, end);
        result = RentalService.getInstance().reserveCarByCategory(customer, "Van", start2, end2);
        assertTrue(result.isSuccess());
    }
}
