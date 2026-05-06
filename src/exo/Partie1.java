package exo;

import models.Trip;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Predicate;

public class Partie1 {
    private Predicate<Trip> over10Km = t -> t.distanceKm() > 10;
    private Predicate<Trip> over20e = t -> t.price() > 20;
    private Predicate<Trip> under3s = t -> t.rating() < 3;
    private Predicate<Trip> inTheLast48Hours = t -> LocalDateTime.now().minusDays(2).isAfter(t.startTime());

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        // distance > 10km et prix > 20€
        return trips.stream().filter(over10Km.and(over20e)).toList();
    }

    public List<Trip> badTrips(List<Trip> trips) {
        // rating < 3
        return trips.stream().filter(under3s).toList();
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        // aujourd’hui ou hier
        return trips.stream().filter(inTheLast48Hours).toList();
    }
}
