package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie4 {
    private static ToDoubleFunction<Trip> tripPrice = t -> t.price();
    private static Function<Trip, String> tripCity = t -> t.city();
    private static Predicate<Trip> over30e = t -> t.price() > 30;
    private static Predicate<Trip> over4s = t -> t.rating() > 4;

    public static double totalRevenueSequential(List<Trip> trips) {
        // stream()
        return trips.stream().collect(Collectors.summingDouble(tripPrice));
    }

    public static double totalRevenueParallel(List<Trip> trips) {
        // parallelStream()
        return trips.parallelStream().collect(Collectors.summingDouble(tripPrice));
        //return trips.parallelStream().;
    }

    public static Map<String, Long> countByCityParallel(List<Trip> trips) {
        // coder ici
        return trips.parallelStream().collect(Collectors.groupingBy(tripCity, Collectors.counting()));
    }

    public static List<Trip> premiumTripsParallel(List<Trip> trips) {
        // prix > 30 et rating > 4
        return trips.parallelStream().filter(over30e.and(over4s)).toList();
    }
}
