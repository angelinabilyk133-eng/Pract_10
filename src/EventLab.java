import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


public class EventLab {

    public static List<Event> pick(List<Event> events, Predicate<Event> condition) {
        List<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (condition.test(e)) {
                result.add(e);
            }
        }
        return result;
    }

    public static List<String> labels(List<Event> events, Function<Event, String> formatter) {
        List<String> result = new ArrayList<>();
        for (Event e : events) {
            result.add(formatter.apply(e));
        }
        return result;
    }

    public static void notifyAll(List<Event> events, Consumer<Event> action) {
        for (Event e : events) {
            action.accept(e);
        }
    }

    public static Event create(Supplier<Event> factory) {
        return factory.get();
    }

    // Знаходить конфлікти і повертає список описів
    public static List<String> findConflicts(List<Event> events) {
        List<String> conflicts = new ArrayList<>();
        for (int i = 0; i < events.size(); i++) {
            for (int j = i + 1; j < events.size(); j++) {
                Event a = events.get(i);
                Event b = events.get(j);

                Instant startA = a.getStart().atZone(a.getZone()).toInstant();
                Instant endA = a.end().atZone(a.getZone()).toInstant();
                Instant startB = b.getStart().atZone(b.getZone()).toInstant();
                Instant endB = b.end().atZone(b.getZone()).toInstant();

                if (startA.isBefore(endB) && startB.isBefore(endA)) {
                    conflicts.add(a.getTitle() + " перетинається у часі з " + b.getTitle());
                }
            }
        }
        return conflicts;
    }
}