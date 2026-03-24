import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Task 1 Check ---");
        ZoneId kyivZone = ZoneId.of("Europe/Kyiv");

        Event e1 = new Event("Software Engineering Sync", LocalDateTime.of(2026, 4, 1, 10, 0), 90, kyivZone, "Informatics");
        Event e2 = new Event("Java Algorithms", LocalDateTime.of(2026, 4, 1, 11, 0), 120, kyivZone, "Informatics");
        Event e3 = new Event("Tech Startup Pitch", LocalDateTime.of(2026, 4, 1, 15, 0), 60, kyivZone, "Business");

        List<Event> schedule = Arrays.asList(e1, e2, e3);


        System.out.println("Event 1: " + e1.label());
        System.out.println("Ends at: " + e1.end());

        System.out.println("--- Task 2 Check ---");
        Predicate<Event> isMorning = e -> e.getStart().getHour() < 12;
        Predicate<Event> isInformatics = e -> "Informatics".equals(e.getTrack());
        Predicate<Event> isLong = e -> e.getDurationMinutes() > 60;



        Predicate<Event> morningInformatics = isMorning.and(isInformatics);
        System.out.println("Morning Informatics Events");
        List<Event> filtered = EventLab.pick(schedule, morningInformatics);
        EventLab.labels(filtered, Event::label).forEach(System.out::println);

        EventLab.findConflicts(schedule).forEach(System.out::println);

        System.out.println("--- Task 3 Sorting Schedule ---");
        List<Event> sortedSchedule = new java.util.ArrayList<>(schedule);


        LambdaRefactorLab.sortMethodRef(sortedSchedule);
        EventLab.labels(sortedSchedule, Event::label).forEach(System.out::println);

        System.out.println("--- Task 4 Java Time API ---");
        System.out.println("Event 1 as Instant (UTC): " + DateTimeLab.toInstant(e1));
        long minutesDiff = DateTimeLab.minutesBetween(e1, e2);
        System.out.println("Minutes between e1 and e2: " + minutesDiff);
        System.out.println("Event 3 start in Tokyo: " + DateTimeLab.startInZone(e3, "Asia/Tokyo"));


    }
}