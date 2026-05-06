package exo;

import models.Trip;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Partie3 {
    private Comparator<Trip> tripMostExpensive = (t1,t2) -> ((Double)t2.price()).compareTo(t1.price());
    private Comparator<Trip> tripBestRated = (t1,t2) -> ((Double)t2.rating()).compareTo(t1.rating());

    public List<Trip> top10ExpensiveTrips(List<Trip> trips) {
        // coder ici
        return trips.stream().sorted(tripMostExpensive).toList().subList(0, 10);
    }

    public Optional<Trip> bestTrip(List<Trip> trips) {
        // coder ici
        return trips.stream().sorted(tripBestRated).findFirst();
    }
}
