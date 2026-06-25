package service;

import model.SupplierEdge;
import utils.SupplierCostLoader;

import java.util.*;

public class MSTService {

    public void generateMST() {

        List<SupplierEdge> edges =
                SupplierCostLoader.loadEdges();

        edges.sort(
                Comparator.comparingInt(
                        SupplierEdge::getCost));

        int total = 0;

        System.out.println(
                "\nMINIMUM SPANNING TREE");

        for(int i=0;
            i<3 && i<edges.size();
            i++) {

            SupplierEdge e =
                    edges.get(i);

            System.out.println(
                    e.getSource()
                    + " - "
                    + e.getDestination()
                    + " : "
                    + e.getCost());

            total += e.getCost();
        }

        System.out.println(
                "Total Cost = "
                        + total);
    }
}