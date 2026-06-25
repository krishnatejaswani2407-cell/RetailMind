package utils;

import model.SupplierEdge;

import java.io.*;
import java.util.*;

public class SupplierCostLoader {

    public static List<SupplierEdge>
    loadEdges() {

        List<SupplierEdge> edges =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "data/suppliercosts.txt"));

            String line;

            while((line = br.readLine()) != null) {

                String[] data =
                        line.split(",");

                edges.add(
                        new SupplierEdge(
                                data[0],
                                data[1],
                                Integer.parseInt(data[2])
                        ));
            }

            br.close();

        } catch(Exception e) {

            System.out.println(e);
        }

        return edges;
    }
}