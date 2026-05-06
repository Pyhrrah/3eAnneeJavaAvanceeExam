import factory.TripFactory;
import models.Trip;
import exo.*;

void affichageEtTesting(List<Trip> trips){
    // Partie 1
    System.out.println("--- Partie 1 ---");

    System.out.println("Long and expensive trips : ");
    System.out.println(Partie1.longAndExpensiveTrips(trips));

    System.out.println("Bad trips : ");
    System.out.println(Partie1.badTrips(trips));

    System.out.println("Recent trips : ");
    System.out.println(Partie1.recentTrips(trips));

    // Partie 2
    System.out.println("--- Partie 2 ---");

    System.out.println("Count by city : ");
    System.out.println(Partie2.countByCity(trips));

    System.out.println("Revenue by driver: ");
    System.out.println(Partie2.revenueByDriver(trips));

    System.out.println("Average duration by city : ");
    System.out.println(Partie2.avgDurationByCity(trips));

    // Partie 3
    System.out.println("--- Partie 3 ---");

    System.out.println("Top 10 expensive trips : ");
    System.out.println(Partie3.top10ExpensiveTrips(trips));

    System.out.println("Best trip : ");
    System.out.println(Partie3.bestTrip(trips));

    // Partie 4
    System.out.println("--- Partie 4 ---");

    System.out.println("Total revenue sequential : ");
    System.out.println(Partie4.totalRevenueSequential(trips));

    System.out.println("Total revenue parallel : ");
    System.out.println(Partie4.totalRevenueParallel(trips));

    System.out.println("Count by city Parallel : ");
    System.out.println(Partie4.countByCityParallel(trips));

    System.out.println("Premium trips parallel : ");
    System.out.println(Partie4.premiumTripsParallel(trips));
}

void testing(List<Trip> trips){
    // Partie 1
    Partie1.longAndExpensiveTrips(trips);
    Partie1.badTrips(trips);
    Partie1.recentTrips(trips);

    // Partie 2
    Partie2.countByCity(trips);
    Partie2.revenueByDriver(trips);
    Partie2.avgDurationByCity(trips);

    // Partie 3
    Partie3.top10ExpensiveTrips(trips);
    Partie3.bestTrip(trips);

    // Partie 4
    Partie4.totalRevenueSequential(trips);
    Partie4.totalRevenueParallel(trips);
    Partie4.countByCityParallel(trips);
    Partie4.premiumTripsParallel(trips);
}

void main() {


    List<Trip> trips = TripFactory.generateTrips(10000000);

    // appeler les méthodes des exos ici
    // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat

    //Testing
    testing(trips);

    List<Trip> trips2 = TripFactory.generateTrips(10);
    affichageEtTesting(trips2);
}