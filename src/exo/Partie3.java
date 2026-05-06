package exo;

import models.Trip;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Partie3 {
    private static Comparator<Trip> byPrice = (t1,t2) -> ((Double)t2.price()).compareTo(t1.price());
    private static Comparator<Trip> byRating = (t1,t2) -> ((Double)t2.rating()).compareTo(t1.rating());

    public static List<Trip> top10ExpensiveTrips(List<Trip> trips) {
        // coder ici
        return trips.stream().sorted(byPrice).toList().subList(0, 10);
    }

    public static Optional<Trip> bestTrip(List<Trip> trips) {
        // coder ici
        return trips.stream().sorted(byRating).findFirst();
    }
}
