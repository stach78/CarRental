package pl.hubertowo;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Util {
    public static Instant prepareDate(int year, int month, int day, int hour, int minute){
        ZoneId zone = ZoneId.of("Europe/Warsaw");
        ZonedDateTime zdt = ZonedDateTime.of(year, month, day, hour, minute, 0, 0, zone);
        return zdt.toInstant();
    }
}
