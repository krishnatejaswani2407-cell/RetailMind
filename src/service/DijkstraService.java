package service;

public class DijkstraService {

    public void shortestRoute() {

        int warehouseToDell = 5;
        int warehouseToHP = 10;

        int dellToStore = 8;
        int hpToStore = 4;

        int route1 =
                warehouseToDell
                + dellToStore;

        int route2 =
                warehouseToHP
                + hpToStore;

        if(route1 < route2) {

            System.out.println(
                    "\nSHORTEST ROUTE");

            System.out.println(
                    "Warehouse");

            System.out.println(
                    " ↓");

            System.out.println(
                    "Dell");

            System.out.println(
                    " ↓");

            System.out.println(
                    "Store");

            System.out.println(
                    "Distance = "
                            + route1
                            + " KM");
        }
        else {

            System.out.println(
                    "\nSHORTEST ROUTE");

            System.out.println(
                    "Warehouse");

            System.out.println(
                    " ↓");

            System.out.println(
                    "HP");

            System.out.println(
                    " ↓");

            System.out.println(
                    "Store");

            System.out.println(
                    "Distance = "
                            + route2
                            + " KM");
        }
    }
}