import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class DateTimeLab {

    public static Instant toInstant(Event e) {
        return e.getStart().atZone(e.getZone()).toInstant();
    }


    public static long minutesBetween(Event a, Event b) {
        return Math.abs(Duration.between(toInstant(a), toInstant(b)).toMinutes());
    }

    public static ZonedDateTime startInZone(Event e, String zone) {
        return toInstant(e).atZone(ZoneId.of(zone));
    }
}
