package service;

import model.Route;
import utils.RouteLoader;

import java.util.List;

public class RouteOptimizationService {

    public void showRoutes() {

        List<Route> routes =
                RouteLoader.loadRoutes();

        System.out.println(
                "\nDELIVERY ROUTES");

        for(Route r : routes) {

            System.out.println(
                    r.getSource()
                    + " -> "
                    + r.getDestination()
                    + " = "
                    + r.getDistance()
                    + " KM");
        }
    }
}