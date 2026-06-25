package utils;

import model.Route;

import java.io.*;
import java.util.*;

public class RouteLoader {

    public static List<Route> loadRoutes() {

        List<Route> routes =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/routes.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data =
                        line.split(",");

                routes.add(
                        new Route(
                                data[0],
                                data[1],
                                Integer.parseInt(data[2])
                        ));
            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        return routes;
    }
}