package exo;

import models.Trip;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie2 {
    private static Function<Trip, String> tripCity = t -> t.city();
    private static Function<Trip, String> tripDriver = t -> t.driverId();
    private static ToDoubleFunction<Trip> tripPrice = t -> t.price();
    private static ToDoubleFunction<Trip> tripDuration = t -> t.durationMin();

    public static Map<String, Long> countByCity(List<Trip> trips) {
        // coder ici
        return trips.stream().collect(Collectors.groupingBy(tripCity, Collectors.counting()));
    }

    public static Map<String, Double> revenueByDriver(List<Trip> trips) {
        // revenu par chauffeur
        // coder ici
        return trips.stream().collect(Collectors.groupingBy(tripDriver, Collectors.summingDouble(tripPrice)));
    }

    public static Map<String, Double> avgDurationByCity(List<Trip> trips) {
        // coder ici
        // durée moyenne par ville
        return trips.stream().collect(Collectors.groupingBy(tripCity, Collectors.averagingDouble(tripDuration)));
    }
}
