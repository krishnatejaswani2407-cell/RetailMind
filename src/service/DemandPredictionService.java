package service;

import java.util.*;

import utils.SalesLoader;

public class DemandPredictionService {

    public void predictNextMonth() {

        Map<String,Integer> sales =
                SalesLoader.loadSales();

        List<Integer> values =
                new ArrayList<>(
                        sales.values());

        int totalGrowth = 0;

        for(int i=1;
            i<values.size();
            i++) {

            totalGrowth +=
                    values.get(i)
                    -
                    values.get(i-1);
        }

        int avgGrowth =
                totalGrowth
                /
                (values.size()-1);

        int lastMonth =
                values.get(
                        values.size()-1);

        int prediction =
                lastMonth
                +
                avgGrowth;

        System.out.println(
                "\nDEMAND PREDICTION");

        System.out.println(
                "Predicted Next Month Revenue : "
                        + prediction);
    }
}